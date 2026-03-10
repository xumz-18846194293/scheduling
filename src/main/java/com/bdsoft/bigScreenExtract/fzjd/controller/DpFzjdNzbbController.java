package com.bdsoft.bigScreenExtract.fzjd.controller;

import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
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
@RequestMapping("/bigScreenExtract/dpFzjd")
@Slf4j
public class DpFzjdNzbbController {

    @Autowired
    private DpFzjdNzbbService dpFzjdNzbbService;

    @Autowired
    private DpFzjdNzdzbbService dpFzjdNzdzbbService;

    @Autowired
    public ISysLogService iSysLogService;
    /**
     * 查询抽取大屏年指标表
     * @Author: wzk
     * @Date: 2022-5-31 9:35
     * @return: List<DpFzjdNzbb>
     **/
    @GetMapping("/getDpFzjdNzbbData")
    public List<DpFzjdNzbb> getDpFzjdNzbbData(){
        List<DpFzjdNzbb> dpFzjdNzbbList = dpFzjdNzbbService.getDpFzjdNzbbData();
        return dpFzjdNzbbList;
    }

    /**
     * 手动抽取法治监督年指标表
     * @Author: wzk
     * @Date: 2022-5-31 9:35
     * @return: List<DpFzjdNzbb>
     **/
    @GetMapping("/extract_ZFJD_Nzbb")
    public ResultData extractNzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-法治监督-年指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/dpFzjd/extract_ZFJD_Nzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-法治监督-年指标表成功");
            dpFzjdNzbbService.extractDpNzbbData();
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("手动抽取大屏-法治监督-年指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-法治监督-年指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("手动抽取大屏-法治监督-年指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 手动抽取法治监督年支队指标表
     * @Author: wzk
     * @Date: 2022-5-31 9:35
     * @return: List<DpFzjdNzbb>
     **/
    @GetMapping("/extract_ZFJD_Nzdzbb")
    public ResultData extractNzdzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("抽取大屏-法治监督-年支队指标表");
        log.setInterfaceNameUrl("/bigScreenExtract/dpFzjd/extract_ZFJD_Nzdzbb");
        log.setType("分析主题库数据抽取程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("抽取大屏-法治监督-年支队指标表成功");
            dpFzjdNzdzbbService.extractDpNzdzbbData();
            log.setCode(ResultEnum.SUCCESS.getCode());
            return new ResultData(ResultEnum.SUCCESS).setMessage("抽取大屏-法治监督-年支队指标表成功");
        } catch (Exception e) {
            log.setContent("抽取大屏-法治监督-年指标表失败:" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            return new ResultData(ResultEnum.FAIL).setMessage("抽取大屏-法治监督-年指标表失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 查询抽取大屏年支队指标表
     * @Author: wzk
     * @Date: 2022-5-31 9:35
     * @return: List<DpFzjdNzdzbb>
     **/
    @GetMapping("/getDpFzjdNzdzbbData")
    public List<DpFzjdNzdzbb> getDpFzjdNzdzbbData(){
        List<DpFzjdNzdzbb> dpFzjdNzdzbbList = dpFzjdNzdzbbService.getDpFzjdNzdzbbData();
        return dpFzjdNzdzbbList;
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

//        大屏-法治监督-年指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFJD_Nzbb");
                log.info("…………大屏-法治监督-年指标表定时抽取开始………"+url);
                HttpUtil.get(url);
            }
        });

//        大屏-法治监督-年支队指标表定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("extract_ZFJD_Nzdzbb");
                log.info("…………大屏-法治监督-年支队指标表定时抽取开始………"+url);
                HttpUtil.get(url);
            }
        });
    }
}
