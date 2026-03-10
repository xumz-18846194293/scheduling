package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcmkCodeService;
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
 * 执法检查_检查模块代码
 * @author 刘雨晨
 * @since 2022-11-28
 */
@RestController
@RequestMapping("/zfjcJcmkCode")
public class ZfjcJcmkCodeController {

    @Autowired
    private IZfjcJcmkCodeService iZfjcJcmkCodeService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查_检查模块定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
            String url =  myiSysConfigService.getValueforName("getZfjcJcmk");
        Console.log("执法检查_检查模块获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法检查_检查模块代码
    @RequestMapping("getZfjcJcmkCode")
    public List<Map> getZfjcJcmkCode(){
        return frontService.getZfjcJcmkCode();
    }

    //入库获取执法检查_检查模块代码数据
    @RequestMapping("setZfjcJcmkCod")
    public void setZfjcJcmkCod(){
        iZfjcJcmkCodeService.setZfjcJcmkCod();
    }
    @RequestMapping("deleteZfjcJcmkCodeData")
    public void deleteZfjcJcmkCodeData(){
        iZfjcJcmkCodeService.deleteZfjcJcmkCodeData();
    }
}
