package com.bdsoft.dataTransformation.parkingLot.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.parkingLot.service.ITccAjbService;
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
@RequestMapping("/tccAjb")
public class TccAjbController {

    @Autowired
    private ITccAjbService iTccAjbService;
    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……停车场案件定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTccAjb");
        Console.log("停车场案件获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取停车场案件表数据
    @RequestMapping("getTccAjb")
    public List<Map> getTccAjb(){
        return frontService.getTccAjb();
    }
    //入库停车场案件表数据
    @RequestMapping("setTccAjbDaTa")
    public void setTccAjbDaTa(){
        iTccAjbService.setTccAjbDaTa();
    }
}
