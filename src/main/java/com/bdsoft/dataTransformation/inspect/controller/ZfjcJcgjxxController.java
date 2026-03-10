package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcgjxxService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法检查_检查轨迹信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@RestController
@RequestMapping("/zfjcJcgjxx")
public class ZfjcJcgjxxController {

    @Autowired
    private IZfjcJcgjxxService iZfjcJcgjxxService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查轨迹定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcgjxx");
        Console.log("执法检查——检查轨迹获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法检查——检查轨迹信息数据
    @RequestMapping("getZfjcJcgjxxData")
    public List<Map> getZfjcJcgjxxData(){
        return frontService.getZfjcJcgjxxData();
    }
    //入库执法检查——检查轨迹信息数据
    @RequestMapping("setZfjcJcgjxxData")
    public void setZfjcJcgjxxData(){
        iZfjcJcgjxxService.setZfjcJcgjxxData();
    }
}
