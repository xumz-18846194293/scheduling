package com.bdsoft.dataTransformation.parkingLot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.entity.TccClrcb;
import com.bdsoft.dataTransformation.parkingLot.service.ITccClrcbService;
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
 * @since 2022-11-30
 */
@RestController
@RequestMapping("/tccClrcb")
public class TccClrcbController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……停车场相关——车辆入场定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTccClrcb");
        Console.log("停车场相关——车辆入场获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;
    @Autowired
    private ITccClrcbService iTccClrcbService;
    //获取停车场相关——车辆入场表数据
    @RequestMapping("getTccClrcbData")
    public List<Map> getTccClrcbData(){
        return frontService.getTccClrcbData();
    }
    //入库停车场相关——车辆入场表数据
    @RequestMapping("setTccClrcbData")
    public void setTccClrcbData(){
        iTccClrcbService.setTccClrcbData();
    }
}
