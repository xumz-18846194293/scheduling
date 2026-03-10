package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.service.IZFwsXzcfjdsZdService;
import com.bdsoft.dataTransformation.document.service.IZfwsXzcfjdsService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *  行政处罚决定书（前置机数据与老处罚数据融合输出）
 * @author 刘雨晨
 * @since 2022-12-02
 */
@RestController
@RequestMapping("/zfwsXzcfjds")
public class ZfwsXzcfjdsController {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsXzcfjdsService iZfwsXzcfjdsService;
    @Autowired
    private IZFwsXzcfjdsZdService iZfwsXzcfjdsZdService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……行政处罚决定书定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsXzcfjdsData");
        Console.log("行政处罚决定书获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    /*
     * 定时任务1
     * */
    public void timedTask2() {
        Console.log("……行政处罚决定书定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsXzcfjdsZdData");
        Console.log("行政处罚决定书获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取前置机行政处罚决定书相关数据
    @RequestMapping("getQzjData")
    public List<Map> getQzjData(){
        return frontService.getQzjData();
    }
    //获取老处罚行政处罚决定书相关数据
    @RequestMapping("getLcfData")
    public List<Map> getLcfData(){
        return oldPunishService.getLcfData();
    }
    //融合老处罚+前置机数据入达梦库(AP_DEV_JTW_DATA_ANALYSIS)
    @RequestMapping("setZfwsXzcfjdsData")
    public void setZfwsXzcfjdsData(){
        iZfwsXzcfjdsService.setZfwsXzcfjdsData();
    }
    //融合老处罚+前置机数据入达梦库(GXZFZD)
    @RequestMapping("setZfwsXzcfjdsZdData")
    public void setZfwsXzcfjdsZdData(){
        iZfwsXzcfjdsZdService.setZfwsXzcfjdsZdData();
    }
}
