package com.bdsoft.addressTranslation.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.addressTranslation.entity.PunishCaseInfoZh;
import com.bdsoft.addressTranslation.service.IPunishCaseInfoZhService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyZdService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.RegEx;
import java.util.*;

/**
 * <p>
 * 处罚案件信息表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-29
 */
@RestController
@RequestMapping("/punishCaseInfoZh")
public class PunishCaseInfoZhController {
    @Autowired
    private IPunishCaseInfoZhService iPunishCaseInfoZhService;
    @Autowired //注入日志service
    public ISysLogService iSysLogService;
    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……投诉举报地址转经纬度接口定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getPunishCaseInfoZh");
        Console.log("投诉举报地址转经纬度接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /*
     * @description:处罚案件地址转经纬度
     * @author: lyc
     * @date: 2022/12/29 16:16
     * @param:
     * @return:
     **/
    @RequestMapping("addressTranslation")
    public void addressTranslation(){
        SysLog log = new SysLog();
        log.setInterfaceName("勤务地址转经纬度接口");
        log.setInterfaceNameUrl("/punishCaseInfo/addressTranslation");
        log.setStartTime(new Date());
        String errorJson="";
        Map errorMap=new HashMap();
        try {
            //勤务地址转经纬度接口地址
            String GetAddressTranslation_URL = iSysConfigService.getValueforName("GetAddressTranslation_URL");
            //地址转换接口参数集合
            Map map=new HashMap();
            List<PunishCaseInfoZh> punishCaseInfoZhList= iPunishCaseInfoZhService.getPunishCaseInfoData();


            Map<Integer,PunishCaseInfoZh> map1 = new HashMap<>();

            Map<Integer,String> map2 = new HashMap<>();

            Map<String,Map<String,String>> map3 = new HashMap<>();

            Console.log("过滤前要转换的数量"+punishCaseInfoZhList.size());
            for (PunishCaseInfoZh punishCaseInfo:punishCaseInfoZhList) {
                //map1存储<数据id,数据对象>
                map1.put(punishCaseInfo.getCaseId(),punishCaseInfo);
                //map2存储<数据id,要转换的地址>
                map2.put(punishCaseInfo.getCaseId(),punishCaseInfo.getAddress());
                //map3存储<要转换的地址,经纬度集合>
                map3.put(punishCaseInfo.getAddress(),new HashMap<>());
            }

            for (String address:map3.keySet()){
                map.put("city","北京市");
                map.put("appKey","b1ed42d36fdb4ca3bba2413e9a7ee7e9");
                map.put("page_num","1");
                map.put("page_size","1");
                map.put("keywords",address);
//                System.out.println(map);
                String reslut = HttpUtil.get(GetAddressTranslation_URL, map);
//                String reslut="{\"data\":{\"currentDistrict\":{\"adcode\":\"110000\",\"centerPoint\":\"116.407251,39.90452\",\"level\":1,\"name\":\"北京市\"},\"nearbyParam\":null,\"rows\":[{\"address\":\"北京市东城区\",\"city\":\"北京市\",\"distance\":0.0,\"district\":\"东城区\",\"location\":\"116.422029,39.883637\",\"name\":\"体育馆路10号\",\"naviLocation\":\"116.422039,39.883637\",\"nid\":\"MAPNQPQMHPYBXMTNYWTWH\",\"phone\":\"\",\"province\":\"北京市\",\"score\":1.0}],\"total\":20},\"errcode\":0,\"errmsg\":\"\"}";
                errorJson=reslut;
                errorMap=map;
                map.clear();
//                System.out.println(reslut);
                JSONObject jsonObject = JSONObject.parseObject(reslut);
                Object data = jsonObject.get("data");
                JSONObject jsonData = (JSONObject) JSONObject.toJSON(data);
                JSONArray rows = jsonData.getJSONArray("rows");
                if (rows.size()==0){
                    continue;
                }
                JSONObject jsonRowsData = (JSONObject) JSONObject.toJSON(rows.get(0));

                String location = jsonRowsData.getString("location");
                String[] split = location.split(",");

                Map jwd = new HashMap();
                jwd.put("jcddjwzbjd",split[0]);
                jwd.put("jcddjwzbwd",split[1]);
                map3.put(address,jwd);
//                Thread.sleep(100);

            }
            Console.log("去重后的数据大小====" + map3.size());

            List<PunishCaseInfoZh> zhlist = new ArrayList<>();
            for (Integer caseid:map2.keySet()){
                Map<String,String> jwdmap = map3.get(map2.get(caseid));//经纬度
                PunishCaseInfoZh punishCaseInfo = map1.get(caseid);
                punishCaseInfo.setJcddjwzbjd(jwdmap.get("jcddjwzbjd"));
                punishCaseInfo.setJcddjwzbwd(jwdmap.get("jcddjwzbwd"));
                punishCaseInfo.setIsTransformation("1");
                punishCaseInfo.setType("1");
                punishCaseInfo.setCaseId(caseid);
                map1.put(caseid,punishCaseInfo);

                zhlist.add(punishCaseInfo);
                if(zhlist.size()>10000){
                    iPunishCaseInfoZhService.updateBatchById(zhlist);
                    Console.log("已转换数量====" + zhlist.size());
                    zhlist.clear();
                }
            }
            //存储zhlist
            iPunishCaseInfoZhService.updateBatchById(zhlist);
            Console.log("已转换数量====" + zhlist.size());
        }catch (Exception e){
            System.out.println("异常的json=============================="+errorJson);
            System.out.println("异常的Map=============================="+errorMap);
            e.printStackTrace();
        }
    }

}
