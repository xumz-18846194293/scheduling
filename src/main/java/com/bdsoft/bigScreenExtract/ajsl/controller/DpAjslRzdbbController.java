package com.bdsoft.bigScreenExtract.ajsl.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.ajsl.service.DpAjslRzdhyzbbService;
import com.bdsoft.bigScreenExtract.ajsl.service.DpAjslRzdzbbService;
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

/**
 * @author Zhao
 * @create 2022-05-31-20:27
 */
@RestController
@RequestMapping("/bigScreenExtract/DpAjsl")
@Slf4j
public class DpAjslRzdbbController {

    @Autowired
    private DpAjslRzdzbbService dpAjslRzdzbbService;

    @Autowired
    private DpAjslRzdhyzbbService dpAjslRzdhyzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * 日支队指标表
     **/
    @GetMapping("/extract_AJSLRzdzbb")
    public ResultData extractRzdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-案件审理-日支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpAjsl/extract_AJSLRzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-案件审理-日支队指标表成功");
            dpAjslRzdzbbService.getsetRzdzbbData();
            Console.log("抽取大屏-案件审理-日支队指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-案件审理-日支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-案件审理-日支队指标表失败:" + e.getMessage());
            Console.log("抽取大屏-案件审理-日支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-案件审理-日支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 日支队行业指标表
     **/
    @GetMapping("/extract_AJSLRzdhyzbb")
    public ResultData extractRzdhyzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-案件审理-日支队行业指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpAjsl/extract_AJSLRzdhyzbb");
        log.setStartTime(new Date());
        log.setType("分析主题库数据抽取程序监测内容");
        try {
            log.setContent("抽取大屏-案件审理-日支队行业指标表成功");
            dpAjslRzdhyzbbService.getsetRzdhyzbbData();
            Console.log("抽取大屏-案件审理-日支队行业指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-案件审理-日支队行业指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-案件审理-日支队行业指标表失败:" + e.getMessage());
            Console.log("抽取大屏-案件审理-日支队行业指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-案件审理-日支队行业指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 案件审理全部
     **/
    @GetMapping("/extractAll")
    public ResultData extractAll() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-案件审理-全部指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpAjsl/extractAll");
        log.setStartTime(new Date());
        log.setType("分析主题库数据抽取程序监测内容");
        try {
            //数据抽取
            dpAjslRzdzbbService.getsetRzdzbbData();
            dpAjslRzdhyzbbService.getsetRzdhyzbbData();
            Console.log("抽取大屏-案件审理-全部指标表成功");
            log.setContent("抽取大屏-案件审理-全部指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-案件审理-全部指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-案件审理-全部指标表失败:" + e.getMessage());
            Console.log("抽取大屏-案件审理-全部指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-案件审理-全部指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-案件审理-日支队指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_AJSLRzdzbb");
                log.info("…………大屏-案件审理-日支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-案件审理-日支队行业指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_AJSLRzdhyzbb");
                log.info("…………大屏-案件审理-日支队行业指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });
    }
}
