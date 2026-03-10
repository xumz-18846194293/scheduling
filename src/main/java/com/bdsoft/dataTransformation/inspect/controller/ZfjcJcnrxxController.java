package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcnrxxService;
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
 * @since 2022-11-23
 */
@RestController
@RequestMapping("/zfjcJcnrxx")
public class ZfjcJcnrxxController {

    @Autowired
    private IZfjcJcnrxxService iZfjcJcnrxxService;

    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查_检查内容定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcnrxx");
        Console.log("执法检查_检查内容获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("getzfjcJcnrxxData")
    public List<Map> getzfjcJcnrxxData(){
        return frontService.getzfjcJcnrxxData();
    }

    @RequestMapping("/SetZfjcJcnrxxData")
    public void SetJcblryData(){
        iZfjcJcnrxxService.SetJcblryData();
    }

}
