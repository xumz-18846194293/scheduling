package com.bdsoft.dataTransformation.punish.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.service.DsrDataService;
import com.bdsoft.dataTransformation.punish.service.HjCfjczkspService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyZdService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-17
 */
@RestController
@RequestMapping("/punishCaseParty")
public class PunishCasePartyController {
    @Autowired
    private IPunishCasePartyService iPunishCasePartyService;

    @Autowired
    private DsrDataService dsrDataService;

    @Autowired
    private HjCfjczkspService hjCfjczkspService;

    @Autowired
    private IPunishCasePartyZdService iPunishCasePartyZdService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……处罚信息——当事人定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getPunishCaseParty");
        Console.log("处罚信息——当事人获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    /*
     * 定时任务1
     * */
    public void timedTask2() {
        Console.log("……处罚信息——当事人定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getPunishCasePartyZd");
        Console.log("处罚信息——当事人获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @RequestMapping("getTest")
    private List<Map> getTest(){
        return iPunishCasePartyZdService.getTest();
    }
    /**
     * 查询当事人信息 处罚
     * @return
     */
    @RequestMapping("/getDsr")
    public List<Map> getDsr(){
       List<Map> list= dsrDataService.getDsr();
       return list;
    }


    @RequestMapping("/getHjCfjczksp")
    public List<Map> getHjCfjczksp(String lastUpTime){
        return hjCfjczkspService.getHjCfjczksp( lastUpTime);
    }

    /*
     * @description:入库处罚信息——当事人信息到（AP_DEV_JTW_DATA_ANALYSIS）模式下
     * @author: lyc
     * @date: 2022/12/29 9:24
     * @param:
     * @return:
     **/
    @RequestMapping("/SetPunishCaseParty")
    public Map SetPunishCaseParty() {
        Map map = new HashMap();

        try {
           iPunishCasePartyService.SetPunishCaseParty();
            map.put("code",200);
            map.put("massage","当事人数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","当事人数据插入失败");
            return map;
        }
        return map;
    }

    @RequestMapping("/SetPunishCasePartyWithDate")
    public Map SetPunishCasePartyWithDate(String startDate, String endDate) {
        Map map = new HashMap();

        try {
            iPunishCasePartyService.SetPunishCasePartyWithDate(startDate, endDate);
            map.put("code",200);
            map.put("massage","当事人数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","当事人数据插入失败");
            return map;
        }
        return map;
    }
    /*
     * @description:入库处罚信息——当事人信息到（GXZFZD）模式下
     * @author: lyc
     * @date: 2022/12/29 9:24
     * @param:
     * @return:
     **/
    @RequestMapping("/SetPunishCasePartyZd")
    public Map SetPunishCasePartyZd() {
        Map map = new HashMap();

        try {
            iPunishCasePartyZdService.SetPunishCasePartyZd();
            map.put("code",200);
            map.put("massage","当事人数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","当事人数据插入失败");
            return map;
        }
        return map;
    }

    //入库司法局处罚当事人信息
    @RequestMapping("setSfjDsrxx")
    public void setSfjDsrxx(){
        iPunishCasePartyService.setSfjDsrxx();
    }
    public void deletePunishCaseParty(){
        iPunishCasePartyService.deletePunishCaseParty();
    }
}
