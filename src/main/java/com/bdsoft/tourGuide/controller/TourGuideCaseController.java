package com.bdsoft.tourGuide.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.tourGuide.entity.TourGuideCase;
import com.bdsoft.tourGuide.service.ITourGuideCaseService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 导游基本信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@RestController
@RequestMapping("/tourGuideCase")
public class TourGuideCaseController {
    @Autowired
    private ITourGuideCaseService iTourGuideCaseService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………北京市导游基本信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTourGuideCase");
        Console.log("北京市导游基本信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }


    @RequestMapping("/setTravelBasicCase")
    @Transactional
    public void setTravelBasicCase(){

        String getTourGuideCase_url = iSysConfigService.getValueforName("getTourGuideCase_url");
        SimpleDateFormat sim=new SimpleDateFormat("yyyyMMddHHmmss");

        SysLog log = new SysLog();
        log.setInterfaceName("获取北京市导游基本信息数据");
        log.setInterfaceNameUrl("/tourGuideCase/setTravelBasicCase");
        log.setStartTime(new Date());
        log.setType("内部系统");
        //创建参数map
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("key", CommonUtils.getCommonConfig("getKey"));
        paramMap.put("datetime",sim.format(new Date()));
        paramMap.put("signStr",SecureUtil.md5(sim.format(new Date())+CommonUtils.getCommonConfig("getKey")+CommonUtils.getCommonConfig("lyw")));

        String post = HttpUtil.post(getTourGuideCase_url, paramMap);
        com.alibaba.fastjson.JSONObject jsonObject = com.alibaba.fastjson.JSONObject.parseObject(post);
        JSONArray data = jsonObject.getJSONArray("data");

        int count = 0;
        List<TourGuideCase> tourGuideCaseList = JSONUtil.toList(data.toString(), TourGuideCase.class);
        List<List<TourGuideCase>> lists=new ArrayList<>();

        List<TourGuideCase> tourGuideCases = new ArrayList<>();

        for (int i = 0; i <tourGuideCaseList.size() ; i++) {
            count++;
            tourGuideCaseList.get(i).setUuid(IdUtil.simpleUUID());
            tourGuideCaseList.get(i).setCreateDate(new Date());
            tourGuideCases.add(tourGuideCaseList.get(i));

            if(count > 9999){
                lists.add(tourGuideCases);
                tourGuideCases = new ArrayList<>();
                count = 0;
            }else if(i + 1 == tourGuideCaseList.size()){
                lists.add(tourGuideCases);
            }
        }

        Console.log("准备数据入库:"+tourGuideCaseList.size()+"条数据");

        boolean result=false;
        long i=0;
        for (List<TourGuideCase> list:lists) {
            i++;
            Console.log(i);
            result = iTourGuideCaseService.saveOrUpdateBatch(list, list.size());
        }
        if (result) {
            Console.log("请求成功 数据更新" + data.size() + " 条");
            log.setDataCount(data.size());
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
}
