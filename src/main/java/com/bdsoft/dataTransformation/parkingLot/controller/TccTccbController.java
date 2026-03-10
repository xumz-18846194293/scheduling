package com.bdsoft.dataTransformation.parkingLot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.service.ITccTccbService;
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
 *  停车场表
 * @author 刘雨晨
 * @since 2022-11-30
 */
@RestController
@RequestMapping("/tccTccb")
public class TccTccbController {

    @Autowired
    private FrontService frontService;
    @Autowired
    private ITccTccbService iTccTccbService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……停车场表定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTccTccb");
        Console.log("停车场表获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取停车场表信息数据
    @RequestMapping("getTccTccbData")
    public List<Map> getTccTccbData(){
        return frontService.getTccTccbData();
    }
    //入库停车场表信息数据
    @RequestMapping("setTccTccbData")
    public void setTccTccbData(){
        iTccTccbService.setTccTccbData();
    }
    public void delTccTccbData(){
        iTccTccbService.delTccTccbData();
    }
}

