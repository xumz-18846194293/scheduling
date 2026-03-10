package com.bdsoft.bigScreenExtract.common.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService2;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzbb;
import com.bdsoft.bigScreenExtract.fzjd.entity.DpFzjdNzdzbb;
import com.bdsoft.bigScreenExtract.fzjd.service.DpFzjdNzbbService;
import com.bdsoft.bigScreenExtract.fzjd.service.DpFzjdNzdzbbService;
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

import java.util.Date;
import java.util.List;

/**
 * 大屏法治监督定时抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName DpFzjdNzbbController.java
 * @createTime 2022年05月31日 09:09:00
 */
@RestController
@RequestMapping("/bigScreenExtract/common")
@Slf4j
public class DpCommonController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private DpCommonService dpCommonService;

    @Autowired
    private DpCommonService2 dpCommonService2;

    /**
     * 大屏抽取初始化
     * @Date: 2022-5-31 9:35
     **/
    @GetMapping("/extract_DP_INIT_All")
    public ResultData extractInit(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-初始化");
        log.setInterfaceNameUrl("/bigScreenExtract/common/extract_DP_INIT_All");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-初始化成功");
            dpCommonService.doBeforeInsert();
//            dpCommonService2.doBeforeInsert();
            Console.log("抽取大屏-初始化成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-初始化成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-初始化失败:" + e.getMessage());
            Console.log("抽取大屏-初始化失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-初始化失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-初始化
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_DP_INIT_All");
                log.info("…………大屏-初始化开始………"+url);
                HttpUtil.get(url);
            }
        });
    }
}
