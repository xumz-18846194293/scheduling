package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcdxxxService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法检查_检查对象信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-24
 */
@RestController
@RequestMapping("/zfjcJcdxxx")
public class ZfjcJcdxxxController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查对象定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcdxxx");
        Console.log("执法检查——检查对象获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;

    @Autowired
    private IZfjcJcdxxxService iZfjcJcdxxxService;

    @RequestMapping("getZfjcJcdxxxData")
    public List<Map> getZfjcJcdxxxData(){
        return frontService.getZfjcJcdxxxData();
    }

    @RequestMapping("setZfjcJcdxxxData")
    public void setZfjcJcdxxxData(){
        iZfjcJcdxxxService.setZfjcJcdxxxData();
    }

}
