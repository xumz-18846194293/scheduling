package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcFyjcCodeService;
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
 * @since 2022-11-29
 */
@RestController
@RequestMapping("/zfjcFyjcCode")
public class ZfjcFyjcCodeController {
    @Autowired
    private FrontService frontService;
    @Autowired
    private IZfjcFyjcCodeService iZfjcFyjcCodeService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查防疫检查代码定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcFyjcCode");
        Console.log("执法检查——检查防疫检查代码获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法检查——检查防疫检查代码数据
    @RequestMapping("getZfjcFyjcCodeData")
    public List<Map> getZfjcFyjcCodeData(){
        return frontService.getZfjcFyjcCodeData();
    }
    //入库执法检查——检查防疫检查代码数据
    @RequestMapping("setZfjcFyjcCodeData")
    public void setZfjcFyjcCodeData(){
        iZfjcFyjcCodeService.setZfjcFyjcCodeData();
    }
    @RequestMapping("deleteZfjcFyjcCodeData")
    public void deleteZfjcFyjcCodeData(){
        iZfjcFyjcCodeService.deleteZfjcFyjcCodeData();
    }
}
