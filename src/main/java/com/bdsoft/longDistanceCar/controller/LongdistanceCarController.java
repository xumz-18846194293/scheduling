package com.bdsoft.longDistanceCar.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.carBasicsMessage.entity.SdCdcxsjCljcxxb;
import com.bdsoft.carBasicsMessage.model.SdCdcxsjClijcxxbModel;
import com.bdsoft.emptyDriveNumber.entity.KsNumber;
import com.bdsoft.emptyDriveNumber.model.KsNumberModel;
import com.bdsoft.longDistanceCar.entity.LongdistanceCar;
import com.bdsoft.longDistanceCar.model.LongdistanceCarModel;
import com.bdsoft.longDistanceCar.service.ILongdistanceCarService;
import com.bdsoft.longdistancebusfare.model.LongdistanceBusFareModel;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import com.google.common.base.Joiner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.regex.Pattern;

/**
 * <p>
 * 长途汽车班次线路表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-13
 */
@RestController
@RequestMapping("/longdistanceCar")
public class LongdistanceCarController {

    @Autowired //注入长途汽车班次线路表service层
    private ILongdistanceCarService iLongdistanceCarService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………长途汽车班次线路信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getLongdistanceCar");
        Console.log("长途汽车班次线路信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }



    @RequestMapping("/setLongdistanceCar")
    @Transactional
    public void setLongdistanceCar(){

        SysLog log = new SysLog();
        log.setInterfaceName("获取长途汽车班次线路数据");
        log.setInterfaceNameUrl("/longdistanceCar/setLongdistanceCar");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
        //长途汽车班次线路接口路径
        String getLongdistanceCar_Url = iSysConfigService.getValueforName("getLongdistanceCar_Url");
        //长途汽车班次线路csv文件本地临时路径
        String GetLongdistanceCar_PATH = iSysConfigService.getValueforName("GetLongdistanceCar_PATH");

        Console.log("长途汽车班次线路URL：" + getLongdistanceCar_Url);
        //删除临时文件
        FileUtil.del(GetLongdistanceCar_PATH);
        //请求文件下载到临时文件
        long  reslutOneSize = HttpUtil.downloadFile(getLongdistanceCar_Url, FileUtil.file(GetLongdistanceCar_PATH));
        if(reslutOneSize == 0){
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("新增数据条数为0");
            log.setDataCount(0);
            return;
        }

        //创建csv文件读取流
        final CsvReader reader = CsvUtil.getReader();
        List<LongdistanceCarModel> Vehicleresult;
        //读取csv临时文件
        Console.log("获取长途汽车班次线路数据文件存放位置" + GetLongdistanceCar_PATH);
        Vehicleresult = reader.read(ResourceUtil.getReader(GetLongdistanceCar_PATH, CharsetUtil.CHARSET_GBK), LongdistanceCarModel.class);
            Pattern pattern = Pattern.compile("[\\u4e00-\\u9fa5]");
            if (pattern.matcher(Vehicleresult.get(0).getMotcarriername()).find()==false){
                Vehicleresult = reader.read(ResourceUtil.getReader(GetLongdistanceCar_PATH, CharsetUtil.CHARSET_GBK), LongdistanceCarModel.class);
            }
        Console.log("获取长途汽车班次线路数据文件读取数据条数" + Vehicleresult.size());
        LongdistanceCarModel longdistanceCarModel = new LongdistanceCarModel();


        //创建实体类list集合，
        List<LongdistanceCar> longdistanceCarList = new ArrayList<LongdistanceCar>();
        //遍历临时文件一
        for (LongdistanceCarModel carModel : Vehicleresult) {
            LongdistanceCar longdistanceCar = new LongdistanceCar();

            //copy文件的值到实体类
            BeanUtils.copyProperties(carModel, longdistanceCar);
            longdistanceCar.setDrvdate(DateUtil.format(CommonUtils.OnlinecarHailingDate(carModel.getDrvdate()), "yyyy-MM-dd HH:mm:ss"));
            longdistanceCar.setDrvtime(DateUtil.format(CommonUtils.OnlinecarHailingDate(carModel.getDrvtime()), "yyyy-MM-dd HH:mm:ss"));
            longdistanceCar.setBusregtime(DateUtil.format(CommonUtils.OnlinecarHailingDate(carModel.getBusregtime()), "yyyy-MM-dd HH:mm:ss"));
            longdistanceCar.setCreatedate(DateUtil.format(CommonUtils.OnlinecarHailingDate(carModel.getCreatedate()), "yyyy-MM-dd HH:mm:ss"));

            longdistanceCar.setUpdateDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(carModel.getUpdateDate()), "yyyy-MM-dd HH:mm:ss"));
            //实体类添加到集合
            longdistanceCarList.add(longdistanceCar);
        }

        boolean result = false;
        Console.log("获取长途汽车班次线路数据条数-longdistanceCarList:" + longdistanceCarList.size());
        if (longdistanceCarList.size() > 0) {
            //保存或者更新数据
            result = iLongdistanceCarService.saveOrUpdateBatch(longdistanceCarList, longdistanceCarList.size());
            if (result) {
                Console.log("获取长途汽车班次线路数据信息请求成功 数据更新" + longdistanceCarList.size() + " 条");
                log.setDataCount(longdistanceCarList.size());
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("获取长途汽车班次线路数据保存成功");
            } else {
                Console.log("获获取长途汽车班次线路数据请求失败");
                log.setContent("获取长途汽车班次线路数据保存失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
        } else {
            log.setContent("无数据更新");
            log.setDataCount(0);
            log.setCode(ResultEnum.SUCCESS.getCode());
        }
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());

        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }
    }

    @RequestMapping("/importLongdistanceCar")
    @Transactional
    public void importLongdistanceCar(){
        TimeInterval timer = DateUtil.timer();

        SysLog log = new SysLog();
        log.setInterfaceName("获取长途汽车班次线路导入数据");
        log.setInterfaceNameUrl("/longdistanceCar/importLongdistanceCar");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途汽车班次线路csv文件本地临时路径
            String GetImportLongdistanceCar_PATH = iSysConfigService.getValueforName("GetImportLongdistanceCar_PATH");

//        Console.log("公交车辆基础信息one_URL：" + getLongdistanceCar_Url);
//        //删除临时文件
//        FileUtil.del(GetLongdistanceCar_PATH);
//        //请求文件下载到临时文件
//        long  reslutOneSize = HttpUtil.downloadFile(getLongdistanceCar_Url, FileUtil.file(GetLongdistanceCar_PATH));
//        if(reslutOneSize == 0){
//            return;
//        }

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("获取长途汽车班次线路数据文件存放位置" + GetImportLongdistanceCar_PATH);
            final List<LongdistanceCarModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetImportLongdistanceCar_PATH, CharsetUtil.CHARSET_UTF_8), LongdistanceCarModel.class);
            Console.log("获取长途汽车班次线路数据文件读取数据条数" + Vehicleresult.size());
            LongdistanceCarModel longdistanceCarModel = new LongdistanceCarModel();


            //创建实体类list集合，
            List<LongdistanceCar> longdistanceCarList = new ArrayList<LongdistanceCar>();
            List<List<LongdistanceCar>> lists = new ArrayList<>();
            Map<String, LongdistanceCarModel> map = new HashMap<String, LongdistanceCarModel>();
            for (LongdistanceCarModel longdistanceCar : Vehicleresult) {
                map.put(longdistanceCar.getId(), longdistanceCar);
            }

            Console.log("去重后数据条数" + map.size());
            //循环遍历
            int count = 0;
            Set<Map.Entry<String, LongdistanceCarModel>> entries = map.entrySet();
            for (Map.Entry<String, LongdistanceCarModel> entry : entries) {
                LongdistanceCarModel longdistaneCarModel = entry.getValue();
                count++;
                LongdistanceCar longdistanceCar = new LongdistanceCar();
                //copy文件的值到实体类
                BeanUtils.copyProperties(longdistaneCarModel, longdistanceCar);
                longdistanceCar.setDrvdate(DateUtil.format(CommonUtils.OnlinecarHailingDate(longdistaneCarModel.getDrvdate()), "yyyy-MM-dd HH:mm:ss"));
                longdistanceCar.setDrvtime(DateUtil.format(CommonUtils.OnlinecarHailingDate(longdistaneCarModel.getDrvtime()), "yyyy-MM-dd HH:mm:ss"));
                longdistanceCar.setBusregtime(DateUtil.format(CommonUtils.OnlinecarHailingDate(longdistaneCarModel.getBusregtime()), "yyyy-MM-dd HH:mm:ss"));
                longdistanceCar.setCreatedate(DateUtil.format(CommonUtils.OnlinecarHailingDate(longdistaneCarModel.getCreatedate()), "yyyy-MM-dd HH:mm:ss"));

                longdistanceCar.setUpdateDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(longdistaneCarModel.getUpdateDate()), "yyyy-MM-dd HH:mm:ss"));
                longdistanceCarList.add(longdistanceCar);
                if (longdistanceCarList.size() == 10000) {
                    lists.add(longdistanceCarList);
                    longdistanceCarList =new ArrayList<>();
                    Console.log("——导入长途汽车班次线路数据——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == map.size()) {
                    lists.add(longdistanceCarList);
                    Console.log("——导入长途汽车班次线路数据——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            boolean result = true;
            Console.log("获取长途汽车班次线路数据条数-longdistanceCarList:" + longdistanceCarList.size());
            for (List<LongdistanceCar> list : lists) {
                if (result) {
                    result = iLongdistanceCarService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入长途汽车班次线路数据——已导入数据" + list.size() + "   耗时" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入长途汽车班次线路数据——导入成功" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
//            if (longdistanceCarList.size() > 0) {
            //保存或者更新数据
//                result = iLongdistanceCarService.saveOrUpdateBatch(longdistanceCarList, longdistanceCarList.size());
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());

        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }

    }
}
