package com.bdsoft.trafficManagementBureau.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.trafficManagementBureau.entity.TrafficManagementBureauPeople;
import com.bdsoft.trafficManagementBureau.entity.TrafficManagementBureauVehicle;
import com.bdsoft.trafficManagementBureau.model.TrafficManagementBureauPeopleModel;
import com.bdsoft.trafficManagementBureau.model.TrafficManagementBureauVehicleModel;
import com.bdsoft.trafficManagementBureau.service.ITrafficManagementBureauVehicleService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 交管局车违法信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@RestController
@RequestMapping("/trafficManagementBureauVehicle")
public class TrafficManagementBureauVehicleController {

    @Autowired
    private ITrafficManagementBureauVehicleService iTrafficManagementBureauVehicleService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………交管局车违法信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrafficManagementBureauVehicle");
        Console.log("交管局车违法信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("/setTrafficManagementBureauVehicle")
    public void setTrafficManagementBureauVehicle(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取交管局车违法信息");
        log.setInterfaceNameUrl("/trafficManagementBureauVehicle/setTrafficManagementBureauVehicle");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //交管局人违法信息接口地址
            String GetTrafficManagementBureauVehicle_URL = iSysConfigService.getValueforName("GetTrafficManagementBureauVehicle_URL");
            //交管局人违法信息csv文件本地临时地址
            String GetTrafficManagementBureauVehicle_FILE_PATH = iSysConfigService.getValueforName("GetTrafficManagementBureauVehicle_FILE_PATH");
            //删除临时文件
            FileUtil.del(GetTrafficManagementBureauVehicle_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetTrafficManagementBureauVehicle_URL, FileUtil.file(GetTrafficManagementBureauVehicle_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取交管局车违法信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetTrafficManagementBureauVehicle_FILE_PATH);
            final List<TrafficManagementBureauVehicleModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetTrafficManagementBureauVehicle_FILE_PATH, CharsetUtil.CHARSET_UTF_8), TrafficManagementBureauVehicleModel
                    .class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            List<TrafficManagementBureauVehicle> trafficManagementBureauVehicleList = new ArrayList<TrafficManagementBureauVehicle>();
            //遍历临时文件
            for (TrafficManagementBureauVehicleModel model : TrainnYehcresult) {
                TrafficManagementBureauVehicle trafficManagementBureauVehicle = new TrafficManagementBureauVehicle();
                BeanUtils.copyProperties(model, trafficManagementBureauVehicle);
                trafficManagementBureauVehicle.setCreateDate(new Date());

                if (!StrUtil.isBlankIfStr(model.getCreateDate())){
                    trafficManagementBureauVehicle.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    trafficManagementBureauVehicle.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getDataUpdateTime())){
                    trafficManagementBureauVehicle.setDataUpdateTime(CommonUtils.OnlinecarHailingDate(model.getDataUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getIllegalTime())){
                    trafficManagementBureauVehicle.setIllegalTime(CommonUtils.OnlinecarHailingDate(model.getIllegalTime()));
                }
                trafficManagementBureauVehicleList.add(trafficManagementBureauVehicle);
            }
            boolean result = false;
            Console.log("获取交管局车违法信息数据条数-trafficManagementBureauVehicleList:" + trafficManagementBureauVehicleList.size());
            if (trafficManagementBureauVehicleList.size() > 0) {
                //保存或者更新数据
                result = iTrafficManagementBureauVehicleService.saveOrUpdateBatch(trafficManagementBureauVehicleList, trafficManagementBureauVehicleList.size());
                if (result) {
                    Console.log("获取交管局车违法信息请求成功 数据更新" + trafficManagementBureauVehicleList.size() + " 条");
                    log.setDataCount(trafficManagementBureauVehicleList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取交管局车违法信息保存成功");
                } else {
                    Console.log("获取交管局车违法信息请求失败");
                    log.setContent("获取交管局车违法信息保存失败");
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
