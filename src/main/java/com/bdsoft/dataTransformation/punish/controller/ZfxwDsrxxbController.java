package com.bdsoft.dataTransformation.punish.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.punish.service.IZfxwDsrxxbService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-24
 */
@RestController
@RequestMapping("/zfxwDsrxxb")
public class ZfxwDsrxxbController {
    @Autowired
    private IZfxwDsrxxbService iZfxwDsrxxbService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……zfxwDsrxxb定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfxwDsrxxb");
        Console.log("zfxwDsrxxb信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("setZfxwDsrxxbData")
    public void setZfxwDsrxxbData(){
        iZfxwDsrxxbService.setZfxwDsrxxbData();
    }

    @RequestMapping("setZfxwDsrxxbDataWithDate")
    public void setZfxwDsrxxbDataWithDate(String startDate, String endDate){
        iZfxwDsrxxbService.setZfxwDsrxxbDataWithDate(startDate,endDate);
    }

    public void delZfxwDsrxxbData(){
        iZfxwDsrxxbService.delZfxwDsrxxbData();
    }
}
