package com.bdsoft.hbTicketingData.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.hbTicketingData.service.PwzhifaService;
import com.bdsoft.system.entity.SysConfig;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 海博票务数据
 * @date 2024/4/8 18:16
 */
@RestController
@RequestMapping("/hbTicketingData")
public class PwzhifaController {

    @Autowired
    PwzhifaService pwzhifaService;

    @Autowired
    ISysConfigService iSysConfigService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………海博票务数据定时任务调用…………" + DateUtil.now());
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getpwzhifa");
        Console.log("海博票务数据获取接口链接==" + url);
        HttpUtil.get(url);
    }

    /**
     * @description: 保存海博数据
     * @author 徐明志
     * @date 2024/4/8 19:47
     * @version 1.0
     */
    @RequestMapping("/savehbTicketingData")
    public void savePwzhifa(){
        //查询各个表要更新的数据
        pwzhifaService.getPwzhifaData();

    }
}