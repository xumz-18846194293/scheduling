package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsXzcfsdhz;
import com.bdsoft.dataTransformation.document.service.IZfwsXzcfsdhzService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
@RestController
@RequestMapping("/zfwsXzcfsdhz")
public class ZfwsXzcfsdhzController {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsXzcfsdhzService iZfwsXzcfsdhzService;

    public void timedTask() {
        Console.log("……执法文书——行政处罚送达回证定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsXzcfsdhz");
        Console.log("执法文书——行政处罚送达回证获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法文书——行政处罚送达回证
    @RequestMapping("getQzjZfwsXzcfsdhzDate")
    public List<ZfwsXzcfsdhz> getQzjZfwsXzcfsdhzDate(){
     return    frontService.getQzjZfwsXzcfsdhzDate();
    }
    //获取老处罚执法文书——行政处罚送达回证
    @RequestMapping("getLcfZfwsXzcfsdhzDate")
    public List<ZfwsXzcfsdhz> getLcfZfwsXzcfsdhzDate(){
        return    oldPunishService.getLcfZfwsXzcfsdhzDate();
    }
    //入库执法文书——行政处罚送达回证
    @RequestMapping("setZfwsXzcfsdhzData")
    public void  setZfwsXzcfsdhzData(){
        iZfwsXzcfsdhzService.setZfwsXzcfsdhzData();
    }
}
