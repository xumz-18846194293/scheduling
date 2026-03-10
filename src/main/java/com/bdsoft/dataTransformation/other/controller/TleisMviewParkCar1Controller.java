package com.bdsoft.dataTransformation.other.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.bdsoft.dataTransformation.other.service.ITleisMviewParkCar1Service;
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
 * @since 2022-12-01
 */
@RestController
@RequestMapping("/tleisMviewParkCar1")
public class TleisMviewParkCar1Controller {
    @Autowired
    private ITleisMviewParkCar1Service iTleisMviewParkCar1Service;
    @Autowired
    private OldPunishService oldPunishService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……处罚信息暂扣车辆定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTleisMviewParkCar1");
        Console.log("处罚信息暂扣车辆获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取处罚信息暂扣车辆数据
    @RequestMapping("getTleisMviewParkCar1Data")
    public List<TleisMviewParkCar1> getTleisMviewParkCar1Data(){
        return oldPunishService.getTleisMviewParkCar1Data();
    }
    //入库处罚信息暂扣车辆数据
    @RequestMapping("setTleisMviewParkCar1Data")
    public void setTleisMviewParkCar1Data(){
        iTleisMviewParkCar1Service.setTleisMviewParkCar1Data();
    }
    @RequestMapping("deleteTleisMviewParkCar1Data")
    public void deleteTleisMviewParkCar1Data(){
        iTleisMviewParkCar1Service.deleteTleisMviewParkCar1Data();
    }
}
