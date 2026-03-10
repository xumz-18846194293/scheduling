package com.bdsoft.trafficControlBayonet.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvData;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvRow;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.passengerFlow.entity.TaxiPassengerFlow;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.trafficControlBayonet.entity.TrafficControlBayonet;
import com.bdsoft.trafficControlBayonet.service.ITrafficControlBayonetService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 交管卡口数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-05
 */
@RestController
@RequestMapping("/trafficControlBayonet")
public class TrafficControlBayonetController {
    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    @Autowired
    private ITrafficControlBayonetService iTrafficControlBayonetService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………交管卡口数据信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrafficControlBayonet");
        Console.log("交管卡口数据获取接口链接==" + url);
        HttpUtil.get(url);
    }

    @RequestMapping("/SetTrafficControlBayonet")
    public void  SetTrafficControlBayonet(){
        SysLog log = new SysLog();
        log.setInterfaceName("交管卡口数据信息");
        log.setInterfaceNameUrl("/trafficControlBayonet/SetTrafficControlBayonet");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());

        //接口参数 yyyyMMdd日期
        String date = DateUtil.format(new Date(), "yyyyMMdd");
        try {
            //交管卡口数据接口路径
            String GetTrafficControlBayonet_URL = iSysConfigService.getValueforName("GetTrafficControlBayonet_URL");
            //交管卡口数据scv文件临时路径
            String GetTrafficControlBayonet_FILE_PATH = iSysConfigService.getValueforName("GetTrafficControlBayonet_FILE_PATH");
//            删除临时文件
            FileUtil.del(GetTrafficControlBayonet_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetTrafficControlBayonet_URL+date, FileUtil.file(GetTrafficControlBayonet_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取交管卡口数据信息Download size: " + reslutOneSize);

            CsvReader reader = CsvUtil.getReader();
            Console.log("文件存放位置" + GetTrafficControlBayonet_FILE_PATH);
            //从文件中读取CSV数据
            CsvData data = reader.read(FileUtil.file(GetTrafficControlBayonet_FILE_PATH), CharsetUtil.CHARSET_UTF_8);
            List<CsvRow> rows = data.getRows();
            Console.log("文件读取数据条数" + rows.size());

            List<TrafficControlBayonet> trafficControlBayonetList=new ArrayList<>();
            //遍历行数据放到实体类中
            for (CsvRow csvRow : rows) {
                TrafficControlBayonet trafficControlBayonet=new TrafficControlBayonet();
                List<String> rawList = csvRow.getRawList();
                trafficControlBayonet.setUuid(IdUtil.simpleUUID());
                trafficControlBayonet.setBayonetNumber(rawList.get(0));
                trafficControlBayonet.setBayonetName(rawList.get(1));
                trafficControlBayonet.setCarNumber(rawList.get(2));
                trafficControlBayonet.setVehicleType(rawList.get(3));
                trafficControlBayonet.setGpsDate(rawList.get(4));
                trafficControlBayonet.setBayonetLongitude(rawList.get(5));
                trafficControlBayonet.setBayonetLatitude(rawList.get(6));
                trafficControlBayonetList.add(trafficControlBayonet);
            }
            boolean result = false;
            Console.log("获取交管卡口数据条数-trafficControlBayonetList:" + trafficControlBayonetList.size());
            if (trafficControlBayonetList.size() > 0) {
                //保存或者更新数据
                result = iTrafficControlBayonetService.saveOrUpdateBatch(trafficControlBayonetList, trafficControlBayonetList.size());
                if (result) {
                    Console.log("获取交管卡口数据信息请求成功 数据更新" + trafficControlBayonetList.size() + " 条");
                    log.setDataCount(trafficControlBayonetList.size());
                    log.setContent("获取交管卡口数据信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("获取交管卡口数据信息请求失败");
                    log.setContent("获取交管卡口数据信息保存失败");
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
