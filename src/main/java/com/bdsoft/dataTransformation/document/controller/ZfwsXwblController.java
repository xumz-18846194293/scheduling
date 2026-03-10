package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.document.service.IZfwsXwblService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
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
 * @since 2022-12-02
 */
@RestController
@RequestMapping("/zfwsXwbl")
public class ZfwsXwblController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法文书——询问笔录数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsXwbl");
        Console.log("执法文书——询问笔录获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;
    @Autowired
    private IZfwsXwblService iZfwsXwblService;
    //获取执法文书——询问笔录数据
    @RequestMapping("getzfwsXwblData")
    public List<Map> getzfwsXwblData(){
        return frontService.getzfwsXwblData();
    }
    //入库执法文书——询问笔录数据
    @RequestMapping("setzfwsXwblData")
    public void setzfwsXwblData(){
        iZfwsXwblService.setzfwsXwblData();
    }
    public void delZfwsXwblData(){
        iZfwsXwblService.delZfwsXwblData();
    }
}
