package com.bdsoft.longdistancebus.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.longDistanceCar.entity.LongdistanceCar;
import com.bdsoft.longDistanceCar.model.LongdistanceCarModel;
import com.bdsoft.longdistancebus.entity.LongdistanceBus;
import com.bdsoft.longdistancebus.model.LongdistanceBusModel;
import com.bdsoft.longdistancebus.service.ILongdistanceBusService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.regex.Pattern;

/**
 * <p>
 * 长途客运报班表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@RestController
@RequestMapping("/longdistanceBus")
public class LongdistanceBusController {
    @Autowired //注入长途客运报班表service层
    private ILongdistanceBusService iLongdistanceBusService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;




    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………长途客运报班信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getLongDistanceBus");
        Console.log("长途客运报班信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }



    @RequestMapping("/setLongdistanceBus")
    @Transactional
    public void setLongdistanceBus(){

        SysLog log = new SysLog();
        log.setInterfaceName("获取长途客运报班数据");
        log.setInterfaceNameUrl("/longdistanceBus/setLongdistanceBus");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途客运报班接口路径
            String getLongDistanceBus_Url = iSysConfigService.getValueforName("getLongDistanceBus_Url");
            //长途汽车班次线路csv文件本地临时路径
            String GetLongDistabceBus_PATH = iSysConfigService.getValueforName("GetLongDistabceBus_PATH");

            Console.log("长途客运报班URL：" + getLongDistanceBus_Url);
            //删除临时文件
            FileUtil.del(GetLongDistabceBus_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getLongDistanceBus_Url, FileUtil.file(GetLongDistabceBus_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            List<LongdistanceBusModel> Vehicleresult;
            //读取csv临时文件
            Console.log("获取长途客运报班数据文件存放位置" + GetLongDistabceBus_PATH);
            Vehicleresult = reader.read(ResourceUtil.getReader(GetLongDistabceBus_PATH, CharsetUtil.CHARSET_UTF_8), LongdistanceBusModel.class);
            Pattern pattern = Pattern.compile("[\\u4e00-\\u9fa5]");

            if (pattern.matcher(Vehicleresult.get(0).getBustypename()).find()==false){
                Vehicleresult = reader.read(ResourceUtil.getReader(GetLongDistabceBus_PATH, CharsetUtil.CHARSET_GBK), LongdistanceBusModel.class);
            }
            Console.log("获取长途客运报班数据文件读取数据条数" + Vehicleresult.size());
            LongdistanceBusModel longdistanceBusModel = new LongdistanceBusModel();

            //创建实体类list集合，
            List<LongdistanceBus> longdistanceBusesList = new ArrayList<LongdistanceBus>();
            Map<String,LongdistanceBus> map=new HashMap();
            //遍历临时文件一
            for (LongdistanceBusModel busModel : Vehicleresult) {
                LongdistanceBus longdistanceBus = new LongdistanceBus();
//                longdistanceBus.setDrvdate(DateUtil.parse(busModel.getDrvdate()));
                //copy文件的值到实体类
                longdistanceBus.setDrvdate(busModel.getDrvdate());
                BeanUtils.copyProperties(busModel, longdistanceBus);
                //实体类添加到集合
                map.put(busModel.getId(),longdistanceBus);
            }
            for (String key : map.keySet()) {
                longdistanceBusesList.add(map.get(key));
            }
            boolean result = false;
            Console.log("获取长途客运报班数据条数-longdistanceCarList:" + longdistanceBusesList.size());
            if (longdistanceBusesList.size() > 0) {
                //保存或者更新数据
                result = iLongdistanceBusService.saveOrUpdateBatch(longdistanceBusesList, longdistanceBusesList.size());
                if (result) {
                    Console.log("获取长途客运报班数据信息请求成功 数据更新" + longdistanceBusesList.size() + " 条");
                    log.setDataCount(longdistanceBusesList.size());
                    log.setContent("获取长途客运报班数据保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("获取长途客运报班数据请求失败");
                    log.setContent("获取长途客运报班数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }
        }catch (Exception e){
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }
    }

}
