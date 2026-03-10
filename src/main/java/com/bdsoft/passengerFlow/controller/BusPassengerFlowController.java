package com.bdsoft.passengerFlow.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.drivingorgan.entity.Bfaa06DrvnTrainnYehu;
import com.bdsoft.drivingorgan.model.Bfaa06DrvnTrainnYehuModel;
import com.bdsoft.passengerFlow.entity.BusPassengerFlow;
import com.bdsoft.passengerFlow.model.BusPassengerFlowModel;
import com.bdsoft.passengerFlow.service.IBusPassengerFlowService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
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
 * 公交客流数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-16
 */
@RestController
@RequestMapping("/busPassengerFlow")
public class BusPassengerFlowController {

    @Autowired
    private IBusPassengerFlowService iBusPassengerFlowService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………公交客流数据信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getBusPassengerFlow");
        Console.log("公交客流数据获取接口链接==" + url);
        HttpUtil.get(url);
    }

    @RequestMapping("/setBusPassengerFlowData")
    public void setBusPassengerFlowData(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取公交客流数据信息");
        log.setInterfaceNameUrl("/busPassengerFlow/setBusPassengerFlowData");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //公交客流数据接口路径
            String GetBusPassengerFlow_URL = iSysConfigService.getValueforName("GetBusPassengerFlow_URL");
            //公交客流数据文件临时路径
            String GetBusPassengerFlow_FILE_PATH = iSysConfigService.getValueforName("GetBusPassengerFlow_FILE_PATH");

//            删除临时文件
            FileUtil.del(GetBusPassengerFlow_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetBusPassengerFlow_URL, FileUtil.file(GetBusPassengerFlow_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取驾培机构信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetBusPassengerFlow_FILE_PATH);
            final List<BusPassengerFlowModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetBusPassengerFlow_FILE_PATH, CharsetUtil.CHARSET_GBK), BusPassengerFlowModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());


            //创建实体类list集合，
            List<BusPassengerFlow> busPassengerFlowList = new ArrayList<BusPassengerFlow>();
            //遍历临时文件
            for (BusPassengerFlowModel busPassengerFlowModel : TrainnYehcresult) {
                BusPassengerFlow busPassengerFlow = new BusPassengerFlow();
                //copy文件的值到实体类
                BeanUtils.copyProperties(busPassengerFlowModel, busPassengerFlow);
                //实体类添加到集合
                busPassengerFlowList.add(busPassengerFlow);
            }
            boolean result = false;
            Console.log("获取公交客流数据条数-longdistanceCarList:" + busPassengerFlowList.size());
            if (busPassengerFlowList.size() > 0) {
                //保存或者更新数据
                result = iBusPassengerFlowService.saveOrUpdateBatch(busPassengerFlowList, busPassengerFlowList.size());
                if (result) {
                    Console.log("获取公交客流数据信息请求成功 数据更新" + busPassengerFlowList.size() + " 条");
                    log.setDataCount(busPassengerFlowList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取公交客流数据保存成功");
                } else {
                    Console.log("获取公交客流数据请求失败");
                    log.setContent("获取公交客流数据保存失败");
                    log.setCode(ResultEnum.FAIL.getCode());
                    log.setDataCount(0);
                }
            } else {
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("无数据更新");
                log.setDataCount(0);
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
