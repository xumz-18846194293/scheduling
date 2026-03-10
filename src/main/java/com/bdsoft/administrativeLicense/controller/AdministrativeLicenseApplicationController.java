package com.bdsoft.administrativeLicense.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.administrativeLicense.service.IAdministrativeLicenseApplicationService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 路政行政许可申请书 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
@RestController
@RequestMapping("/administrativeLicenseApplication")
public class AdministrativeLicenseApplicationController {

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………路政行政许可申请书定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getAdministrativeLicense");
        Console.log("路政行政许可申请书信息获取接口链接==" + url);
        HttpUtil.get(url);
    }


    @Autowired
    private IAdministrativeLicenseApplicationService iAdministrativeLicenseApplicationService;

    @RequestMapping("/setAdministrativeLicenseApplication")
    public String setAdministrativeLicenseApplication(@RequestBody String json){
        try {
            iAdministrativeLicenseApplicationService.setAdministrativeLicenseApplication(json);
            return " 路政行政许可数据保存成功";
        }catch (Exception e){
            e.printStackTrace();
            return " 路政行政许可数据保存失败";
        }
    }

    @RequestMapping("/updateAdministrativeLicenseApplication")
    public String updateAdministrativeLicenseApplication(){
        try {
            iAdministrativeLicenseApplicationService.updateAdministrativeLicenseApplication();
            return " 路政行政许可数据保存成功";
        }catch (Exception e){
            e.printStackTrace();
            return " 路政行政许可数据保存失败";
        }
    }

    @RequestMapping("/setJson")
    public String setJson(@RequestBody String json){
        try {
            iAdministrativeLicenseApplicationService.setJson(json);
            return " 路政行政许可数据Json保存成功";
        }catch (Exception e){
            e.printStackTrace();
            return " 路政行政许可数据Json保存失败";
        }
    }

    @RequestMapping("/getJson")
    public String getJson(){
        try {
            iAdministrativeLicenseApplicationService.getJson();
            return " 路政行政许可数据Json保存成功";
        }catch (Exception e){
            e.printStackTrace();
            return " 路政行政许可数据Json保存失败";
        }
    }
}
