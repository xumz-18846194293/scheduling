package com.bdsoft.bigScreenExtract.sjzy.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb;
import com.bdsoft.bigScreenExtract.sjzy.service.DpSjzyNzbbService;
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
 * 大屏数据资源抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName DpSjzyNzbbController.java
 * @createTime 2022年06月02日 08:52:00
 */
@RestController
@RequestMapping("/bigScreenExtract/dpSjzy")
@Slf4j
public class DpSjzyNzbbController {

    @Autowired
    DpSjzyNzbbService dpSjzyNzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * 查询抽取大屏数据资源年指标表手动操作
     * @Author: wzk
     * @Date: 2022-5-31 9:35
     * @return: List<DpFzjdNzbb>
     **/
    @GetMapping("/extract_SJZY_NzbbData")
    public ResultData extractDpSjzyNzbbData(){
        SysLog log = new SysLog();
        log.setInterfaceName("数据资源年指标表定时抽取");
        log.setInterfaceNameUrl("/bigScreenExtract/dpSjzy/extract_SJZY_NzbbData");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("数据资源年指标表定时抽取成功");
            dpSjzyNzbbService.extractDpSjzyNzbbData();
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("数据资源年指标表定时抽取成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("数据资源年指标表定时抽取失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("数据资源年指标表定时抽取失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("extract_SJZY_NzbbData");
        Console.log("…………大屏数据资源年指标表定时抽取开始………"+url);
        HttpUtil.get(url);
    }
}
