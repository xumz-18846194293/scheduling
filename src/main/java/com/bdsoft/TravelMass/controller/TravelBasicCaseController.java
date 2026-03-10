package com.bdsoft.TravelMass.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.TravelMass.entity.TravelBasicCase;
import com.bdsoft.TravelMass.service.ITravelBasicCaseService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 北京市旅行社基本信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@RestController
@RequestMapping("/travelBasicCase")
public class TravelBasicCaseController {

    @Autowired //注入service层
    private ITravelBasicCaseService iTravelBasicCaseService;


    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………北京市旅行社基本信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTravelBasicCase");
        Console.log("北京市旅行社基本信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }


    @RequestMapping("/setTravelBasicCase")
    @Transactional
    public void setTravelBasicCase(){
        //旅行社基本信息接口地址
        String getTravelBasicCase_Url = iSysConfigService.getValueforName("getTravelBasicCase_Url");
        TimeInterval timer = DateUtil.timer();
        SimpleDateFormat sim=new SimpleDateFormat("yyyyMMddHHmmss");
        SysLog log = new SysLog();
        log.setInterfaceName("获取北京市旅行社基本信息数据");
        log.setInterfaceNameUrl("/travelBasicCase/setTravelBasicCase");
        log.setType("内部系统");
        log.setStartTime(new Date());
        //创建参数map
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("key","Qlcc5X8lgHyCIhhw");
        paramMap.put("datetime",sim.format(new Date()));
        paramMap.put("signStr",SecureUtil.md5(sim.format(new Date())+"Qlcc5X8lgHyCIhhw"+"lywjk"));

        //发请求查数据
        String post = HttpUtil.post(getTravelBasicCase_Url, paramMap);
        //处理数据 把/替换成,
        post = post.replace("\\",",");
        JSONObject jsonObject = JSON.parseObject(post);
        String data = String.valueOf(jsonObject.get("data"));

        List<TravelBasicCase> travelBasicCaseList = JSONUtil.toList(data, TravelBasicCase.class);
        for (int i = 0; i <travelBasicCaseList.size() ; i++) {
            travelBasicCaseList.get(i).setCreateDate(new Date());
        }

        Console.log("数据长度===  " + travelBasicCaseList.size());
        Boolean result = iTravelBasicCaseService.saveOrUpdateBatch(travelBasicCaseList, travelBasicCaseList.size());

        Console.log("保存结果 ===  " + result);
        if (result) {
            Console.log("请求成功 数据更新" + travelBasicCaseList.size() + " 条");
            log.setDataCount(travelBasicCaseList.size());
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("数据保存成功");
        } else {
            Console.log("请求失败");
            log.setContent("数据保存失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setCreateTime(new Date());
        log.setEndTime(new Date());
        iSysLogService.save(log);
    }

    public static void main(String[] args) {

    }
}
