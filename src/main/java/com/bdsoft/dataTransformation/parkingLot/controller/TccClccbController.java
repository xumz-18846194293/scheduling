package com.bdsoft.dataTransformation.parkingLot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.service.ITccClccbService;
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
@RequestMapping("/tccClccb")
public class TccClccbController {
    @Autowired
    private ITccClccbService iTccClccbService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……停车场相关——车辆出场定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTccClccb");
        Console.log("停车场相关——车辆出场获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取停车场相关——车辆出场表数据
    @RequestMapping("getccClccbData")
    public List<Map> getccClccbData(){
        return frontService.getccClccbData();
    }
    //入库停车场相关——车辆出场表数据
    @RequestMapping("setccClccbData")
    public void setccClccbData(){
        iTccClccbService.setccClccbData();
    }
}
