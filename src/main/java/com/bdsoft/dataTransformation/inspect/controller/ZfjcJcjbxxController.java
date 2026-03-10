package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxZdService;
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
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@RestController
@RequestMapping("/zfjcJcjbxx")
public class ZfjcJcjbxxController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查基本信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcjbxx");
        Console.log("执法检查——检查基本信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    /*
     * 定时任务1
     * */
    public void timedTask2() {
        Console.log("……执法检查——检查基本信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZdZfjcJcjbxx");
        Console.log("执法检查——检查基本信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /*
     * 定时任务1
     * */
    public void timedTask3() {
        Console.log("……执法检查——检查基本信息数据对比定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getContrastJcjbxx");
        Console.log("执法检查——检查基本信息数据对比获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private IZfjcJcjbxxService iZfjcJcjbxxService;
    @Autowired
    private IZfjcJcjbxxZdService iZfjcJcjbxxZdService;
    @Autowired
    private FrontService frontService;
    //检查单数据LeftJoin执法人员数据
    @RequestMapping("getJcdData")
    public List<Map> getJcdData(String lastUpdateTime){
        return frontService.getJcdData(lastUpdateTime);
    }
    //检查处罚案件信息
    @RequestMapping("getJccfajData")
    public List<Map> getJccfajData(){
        return iZfjcJcjbxxService.getJccfajData();
    }
    //入库检查基本信息到分析研判模式数据库下
    @RequestMapping("setZfjcJcjbxxData")
    public void setZfjcJcjbxxData(){
        iZfjcJcjbxxService.setZfjcJcjbxxData();
    }
    //入库检查基本信息到共享交通委模式下
    @RequestMapping("setZfjcJcjbxxZdData")
    public void setZfjcJcjbxxZdData(){
        iZfjcJcjbxxZdService.setZfjcJcjbxxZdData();
    }
    //入库司法局检查信息数据
    @RequestMapping("setSfjJcxx")
    public void setSfjJcxx(){
        iZfjcJcjbxxService.setSfjJcxx();
    }

    //手动更新检查基本信息区间数据
    @RequestMapping("manualMaintenanceZfjcJcjbxxData")
    public void manualMaintenanceZfjcJcjbxxData(String staDate,String endDate){
        iZfjcJcjbxxService.manualMaintenanceZfjcJcjbxxData(staDate,endDate);
    }

    //对比前置机与分析研判库数据量，对不上则跑下当天全量数据
    @RequestMapping("contrastJcjbxx")
    public void contrastJcjbxx(){
        iZfjcJcjbxxService.contrastJcjbxx();
    }
}
