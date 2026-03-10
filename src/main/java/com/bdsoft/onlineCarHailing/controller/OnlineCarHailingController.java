package com.bdsoft.onlineCarHailing.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * 网约车 数据接收定时任务
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName OnlineCarHailingController.java
 * @createTime 2022年08月05日 16:35:00
 */
@RestController
@RequestMapping("/onlineCarHailing")
@Log4j
public class OnlineCarHailingController {

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………网约车数据接收定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("get_OnlineCarHailing_BD_URL");
        Console.log("网约车数据接收定时任务获取接口链接=="+url);
        HttpUtil.get(url);

    }

    //获取网约车数据
    @RequestMapping("/getOnlineCarHailing")
    public void getOnlineCarHailing() {
        SysLog sysLog = new SysLog();
        sysLog.setInterfaceName("网约车数据接收定时任务");
        sysLog.setInterfaceNameUrl("/onlineCarHailing/getOnlineCarHailing");
        sysLog.setCreateTime(new Date());
        try {
            //驾驶员处罚信息
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_CFXX_BD_URL");
                    log.info("…………驾驶员处罚信息-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //乘客备案
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_CKBA_BD_URL");
                    log.info("…………乘客备案-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //乘客黑名单
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_CKBL_BD_URL");
                    log.info("…………乘客黑名单-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //乘客评价
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_CKPJ_BD_URL");
                    log.info("…………乘客评价-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //车辆保险信息
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_CLBX_BD_URL");
                    log.info("…………车辆保险信息-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //平台公司服务所在地服务机构信息
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_JGXX_BD_URL");
                    log.info("…………平台公司服务所在地服务机构信息-定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //司机培训信息
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_SJPX_BD_URL");
                    log.info("…………司机培训信息--定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

            //司机信誉信息
            ThreadUtil.execute(new Runnable() {
                @Override
                public void run() {
                    String url = iSysConfigService.getValueforName("ONLINECAR_T_NCP_SJXY_BD_URL");
                    log.info("…………司机培训信息--定时抽取开始………"+ url);
                    HttpUtil.get(url);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            sysLog.setContent("程序异常:" + e.getMessage());
            sysLog.setDataCount(0);
        }
        //保存日志
        iSysLogService.save(sysLog);
    }
}
