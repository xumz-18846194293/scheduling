package com.bdsoft.dataToGxsjsj.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;
import com.bdsoft.dataMonitorLog.enums.DataMonitorEnum;
import com.bdsoft.dataMonitorLog.service.DataMonitorLogService;
import com.bdsoft.dataToGxsjsj.service.*;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/synDataToGxsjsj")
@Slf4j
public class SynDataToGxsjsjController {


    @Resource
    private ArchiveVehBaseService archiveVehBaseService;

    @Resource
    private ArchiveVehPermitService archiveVehPermitService;

    @Resource
    private ArchiveEnterpriseBaseService archiveEnterpriseBaseService;

    @Resource
    private ArchiveEnterprisePermitService archiveEnterprisePermitService;

    @Resource
    private ArchivePersonBaseService archivePersonBaseService;

    @Resource
    private ArchivePersonPermitService archivePersonPermitService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……推送车辆基本信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synClBaseInfoToGxsjsj");
        Console.log("推送车辆基本信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushClBaseInfo")
    public void pushClBaseInfo() {
        try {
            log.info("开始推送车辆基本信息到GXSJSJ...");
            archiveVehBaseService.pushClBaseInfo();
            log.info("推送车辆基本信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送车辆基本信息到GXSJSJ异常:", e);
        }
    }


    /*
     * 定时任务2
     * */
    public void timedTask2() {
        Console.log("……推送车辆许可信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synClLicenseInfoToGxsjsj");
        Console.log("推送车辆许可信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushClLicenseInfo")
    public void pushClLicenseInfo() {
        try {
            log.info("开始推送车辆许可信息到GXSJSJ...");
            archiveVehPermitService.pushClLicenseInfo();
            log.info("推送车辆许可信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送车辆许可信息到GXSJSJ异常:", e);
        }
    }

    /*
     * 定时任务3
     * */
    public void timedTask3() {
        Console.log("……推送企业基本信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synComBaseInfoToGxsjsj");
        Console.log("推送企业基本信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushComBaseInfo")
    public void pushComBaseInfo() {
        try {
            log.info("开始企业基本信息到GXSJSJ...");
            archiveEnterpriseBaseService.pushComBaseInfo();
            log.info("推送企业基本信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送企业基本信息到GXSJSJ异常:", e);
        }
    }

    /*
     * 定时任务4
     * */
    public void timedTask4() {
        Console.log("……推送企业许可信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synComLicenseInfoToGxsjsj");
        Console.log("推送企业许可信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushComLicenseInfo")
    public void pushComLicenseInfo() {
        try {
            log.info("开始推送企业许可信息到GXSJSJ...");
            archiveEnterprisePermitService.pushComLicenseInfo();
            log.info("推送企业许可信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送企业许可信息到GXSJSJ接口异常==", e);
        }
    }

    /*
     * 定时任务5
     * */
    public void timedTask5() {
        Console.log("……推送人员基础信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synPeopleBaseInfoToGxsjsj");
        Console.log("推送人员基础信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushPeopleBaseInfo")
    public void pushPeopleBaseInfo() {
        try {
            log.info("开始推送人员基础信息到GXSJSJ...");
            archivePersonBaseService.pushPeopleBaseInfo();
            log.info("推送人员基础信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送人员基础信息到GXSJSJ异常:", e);
        }
    }

    /*
     * 定时任务6
     * */
    public void timedTask6() {
        Console.log("……推送人员许可信息到GXSJSJ定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("synPeopleLicenseInfoToGxsjsj");
        Console.log("推送人员许可信息到GXSJSJ接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("pushPeopleLicenseInfo")
    public void pushPeopleLicenseInfo() {
        try {
            log.info("开始推送人员许可信息到GXSJSJ...");
            archivePersonPermitService.pushPeopleLicenseInfo();
            log.info("推送人员许可信息到GXSJSJ完成");
        } catch (Exception e) {
            log.error("推送人员许可信息到GXSJSJ异常:", e);
        }
    }

}
