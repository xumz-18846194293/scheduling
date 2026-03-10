package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcFyjcjgService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@RestController
@RequestMapping("/zfjcFyjcjg")
public class ZfjcFyjcjgController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查防疫结果定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcFyjcjg");
        Console.log("执法检查——检查防疫结果获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;
    @Autowired
    private IZfjcFyjcjgService iZfjcFyjcjgService;
    //获取执法检查——检查防疫结果数据
    @RequestMapping("getZfjcFyjcjgData")
    public List<Map> getZfjcFyjcjgData(){
        return frontService.getZfjcFyjcjgData();
    }
    //入库执法检查——检查防疫结果数据
    @RequestMapping("setZfjcFyjcjgData")
    public void  setZfjcFyjcjgData(){
        iZfjcFyjcjgService.setZfjcFyjcjgData();
    }
}
