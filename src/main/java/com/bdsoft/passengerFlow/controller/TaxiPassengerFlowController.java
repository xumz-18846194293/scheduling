package com.bdsoft.passengerFlow.controller;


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
import com.bdsoft.passengerFlow.service.ITaxiPassengerFlowService;
import com.bdsoft.passengerFlow.service.ITrackPassengerFlowService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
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
 * 出租车客流 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-05
 */
@RestController
@RequestMapping("/taxiPassengerFlow")
public class TaxiPassengerFlowController {
    @Autowired
    private ITaxiPassengerFlowService iTaxiPassengerFlowService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………出租车客流数据信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTaxiPassengerFlow");
        Console.log("出租车客流据获取接口链接==" + url);
        HttpUtil.get(url);
    }

    @RequestMapping("/setTaxiPassengerFlow")
    public void setTaxiPassengerFlow(){
        SysLog log = new SysLog();
        log.setInterfaceName("出租车客流数据信息");
        log.setInterfaceNameUrl("/taxiPassengerFlow/setTaxiPassengerFlow");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());

        //接口参数 yyyyMMdd日期
        String date = DateUtil.format(new Date(), "yyyyMMdd");
        try {
            //出租车客流据接口路径
            String GetTaxiPassengerFlow_URL = iSysConfigService.getValueforName("GetTaxiPassengerFlow_URL");
            //出租车客流数据文件临时路径
            String GetTaxiPassengerFlow_FILE_PATH = iSysConfigService.getValueforName("GetTaxiPassengerFlow_FILE_PATH");
//            删除临时文件
            FileUtil.del(GetTaxiPassengerFlow_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetTaxiPassengerFlow_URL+date, FileUtil.file(GetTaxiPassengerFlow_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取驾培机构信息Download size: " + reslutOneSize);

            CsvReader reader = CsvUtil.getReader();
            Console.log("文件存放位置" + GetTaxiPassengerFlow_FILE_PATH);
            //从文件中读取CSV数据
            CsvData data = reader.read(FileUtil.file(GetTaxiPassengerFlow_FILE_PATH),CharsetUtil.CHARSET_UTF_8);
            List<CsvRow> rows = data.getRows();
            Console.log("文件读取数据条数" + rows.size());

            List<TaxiPassengerFlow> taxiPassengerFlowList=new ArrayList<>();
            //遍历行数据放到实体类中
            for (CsvRow csvRow : rows) {
                TaxiPassengerFlow taxiPassengerFlow=new TaxiPassengerFlow();
                List<String> rawList = csvRow.getRawList();
                taxiPassengerFlow.setCarNumber(rawList.get(1));
                taxiPassengerFlow.setDataTime(rawList.get(0));
                taxiPassengerFlow.setBoardingStation(rawList.get(2));
                taxiPassengerFlow.setBoardingTime(rawList.get(3));
                taxiPassengerFlow.setAlightingStation(rawList.get(4));
                taxiPassengerFlow.setAlightingTime(rawList.get(5));
                taxiPassengerFlow.setMlieage(rawList.get(6));
                taxiPassengerFlow.setUuid(IdUtil.simpleUUID());
                taxiPassengerFlowList.add(taxiPassengerFlow);
            }
            boolean result = false;
            Console.log("获取出租车客流数据条数-longdistanceCarList:" + taxiPassengerFlowList.size());
            if (taxiPassengerFlowList.size() > 0) {
                //保存或者更新数据
                result = iTaxiPassengerFlowService.saveOrUpdateBatch(taxiPassengerFlowList, taxiPassengerFlowList.size());
                if (result) {
                    Console.log("获取出租车客流数据信息请求成功 数据更新" + taxiPassengerFlowList.size() + " 条");
                    log.setDataCount(taxiPassengerFlowList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取出租车客流数据保存成功");
                } else {
                    Console.log("获取出租车客流数据请求失败");
                    log.setContent("获取出租车客流数据保存失败");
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
