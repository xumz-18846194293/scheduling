package com.bdsoft.dataTransformation.punish.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.entity.ZfxwCfjdxx;
import com.bdsoft.dataTransformation.punish.service.IZfxwCfjdxxService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 执法行为_处罚决定信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
@RestController
@RequestMapping("/zfxwCfjdxx")
public class ZfxwCfjdxxController {
    @Autowired
    private IZfxwCfjdxxService iZfxwCfjdxxService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……处罚信息——处罚决定信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfxwCfjdxx");
        Console.log("处罚信息——处罚决定信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取立案信息表数据
    @RequestMapping("getZfxwCfjdxxData")
    public List<ZfxwCfjdxx> getZfxwCfjdxxData(){
        return frontService.getZfxwCfjdxxData();
    }
    //入库立案信息表数据
    @RequestMapping("setZfxwCfjdxxData")
    public void setZfxwCfjdxxData(){
        iZfxwCfjdxxService.setZfxwCfjdxxData();
    }
}
