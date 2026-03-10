package com.bdsoft.dataTransformation.parkingLot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.service.ITccZkclzdtccdybService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 暂扣车辆支队停车场对应表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
@RestController
@RequestMapping("/tccZkclzdtccdyb")
public class TccZkclzdtccdybController {

    @Autowired
    private ITccZkclzdtccdybService iTccZkclzdtccdybService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……暂扣车辆支队停车场对应表定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTccZkclzdtccdyb");
        Console.log("暂扣车辆支队停车场对应表获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取暂扣车辆支队停车场对应表数据
    @RequestMapping("getTccZkclzdtccdybData")
    public List<Map> getTccZkclzdtccdybData(){
        return frontService.getTccZkclzdtccdybData();
    }
    //入库暂扣车辆支队停车场对应表数据
    @RequestMapping("setTccZkclzdtccdybData")
    public void setTccZkclzdtccdybData(){
        iTccZkclzdtccdybService.setTccZkclzdtccdybData();
    }
}
