package com.bdsoft.bigScreenExtract.sy.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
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
@RequestMapping("/bigScreenExtract/DpSy")
@Slf4j
public class DpSyNzbbController {
    @Autowired
    private DpSyNzbbService dpSyNzbbService;

    @Autowired
    private DpSyYzbbService dpSyYzbbService;

    @Autowired
    private DpSyYhyzbbService dpSyYhyzbbService;

    @Autowired
    private DpSyYzdzbbService dpSyYzdzbbService;

    @Autowired
    private DpSyZdzbbService dpSyZdzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    public DpSyNyzdzbbService dpSyNyzdzbbService;

    /**
     * 定时任务调用，其中再hutool的公用线程池中调用接口，抽取数据
     */
    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-首页-年指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Nzbb");
                log.info("…………大屏-首页-年指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-年指标表定时抽取开始………");
                HttpUtil.get(url);
            }
        });

        //        大屏-首页-月指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Yzbb");
                log.info("…………大屏-首页-月指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-月指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-首页-月行业指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Yhyzbb");
                log.info("…………大屏-首页-月行业指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-月行业指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-首页-月支队指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Yzdzbb");
                log.info("…………大屏-首页-月支队指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-月支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-首页-支队指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Zdzbb");
                log.info("…………大屏-首页-支队指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });

//        大屏-首页-年或月支队指标表定时抽取开始
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_SY_Nyzdzbb");
                log.info("…………大屏-首页-年或月支队指标表定时抽取开始………" + url);
                Console.log("…………大屏-首页-年或月支队指标表定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });
    }

    /**
     * 年指标表
     **/
    @GetMapping("/extract_SY_Nzbb")
    public ResultData extractNzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-年指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Nzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-年指标表成功");
            dpSyNzbbService.getSetSyNzd();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-首页-年指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-年指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-年指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-年指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-首页-年指标表失败");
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
    @GetMapping("/extract_SY_Yzbb")
    public ResultData extractYzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-月指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Yzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-月指标表成功");
            dpSyYzbbService.getSetSyYzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-首页-月指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-月指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-月指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-月指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-首页-月指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 月行业指标表
     **/
    @GetMapping("/extract_SY_Yhyzbb")
    public ResultData extractYhyzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-月行业指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Yhyzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-月行业指标表成功");
            dpSyYhyzbbService.getSetSyYhy();
            Console.log("抽取大屏-首页-月行业指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-月行业指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-月行业指标表失败:" + e.getMessage());
            Console.log("抽取大屏-首页-月行业指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-首页-月行业指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 月支队指标表
     **/
    @GetMapping("/extract_SY_Yzdzbb")
    public ResultData extractYzdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-月支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Yzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-月支队指标表成功");
            dpSyYzdzbbService.getSetSyYzd();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-首页-月支队指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-月支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-月支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-月支队指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取法大屏-首页-月支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 支队指标表
     **/
    @GetMapping("/extract_SY_Zdzbb")
    public ResultData extractZdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Zdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-支队指标表成功");
            dpSyZdzbbService.getSetSyZdZD();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-首页-支队指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-支队指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-首页-支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 年或月支队指标表
     **/
    @GetMapping("/extract_SY_Nyzdzbb")
    public ResultData extractNyzdzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-年或月支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extract_SY_Nyzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-首页-年或月支队指标表成功");
            dpSyNyzdzbbService.getSetSyNyzdzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-首页-年或月支队指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-年或月支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-年或月支队指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-年或月支队指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-首页-年或月支队指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 首页全部
     **/
    @GetMapping("/extractAll")
    public ResultData extractAll() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-首页-全部指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSy/extractAll");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            //数据抽取
            dpSyNzbbService.getSetSyNzd();
            dpSyYzbbService.getSetSyYzbb();
            dpSyYhyzbbService.getSetSyYhy();
            dpSyYzdzbbService.getSetSyYzd();
            dpSyZdzbbService.getSetSyZdZD();
            dpSyNyzdzbbService.getSetSyNyzdzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("抽取大屏-首页-全部指标表成功");
            Console.log("抽取大屏-首页-全部指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-全部指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-首页-全部指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-首页-全部指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-首页-全部指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }
}
