package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsFssrjks;
import com.bdsoft.dataTransformation.document.service.IZfwsFssrjksService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 执法文书_非税收入缴款书 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
@RestController
@RequestMapping("/zfwsFssrjksC")
public class ZfwsFssrjksController {

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……前置机文书相关——行政处罚缴款书定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsFssrjks");
        Console.log("前置机文书相关——行政处罚缴款书获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsFssrjksService iZfwsFssrjksService;

    //获取前置机文书相关——行政处罚缴款书数据
    @RequestMapping("getQzjZfwsFssrjksCData")
    public List<ZfwsFssrjks> getQzjZfwsFssrjksCData(){
        return frontService.getQzjZfwsFssrjksCData();
    }

    //获取老处罚文书相关——行政处罚缴款书数据
    @RequestMapping("getLcfZfwsFssrjksCData")
    public List<ZfwsFssrjks> getLcfZfwsFssrjksCData(){
        return oldPunishService.getLcfZfwsFssrjksCData();
    }
    //入库文书相关——行政处罚缴款书数据
    @RequestMapping("setZfwsFssrjksCData")
    public void setZfwsFssrjksCData(){
        iZfwsFssrjksService.setZfwsFssrjksCData();
    }
    public void deleteZfwsFssrjksCData(){
        iZfwsFssrjksService.deleteZfwsFssrjksCData();
    }

}
