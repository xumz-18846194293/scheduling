package com.bdsoft.bigScreenExtract.zfxn.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.zfxn.service.*;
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
 * @create 2022-06-07-19:33
 */
@RestController
@RequestMapping("/bigScreenExtract/DpZfxn")
@Slf4j
public class DpZfxnNzbbController {
    @Autowired
    private DpZfxnNzbbService dpZfxnNzbbService;

    @Autowired
    private DpZfxnNhyzbbService dpZfxnNhyzbbService;

    @Autowired
    private DpZfxnNzdzbbService dpZfxnNzdzbbService;

    @Autowired
    private DpZfxnRhyzbbService dpZfxnRhyzbbService;

    @Autowired
    private DpZfxnRzdzbbService dpZfxnRzdzbbService;

    @Autowired
    private DpZfxnYzbbService dpZfxnYzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * 年指标表
     **/
    @GetMapping("/extract_ZFXN_Nzbb")
    public ResultData extractNzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-年指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Nzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-年指标表成功");
            dpZfxnNzbbService.getSetZfxnNzb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-年指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-年指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-年指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-年指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-年指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 年行业指标表
     **/
    @GetMapping("/extract_ZFXN_Nhyzbb")
    public ResultData extractNhyzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-年行业指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Nhyzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-年行业指标表成功");
            dpZfxnNhyzbbService.getSetZfxnNhy();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-年行业指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-年行业指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-年行业指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-年行业指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-年行业指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 年支队指标表
     **/
    @GetMapping("/extract_ZFXN_Nzdzbb")
    public ResultData extractNzdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-年支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Nzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-年支队指标表成功");
            dpZfxnNzdzbbService.getSetZfxnNzd();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-年支队指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-年支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-年支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-年支队指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-年支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 日行业指标表
     **/
    @GetMapping("/extract_ZFXN_Rhyzbb")
    public ResultData extractRhyzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-日行业指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Rhyzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-日行业指标表成功");
            dpZfxnRhyzbbService.getsetZfxnRhy();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-日行业指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-日行业指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-日行业指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-日行业指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-日行业指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 日支队指标表
     **/
    @GetMapping("/extract_ZFXN_Rzdzbb")
    public ResultData extractRzdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-日支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Rzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-日支队指标表成功");
            dpZfxnRzdzbbService.getsetZfxnRzd();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-日支队指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-日支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-日支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-日支队指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-日支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 月指标表
     **/
    @GetMapping("/extract_ZFXN_Yzbb")
    public ResultData extractYzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-月指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extract_ZFXN_Yzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-执法效能-月指标表成功");
            dpZfxnYzbbService.getSetZfxnYzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-执法效能-月指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-月指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-月指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-月指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-月指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 执法效能全部
     **/
    @GetMapping("/extractAll")
    public ResultData extractAll() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-执法效能-全部指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpZfxn/extractAll");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            //数据抽取
            dpZfxnNzbbService.getSetZfxnNzb();
            dpZfxnNhyzbbService.getSetZfxnNhy();
            dpZfxnNzdzbbService.getSetZfxnNzd();
            dpZfxnRhyzbbService.getsetZfxnRhy();
            dpZfxnRzdzbbService.getsetZfxnRzd();
            dpZfxnYzbbService.getSetZfxnYzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("手动抽取大屏-执法效能-全部指标表成功");
            Console.log("手动抽取大屏-执法效能-全部指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-执法效能-全部指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-执法效能-全部指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-执法效能-全部指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-执法效能-全部指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-执法效能-年指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Nzbb");
                log.info("…………大屏-执法效能-年指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-执法效能-年行业指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Nhyzbb");
                log.info("…………大屏-执法效能-年行业指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-执法效能-年支队指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Nzdzbb");
                log.info("…………大屏-执法效能-年支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-执法效能-日行业指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Rhyzbb");
                log.info("…………大屏-执法效能-日行业指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-执法效能-日支队指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Rzdzbb");
                log.info("…………大屏-执法效能-日支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-执法效能-月指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFXN_Yzbb");
                log.info("…………大屏-执法效能-月指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

    }
}
