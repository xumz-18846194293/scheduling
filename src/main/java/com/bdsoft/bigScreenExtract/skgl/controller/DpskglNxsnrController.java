package com.bdsoft.bigScreenExtract.skgl.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bigScreenExtract.skgl.service.*;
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
 * @create 2022-06-02-11:20
 */
@RestController
@RequestMapping("/bigScreenExtract/DpSkgl")
@Slf4j
public class DpskglNxsnrController {
    @Autowired
    private DpSkglNxsnrzbbService dpSkglNxsnrzbbService;

    @Autowired
    private DpSkglNhfyzzbbService dpSkglNhfyzzbbService;

    @Autowired
    private DpSkglNzdqyxsnrzbbService dpSkglNzdqyxsnrzbbService;

    @Autowired
    private DpSkglRxsnrzbbService dpSkglRxsnrzbbService;

    @Autowired
    private DpSkglRzdqyxsnrzbbService dpSkglRzdqyxsnrzbbService;

    @Autowired
    private DpSkglYzdqyxsnrzbbService dpSkglYzdqyxsnrzbbService;

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * 年显示内容指标表
     **/
    @GetMapping("/extract_SKGL_Nxsnrzbb")
    public ResultData extractNxsnrzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-年显示内容指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Nxsnrzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-年显示内容指标表成功");
            dpSkglNxsnrzbbService.getsetNxsnrzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-年显示内容指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-年显示内容指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-年显示内容指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-时空规律-年显示内容指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-年显示内容指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 年合法运政指标表
     **/
    @GetMapping("/extract_SKGL_Nhfyzzbb")
    public ResultData extractNhfyzzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-年合法运政指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Nhfyzzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-年合法运政指标表成功");
            dpSkglNhfyzzbbService.getsetNhfyzzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-年合法运政指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-年合法运政指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-年合法运政指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-时空规律-年合法运政指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-年合法运政指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 年重点区域显示内容指标表
     **/
    @GetMapping("/extract_SKGL_Nzdqyxsnrzbb")
    public ResultData extractNzdqyxsnrzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-年重点区域显示内容指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Nzdqyxsnrzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-年重点区域显示内容指标表成功");
            dpSkglNzdqyxsnrzbbService.getsetNzdqyxsnrzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-年重点区域显示内容指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-年重点区域显示内容指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-年重点区域显示内容指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-时空规律-年重点区域显示内容指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-年重点区域显示内容指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 日显示内容指标表
     **/
    @GetMapping("/extract_SKGL_Rxsnrzbb")
    public ResultData extractRxsnrzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-日显示内容指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Rxsnrzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-日显示内容指标表成功");
            dpSkglRxsnrzbbService.getsetRxsnrzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-日显示内容指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-日显示内容指标表成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("抽取大屏-时空规律-日显示内容指标表失败:" + e.getMessage());
            Console.log("抽取大屏-时空规律-日显示内容指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-日显示内容指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 日重点区域显示内容指标表
     **/
    @GetMapping("/extract_SKGL_Rzdqyxsnrzbb")
    public ResultData extractRzdqyxsnrzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-日重点区域显示内容指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Rzdqyxsnrzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-日重点区域显示内容指标表成功");
            dpSkglRzdqyxsnrzbbService.getsetRzdqyxsnrzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-日重点区域显示内容指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-日重点区域显示内容指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-日重点区域显示内容指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-时空规律-日重点区域显示内容指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-日重点区域显示内容指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 月重点区域显示内容指标表
     **/
    @GetMapping("/extract_SKGL_Yzdqyxsnrzbb")
    public ResultData extractYzdqyxsnrzbb() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-月重点区域显示内容指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extract_SKGL_Yzdqyxsnrzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-时空规律-月重点区域显示内容指标表成功");
            dpSkglYzdqyxsnrzbbService.getsetYzdqyxsnrzbb();
            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("抽取大屏-时空规律-月重点区域显示内容指标表成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-月重点区域显示内容指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-月重点区域显示内容指标表失败:" + e.getMessage());
            Console.log("抽取大屏-时空规律-月重点区域显示内容指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-月重点区域显示内容指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 时空规律全部
     **/
    @GetMapping("/extractAll")
    public ResultData extractAll() {
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-时空规律-全部指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/DpSkgl/extractAll");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            //数据抽取
            dpSkglNxsnrzbbService.getsetNxsnrzbb();
            dpSkglNhfyzzbbService.getsetNhfyzzbb();
            dpSkglNzdqyxsnrzbbService.getsetNzdqyxsnrzbb();
            dpSkglRxsnrzbbService.getsetRxsnrzbb();
            dpSkglRzdqyxsnrzbbService.getsetRzdqyxsnrzbb();
            dpSkglYzdqyxsnrzbbService.getsetYzdqyxsnrzbb();
            Console.log("抽取大屏-时空规律-全部指标表成功");
            log.setContent("抽取大屏-时空规律-全部指标表成功");
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-时空规律-全部指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-时空规律-全部指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            Console.log("抽取大屏-时空规律-全部指标表失败:" + e.getMessage());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-时空规律-全部指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        String url = myiSysConfigService.getValueforName("extract_SKGL_Nxsnrzbb");
        log.info("…………大屏-时空规律-年显示内容指标表定时抽取开始………" + url);
        HttpUtil.get(url);

        url = myiSysConfigService.getValueforName("extract_SKGL_Nhfyzzbb");
        log.info("…………大屏-时空规律-年合法运政指标表定时抽取开始………" + url);
        HttpUtil.get(url);

        url = myiSysConfigService.getValueforName("extract_SKGL_Nzdqyxsnrzbb");
        log.info("…………大屏-时空规律-年重点区域显示内容指标表定时抽取开始………" + url);
        HttpUtil.get(url);

        url = myiSysConfigService.getValueforName("extract_SKGL_Rxsnrzbb");
        log.info("…………大屏-时空规律-日显示内容指标表定时抽取开始………" + url);
        HttpUtil.get(url);

        url = myiSysConfigService.getValueforName("extract_SKGL_Rzdqyxsnrzbb");
        log.info("…………大屏-时空规律-日重点区域显示内容指标表定时抽取开始………" + url);
        HttpUtil.get(url);

        url = myiSysConfigService.getValueforName("extract_SKGL_Yzdqyxsnrzbb");
        log.info("…………大屏-时空规律-月重点区域显示内容指标表定时抽取开始………" + url);
        HttpUtil.get(url);
    }
}
