package com.bdsoft.punishCase.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.punishCase.service.ICaseExtractService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
@RestController
@RequestMapping("/caseExtract")
public class CaseExtractController {

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………案件扩展信息目录定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getCaseExtract");
        Console.log("案件扩展信息获取接口链接==" + url);
        HttpUtil.get(url);
    }

    @Autowired
    private ICaseExtractService iCaseExtractService;

    @RequestMapping("/setCaseExtract")
    public void setCaseExtract(){
        try {
            iCaseExtractService.setCaseExtract();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
