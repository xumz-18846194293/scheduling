package com.bdsoft.foreignPortPassengerCar.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.bdsoft.foreignPortPassengerCar.entity.ForeignPortPassengerCar;
import com.bdsoft.foreignPortPassengerCar.service.IForeignPortPassengerCarService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.DecodeClient;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 * 外埠进京客车基础信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-27
 */
@RestController
@RequestMapping("/foreignPortPassengerCar")
public class ForeignPortPassengerCarController {
    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IForeignPortPassengerCarService iForeignPortPassengerCarService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………外埠进京客车基础信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getForeignPortPassengerCar");
        Console.log("外埠进京客车基础信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入外埠进京客车基础信息
     */
    @RequestMapping("/setForeignPortPassengerCar")
    public void setForeignPortPassengerCar(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取外埠进京客车基础信息");
        log.setInterfaceNameUrl("/foreignPortPassengerCar/setForeignPortPassengerCar");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
//            //外埠进京客车基础信息接口地址
            String GetForeignPortPassengerCar_URL = iSysConfigService.getValueforName("GetForeignPortPassengerCar_URL");

            String json = HttpUtil.get(GetForeignPortPassengerCar_URL);
            JSONObject jsonObject = JSONUtil.parseObj(json);
            String jsonlist = jsonObject.getStr("dataList");
            JSONArray jsonArray = JSONUtil.parseArray(jsonlist);
            List<ForeignPortPassengerCar> foreignPortPassengerCarList=new ArrayList<>();
            for (int i = 0; i <jsonArray.size() ; i++) {
                Object obj=jsonArray.get(i);
                JSONObject dataObj = JSONUtil.parseObj(obj);
                Map map=new HashMap();
                map.put("certificateNo", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("CERTIFICATE_NO")));
                map.put("approvedSeats", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("APPROVED_SEATS")));
                map.put("managerPhone", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("MANAGER_PHONE")));
                map.put("comName", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("COM_NAME")));
                map.put("legal", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("LEGAL")));
                map.put("address", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("ADDRESS")));
                map.put("plateNo", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("PLATE_NO")));
                map.put("plateColor", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("PLATE_COLOR")));
                map.put("licence", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("LICENCE")));
                map.put("totalWeight", DecodeClient.decryptMsgContent("dir8t930s498", "YySo0yqr3/LziC2NBAubUw==", dataObj.getStr("TOTAL_WEIGHT")));
                //map转成实体bean
                ForeignPortPassengerCar foreignPortPassengerCar = BeanUtil.fillBeanWithMap(map, new ForeignPortPassengerCar(), false);
                foreignPortPassengerCar.setUuid(IdUtil.simpleUUID());
                foreignPortPassengerCarList.add(foreignPortPassengerCar);
            }
            if (foreignPortPassengerCarList.size() > 0) {
                //保存或者更新数据
                boolean result = iForeignPortPassengerCarService.saveOrUpdateBatch(foreignPortPassengerCarList, foreignPortPassengerCarList.size());
                if (result) {
                    Console.log("获取外埠进京客车基础信息请求成功 数据更新" + foreignPortPassengerCarList.size() + " 条");
                    log.setDataCount(foreignPortPassengerCarList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取外埠进京客车基础信息保存成功");
                } else {
                    Console.log("获取外埠进京客车基础信息请求失败");
                    log.setContent("获取外埠进京客车基础信息保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }
//            List<ForeignPortPassengerCar> dataList = JSONUtil.toList(jsonArray, ForeignPortPassengerCar.class);
        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }

    }
}
