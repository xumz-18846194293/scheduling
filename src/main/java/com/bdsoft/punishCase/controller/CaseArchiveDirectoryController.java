package com.bdsoft.punishCase.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.punishCase.service.ICaseArchiveDirectoryService;
import com.bdsoft.punishCase.service.ICljzSercice;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 案件归档目录 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
@RestController
@RequestMapping("/caseArchiveDirectory")
public class CaseArchiveDirectoryController {

    private static final Logger log = LoggerFactory.getLogger(CaseArchiveDirectoryController.class);

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………案件归档目录定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getCaseArchiveDirectory");
        Console.log("案件归档目录获取接口链接==" + url);
        HttpUtil.get(url);
    }

    @Autowired
    private ICaseArchiveDirectoryService iCaseArchiveDirectoryService;



    @RequestMapping("/setCaseArchiveDirectory")
    public void setCaseArchiveDirectory(){
        try {
            iCaseArchiveDirectoryService.setCaseArchiveDirectory();
        }catch (Exception e){
            log.error("同步案件归档目录出错",e);
            e.printStackTrace();
        }
    }

    /**
     * 手动全量同步
     */
    @RequestMapping("/manualAllDataSyc")
    public void manualAllDataSyc(){
        try {
            iCaseArchiveDirectoryService.manualAllDataSyc();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
