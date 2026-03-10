package com.bdsoft.dataTransformation.punish.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoService;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoZdService;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoSfjService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 处罚案件信息表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-06
 */
@RestController
@RequestMapping("/punishCaseInfo")
public class PunishCaseInfoController {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IPunishCaseInfoService iPunishCaseInfoService;
    @Autowired
    private IPunishCaseInfoZdService iPunishCaseInfoZdService;
    @Resource
    private IPunishCaseInfoSfjService ipunishCaseInfoSfjService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……处罚案件立案信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getPunishCaseInfo");
        Console.log("处罚案件立案信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    /*
     * 定时任务1
     * */
    public void timedTask2() {
        Console.log("……处罚案件立案信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getPunishCaseInfoZd");
        Console.log("处罚案件立案信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /*
     * 定时任务1
     * */
    public void timedTask3() {
        Console.log("……处罚案件立案信息数据对比定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getContrastPunsihInfo");
        Console.log("处罚案件立案信息数据对比接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取老处罚案件信息
    @RequestMapping("getAjxx")
    public List<Map> getAjxx(){
        return oldPunishService.getAjxx();
    }
    //获取暂扣相关信息
    @RequestMapping("getZkxg")
    public List<Map> getZkxg(){
        return oldPunishService.getZkxg();
    }
    //获取前置机数据
    @RequestMapping("getQzjCfData")
    public List<Map> getQzjCfData(){
        return frontService.getQzjCfData();
    }
    //获取老处罚数据
    @RequestMapping("getLcfData")
    public List<Map> getLcfData(){
        return oldPunishService.getLcfCfData();
    }
    /*
         * @description:入库处罚案件立案信息到（AP_DEV_JTW_DATA_ANALYSIS）
     * @author: lyc
     * @date: 2022/12/29 15:24
     * @param:
     * @return:
     **/
    @RequestMapping("setPunishCaseInfoData")
    public void setPunishCaseInfoData(){
        iPunishCaseInfoService.setPunishCaseInfoData();
    }

    @RequestMapping("setPunishCaseInfoDataWithDate")
    public void setPunishCaseInfoDataWithDate(String startDate,String endDate){
        iPunishCaseInfoService.setPunishCaseInfoDataWithDate(startDate, endDate);
    }

    /*
     * @description:入库处罚案件立案信息到（GXZFZD）
     * @author: lyc
     * @date: 2022/12/29 15:24
     * @param:
     * @return:
     **/
    @RequestMapping("setPunishCaseInfoZdData")
    public void setPunishCaseInfoZdData(){
        iPunishCaseInfoZdService.setPunishCaseInfoZdData();
    }

    /**
     * 指定时间段手动入库处罚案件立案信息到（GXZFZD）
     * 关联接口: setPunishCaseInfoZdData
     */
    @RequestMapping("setPunishCaseInfoZdDataWithDate")
    public void setPunishCaseInfoZdDataWithDate(String startDate,String endDate){
        iPunishCaseInfoZdService.setPunishCaseInfoZdDataWithDate(startDate, endDate);
    }

    /*
     * @description:入库司法局处罚立案信息
     * @author: lyc
     * @date: 2023/4/10 15:53
     * @param:
     * @return:
     **/
    @RequestMapping("setSfjCfxx")
    public void setSfjCfxx(){
        ipunishCaseInfoSfjService.setSfjCfxx();
    }

    /*
     * @description:对比处罚前置机与分析研判库数据量，对不上跑下当天数据
     * @author: lyc
     * @date: 2024/1/15 10:39
     * @param:
     * @return:
     **/
    @RequestMapping("contrastPunsihInfo")
    public void contrastPunsihInfo(){
        iPunishCaseInfoService.contrastPunsihInfo();
    }
}
