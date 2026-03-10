package com.bdsoft.pushGxsjsjCaseToSfj.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.pushGxsjsjCaseToSfj.service.PushGxsjsjCaseToSfjService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 推送GXSJSJ模式下1包数据直接到司法局前置机
 * @date 2025/3/6 9:07
 */
@RestController
@RequestMapping("/caseShare/gxsjsj")
@Slf4j
public class PushGxsjsjCaseToSfjController {

    @Resource
    private ISysLogService iSysLogService;

    @Resource
    private PushGxsjsjCaseToSfjService pushGxsjsjCaseToSfjService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………推送GXSJSJ模式下1包数据直接到司法局前置机定时任务调用……………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("pushGxsjsjCaseToSfj");
        Console.log("推送GXSJSJ模式下1包数据直接到司法局前置机定时任务URL==" + url);
        HttpUtil.get(url);
    }

    /**
     * @description: 推送GXSJSJ模式下1包数据直接到司法局前置机
     * @author 徐明志
     * @date 2025/3/6 9:10
     * @version 1.0
     */
    @GetMapping("/pushGxsjsjCaseToSfj")
    public ResultData pushGxsjsjCaseToSfj(String jcjssj) {
        log.info("====执行司法局--推送GXSJSJ模式下1包数据直接到司法局前置机start====");
        SysLog syslog = new SysLog();
        syslog.setInterfaceName("推送一包案件(GXSJSJ)到司法局前置机库(GXZFZD)");
        syslog.setInterfaceNameUrl("/caseShare/gxsjsj/pushGxsjsjCaseToSfj");
        syslog.setType("数据交换共享程序监测内容");
        syslog.setStartTime(new Date());
        ResultData resultData = new ResultData();
        try {
            if (StrUtil.isEmpty(jcjssj)) {
                jcjssj = "2026-01-01 00:00:00";
            }
            resultData = pushGxsjsjCaseToSfjService.pushGxsjsjCaseToSfj(jcjssj);
            syslog.setCode(ResultEnum.SUCCESS.getCode());
            syslog.setDataCount(Integer.valueOf(String.valueOf(resultData.getData())));

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String dateString = sdf.format(new Date());
            log.info("【pushGxsjsjCaseToSfj】任务于【" + dateString + "】【推送司法局commonCase成功了】数据量为：" + resultData.getData());
            return resultData;
        } catch (Exception e) {
            log.error("【推送司法局commonCase失败了】异常：", e);
            System.out.println("【推送司法局commonCase失败了】=" + e.getMessage());
            syslog.setCode(ResultEnum.FAIL.getCode());
            syslog.setContent("执行司法局一般案件共享-插入新增数据失败：" + e.getMessage());
            syslog.setDataCount(0);
            e.printStackTrace();
            log.error("【推送司法局commonCase失败了】异常终止了");
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局一般案件共享-插入新增数据失败" + e.getMessage());
        } finally {
            //保存日志
            syslog.setCreateTime(new Date());
            syslog.setEndTime(new Date());
            iSysLogService.save(syslog);
        }
    }


    /**
     * 根据dddh查询数据并推送
     * @param dddh   案号
     * @return ResultData
     */
    @GetMapping("/pushGxsjsjCaseByCaseId")
    public ResultData pushGxsjsjCaseByCaseId(String dddh) {
        log.info("====执行司法局--推送GXSJSJ模式下1包数据直接到司法局前置机start====");
        SysLog syslog = new SysLog();
        syslog.setInterfaceName("推送一包案件(GXSJSJ)到司法局前置机库(GXZFZD)");
        syslog.setInterfaceNameUrl("/caseShare/gxsjsj/pushGxsjsjCaseByCaseId");
        syslog.setType("数据交换共享程序监测内容");
        syslog.setStartTime(new Date());
        ResultData resultData = null;
        try {
            resultData = pushGxsjsjCaseToSfjService.pushGxsjsjCaseByCaseId(dddh);
            syslog.setCode(ResultEnum.SUCCESS.getCode());
            syslog.setDataCount(1);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String dateString = sdf.format(new Date());
            log.info("【pushGxsjsjCaseByCaseId】任务于【" + dateString + "】【单条推送司法局commonCase成功了】数据量为：1");
            return resultData;
        } catch (Exception e) {
            log.error("【推送司法局commonCase失败了】异常：", e);
            System.out.println("【推送司法局commonCase失败了】=" + e.getMessage());
            syslog.setCode(ResultEnum.FAIL.getCode());
            syslog.setContent("执行司法局一般案件共享-插入新增数据失败：" + e.getMessage());
            syslog.setDataCount(0);
            e.printStackTrace();
            log.error("【推送司法局commonCase失败了】异常终止了");
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局一般案件共享-插入新增数据失败" + e.getMessage());
        } finally {
            //保存日志
            syslog.setCreateTime(new Date());
            syslog.setEndTime(new Date());
            iSysLogService.save(syslog);
        }
    }

    /**
     * @description: 重新推送司法局报错数据
     * @author 徐明志
     * @date 2025/3/6 9:45
     * @version 1.0
     */
    @GetMapping("/pushGxsjsjErrorCaseToSfj")
    public ResultData pushGxsjsjErrorCaseToSfj(String jcjssj, String erroMsg) {
        log.info("====执行司法局--重新推送司法局报错数据====");
        try {
            if (StrUtil.isEmpty(jcjssj)) {
                jcjssj = "2024-01-01 00:00:00";
            }
            ResultData resultData = pushGxsjsjCaseToSfjService.pushGxsjsjErrorCaseToSfj(jcjssj, erroMsg);
            return resultData;
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局一般案件共享-插入新增数据失败");
        }
    }


}
