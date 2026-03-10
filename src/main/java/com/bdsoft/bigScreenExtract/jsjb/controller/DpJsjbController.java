package com.bdsoft.bigScreenExtract.jsjb.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdhyzbbService;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdptzbbService;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdzbbService;
import com.bdsoft.bigScreenExtract.sy.service.*;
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
 * @create 2022-06-06-9:17
 */
@RestController
@RequestMapping("/bigScreenExtract/DpJsjb")
@Slf4j
public class DpJsjbController {
    @Autowired
    private DpJsjbRzdzbbService dpJsjbRzdzbbService;

    @Autowired
    private DpJsjbRzdptzbbService dpJsjbRzdptzbbService;

    @Autowired
    private DpJsjbRzdhyzbbService dpJsjbRzdhyzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * 定时任务调用，其中再hutool的公用线程池中调用接口，抽取数据
     */
    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-接诉即办-日支队指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_JSJB_Rzdzbb");
                log.info("…………大屏-接诉即办-日支队指标表定时抽取开始………"+ url);
                HttpUtil.get(url);
            }
        });

        //        大屏-接诉即办-日支队平台指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_JSJB_Rzdptzbb");
                log.info("…………大屏-接诉即办-日支队平台指标表定时抽取开始………"+ url);
                HttpUtil.get(url);
            }
        });

//        大屏-接诉即办-日支队行业指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_JSJB_Rzdhyzbb");
                log.info("…………大屏-接诉即办-日支队行业指标表定时抽取开始………"+url);
                HttpUtil.get(url);
            }
        });
    }

    /**
     *日支队指标表
    **/
    @GetMapping("/extract_JSJB_Rzdzbb")
    public ResultData extractNzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-接诉即办-日支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpJsjb/extract_JSJB_Rzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-接诉即办-日支队指标表成功");
            dpJsjbRzdzbbService.getsetJsjbRzdzbb();
            Console.log("抽取大屏-接诉即办-日支队指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-接诉即办-日支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-接诉即办-日支队指标表失败:" + e.getMessage());
            Console.log("抽取大屏-接诉即办-日支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-接诉即办-日支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     *日支队平台指标表
     **/
    @GetMapping("/extract_JSJB_Rzdptzbb")
    public ResultData extractYzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-接诉即办-日支队平台指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpJsjb/extract_JSJB_Rzdptzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-接诉即办-日支队平台指标表成功");
            dpJsjbRzdptzbbService.getsetJsjbRzdptzbb();
            Console.log("抽取大屏-接诉即办-日支队平台指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-接诉即办-日支队平台指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-接诉即办-日支队平台指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-接诉即办-日支队平台指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-接诉即办-日支队平台指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     *日支队行业指标表
    **/
    @GetMapping("/extract_JSJB_Rzdhyzbb")
    public ResultData extractYhyzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-接诉即办-日支队行业指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpJsjb/extract_JSJB_Rzdhyzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-接诉即办-日支队行业指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            dpJsjbRzdhyzbbService.getsetJsjbRzdhyzbb();
            Console.log("抽取大屏-接诉即办-日支队行业指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-接诉即办-日支队行业指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-接诉即办-日支队行业指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-接诉即办-日支队行业指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-接诉即办-日支队行业指标表失败");
        } finally {
            log.setCreateTime(new Date());
            //保存日志
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 接诉即办全部
     **/
    @GetMapping("/extractAll")
    public ResultData extractAll() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-接诉即办-全部指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpJsjb/extractAll");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            //数据抽取
            dpJsjbRzdzbbService.getsetJsjbRzdzbb();
            dpJsjbRzdptzbbService.getsetJsjbRzdptzbb();
            dpJsjbRzdhyzbbService.getsetJsjbRzdhyzbb();
            Console.log("抽取大屏-接诉即办-全部指标表成功");
            log.setContent("抽取大屏-接诉即办-全部指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-接诉即办-全部指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-接诉即办-全部指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-接诉即办-全部指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-接诉即办-全部指标表失败");
        } finally {
            log.setCreateTime(new Date());
            //保存日志
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }
}
