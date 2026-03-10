package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcnrCodeService;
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
 *  执法检查_检查内容代码
 * @author 刘雨晨
 * @since 2022-11-28
 */
@RestController
@RequestMapping("/zfjcJcnrCode")
public class ZfjcJcnrCodeController {

    @Autowired
    private IZfjcJcnrCodeService iZfjcJcnrCodeService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查_检查内容代码定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcnr");
        Console.log("执法检查_检查内容代码获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法检查_检查内容代码数据
    @RequestMapping("getzfjcJcnrCodeData")
    public List<Map> getzfjcJcnrCodeData(){
       return  frontService.getzfjcJcnrCodeData();
    }
    //入库执法检查_检查内容代码数据
    @RequestMapping("setzfjcJcnrCodeData")
    public void setzfjcJcnrCodeData(){
        iZfjcJcnrCodeService.setzfjcJcnrCodeData();
    }
    public void deleteZfjcJcnrCode(){
        iZfjcJcnrCodeService.deleteZfjcJcnrCode();
    }
}
