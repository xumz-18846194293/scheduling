package com.bdsoft.onlineCarHailing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.emptyDriveNumber.entity.KsNumber;
import com.bdsoft.emptyDriveNumber.model.KsNumberModel;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingPeople;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingPeopleModel;
import com.bdsoft.onlineCarHailing.service.IOnlineCarHailingPeopleService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 网约车驾驶人信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@RestController
@RequestMapping("/onlineCarHailingPeople")
public class OnlineCarHailingPeopleController {

    @Autowired
    private IOnlineCarHailingPeopleService iOnlineCarHailingPeopleService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………网约车驾驶人信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getOnlineCarHailingPeople");
        Console.log("网约车驾驶人信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入网约车驾驶人信息
     */
    @RequestMapping("/setOnlineCarHailingPeople")
    public void setOnlineCarHailingPeople(){
        TimeInterval timer = DateUtil.timer();

        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车驾驶人信息1");
        log.setInterfaceNameUrl("/onlineCarHailingPeople/setOnlineCarHailingPeople");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //网约车驾驶人信息接口地址
            String GetOnlineCarHailingPeople_URL = iSysConfigService.getValueforName("GetOnlineCarHailingPeople_URL");
            //网约车驾驶人信息csv文件本地临时路径
            String GetOnlineCarHailingPeople_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingPeople_FILE_PATH");

//            删除临时文件
            FileUtil.del(GetOnlineCarHailingPeople_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetOnlineCarHailingPeople_URL, FileUtil.file(GetOnlineCarHailingPeople_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("网约车驾驶人信息Download size: " + reslutOneSize);

            List<List<OnlineCarHailingPeople>> lists = new ArrayList<List<OnlineCarHailingPeople>>();
            List<OnlineCarHailingPeople> onlineCarHailingPeopleList = new ArrayList<OnlineCarHailingPeople>();

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingPeople_FILE_PATH);
            final List<OnlineCarHailingPeopleModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingPeople_FILE_PATH, CharsetUtil.CHARSET_GBK), OnlineCarHailingPeopleModel.class);
            int count = 0;
            Console.log("文件读取数据条数" + Vehicleresult.size());
            Map<String,OnlineCarHailingPeople> map=new HashMap();

            //遍历临时文件一
            for (OnlineCarHailingPeopleModel model : Vehicleresult) {
//                count++;
                OnlineCarHailingPeople onlineCarHailingPeople = new OnlineCarHailingPeople();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, onlineCarHailingPeople);

                //单独处理时间
                if (!model.getId().isEmpty()){
                    onlineCarHailingPeople.setBirthday(CommonUtils.OnlinecarHailingDate(model.getBirthday()));
                    onlineCarHailingPeople.setDriverLicenseTime(CommonUtils.OnlinecarHailingDate(model.getDriverLicenseTime()));
                    onlineCarHailingPeople.setContractAwardTime(CommonUtils.OnlinecarHailingDate(model.getContractAwardTime()));
                    onlineCarHailingPeople.setContractInsureTime(CommonUtils.OnlinecarHailingDate(model.getContractInsureTime()));
                    onlineCarHailingPeople.setFirstTime(CommonUtils.OnlinecarHailingDate(model.getFirstTime()));
                    onlineCarHailingPeople.setBeginTime(CommonUtils.OnlinecarHailingDate(model.getBeginTime()));
                    onlineCarHailingPeople.setEndTime(CommonUtils.OnlinecarHailingDate(model.getEndTime()));
                    onlineCarHailingPeople.setDeviateTime(CommonUtils.OnlinecarHailingDate(model.getDeviateTime()));
                    onlineCarHailingPeople.setClcyzgzTime(CommonUtils.OnlinecarHailingDate(model.getClcyzgzTime()));
                    onlineCarHailingPeople.setExamPassStartTime(CommonUtils.OnlinecarHailingDate(model.getExamPassStartTime()));
                    onlineCarHailingPeople.setExamPassEndTime(CommonUtils.OnlinecarHailingDate(model.getExamPassEndTime()));
                    onlineCarHailingPeople.setAddothertime(CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                    onlineCarHailingPeople.setEditothertime(CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                    onlineCarHailingPeople.setCreateTime(CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                    onlineCarHailingPeople.setUpdateTime(CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                    onlineCarHailingPeople.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                    onlineCarHailingPeople.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                    onlineCarHailingPeople.setWarehousingTime(sim.parse(format));
                    map.put(onlineCarHailingPeople.getId(),onlineCarHailingPeople);
                }
            }
            for (String key : map.keySet()) {
                count++;
                onlineCarHailingPeopleList.add(map.get(key));
                if (onlineCarHailingPeopleList.size() == 10000) {
                    lists.add(onlineCarHailingPeopleList);
                    onlineCarHailingPeopleList = new ArrayList<>();
                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == map.size()) {
                    lists.add(onlineCarHailingPeopleList);
                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }

            if (count > 0) {
                Console.log("——导入网约车驾驶人信息——准备入库数据量" + count);
                QueryWrapper queryWrapper = new QueryWrapper<>();
                iOnlineCarHailingPeopleService.remove(queryWrapper);
                //保存或更新到数据库
                Boolean result = true;
                for ( List<OnlineCarHailingPeople> list : lists) {
                    if (result) {
                        result = iOnlineCarHailingPeopleService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入网约车驾驶人信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }
                if (result) {
                    Console.log("——导入网约车驾驶人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            }else {
                Console.log("无数据" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("无数据");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }

        }catch (Exception e){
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


    /**
     * 导入网约车驾驶人信息
     */
    @RequestMapping("/setOnlineCarPeople")
    public void setOnlineCarPeople(){
        TimeInterval timer = DateUtil.timer();

        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车驾驶人信息2");
        log.setInterfaceNameUrl("/onlineCarHailingPeople/setOnlineCarPeople");
        log.setCreateTime(new Date());
        try {
            //网约车驾驶人信息接口地址
            String GetOnlineCarHailingPeople_URL = iSysConfigService.getValueforName("GetOnlineCarHailingPeople_URL");
            //网约车驾驶人信息csv文件本地临时路径
            String GetOnlineCarHailingPeople_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingPeople_FILE_PATH");


            List<List<OnlineCarHailingPeople>> lists = new ArrayList<List<OnlineCarHailingPeople>>();
            List<OnlineCarHailingPeople> onlineCarHailingPeopleList = new ArrayList<OnlineCarHailingPeople>();

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingPeople_FILE_PATH);
            final List<OnlineCarHailingPeopleModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingPeople_FILE_PATH, CharsetUtil.CHARSET_GBK), OnlineCarHailingPeopleModel.class);
            int count = 0;
            Console.log("文件读取数据条数" + Vehicleresult.size());
            Map<String,OnlineCarHailingPeople> map=new HashMap();
            //遍历临时文件一
            for (OnlineCarHailingPeopleModel model : Vehicleresult) {
                OnlineCarHailingPeople onlineCarHailingPeople = new OnlineCarHailingPeople();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, onlineCarHailingPeople);

                //单独处理时间
                if (!model.getId().isEmpty() && model.getId()!=null){
                    onlineCarHailingPeople.setBirthday(CommonUtils.OnlinecarHailingDate(model.getBirthday()));
                    onlineCarHailingPeople.setDriverLicenseTime(CommonUtils.OnlinecarHailingDate(model.getDriverLicenseTime()));
                    onlineCarHailingPeople.setContractAwardTime(CommonUtils.OnlinecarHailingDate(model.getContractAwardTime()));
                    onlineCarHailingPeople.setContractInsureTime(CommonUtils.OnlinecarHailingDate(model.getContractInsureTime()));
                    onlineCarHailingPeople.setFirstTime(CommonUtils.OnlinecarHailingDate(model.getFirstTime()));
                    onlineCarHailingPeople.setBeginTime(CommonUtils.OnlinecarHailingDate(model.getBeginTime()));
                    onlineCarHailingPeople.setEndTime(CommonUtils.OnlinecarHailingDate(model.getEndTime()));
                    onlineCarHailingPeople.setDeviateTime(CommonUtils.OnlinecarHailingDate(model.getDeviateTime()));
                    onlineCarHailingPeople.setClcyzgzTime(CommonUtils.OnlinecarHailingDate(model.getClcyzgzTime()));
                    onlineCarHailingPeople.setExamPassStartTime(CommonUtils.OnlinecarHailingDate(model.getExamPassStartTime()));
                    onlineCarHailingPeople.setExamPassEndTime(CommonUtils.OnlinecarHailingDate(model.getExamPassEndTime()));
                    onlineCarHailingPeople.setAddothertime(CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                    onlineCarHailingPeople.setEditothertime(CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                    onlineCarHailingPeople.setCreateTime(CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                    onlineCarHailingPeople.setUpdateTime(CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                    onlineCarHailingPeople.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                    onlineCarHailingPeople.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                    onlineCarHailingPeople.setWarehousingTime(sim.parse(format));
                    map.put(onlineCarHailingPeople.getId(),onlineCarHailingPeople);
                }

                System.out.println("id==="+onlineCarHailingPeople.getId()+"————————————————————"+onlineCarHailingPeople.getCertificateNo());

            }
            for (String key : map.keySet()) {
                count++;
                onlineCarHailingPeopleList.add(map.get(key));
                if (onlineCarHailingPeopleList.size() == 10000) {
                    lists.add(onlineCarHailingPeopleList);
                    onlineCarHailingPeopleList = new ArrayList<>();
                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == Vehicleresult.size()) {
                    lists.add(onlineCarHailingPeopleList);
                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (count > 0) {
                Console.log("——导入网约车驾驶人信息——准备入库数据量" + count);
                QueryWrapper queryWrapper = new QueryWrapper<>();
                iOnlineCarHailingPeopleService.remove(queryWrapper);
                //保存或更新到数据库
                Boolean result = true;
                for ( List<OnlineCarHailingPeople> list : lists) {
                    if (result) {
                        result = iOnlineCarHailingPeopleService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入网约车驾驶人信息——已导入数据" + count + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }
                if (result) {
                    Console.log("——导入网约车驾驶人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入成功");
                    log.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入失败");
                    log.setDataCount(0);
                }
            }else {
                Console.log("无数据" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("无数据");
                log.setDataCount(0);
            }

        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
        }
        //保存日志
        iSysLogService.save(log);
    }
}
