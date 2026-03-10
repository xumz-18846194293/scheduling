package com.bdsoft.addressTranslation.controller;


import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.addressTranslation.entity.JhptTsjb8;
import com.bdsoft.addressTranslation.entity.PunishCaseInfoZh;
import com.bdsoft.addressTranslation.service.IJhptTsjb8Service;
import com.bdsoft.dataTransformation.complaint.entity.ZfxwTsdj;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 投诉举报8月份数据 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2023-10-20
 */
@RestController
@RequestMapping("/jhptTsjb")
public class JhptTsjb8Controller {

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
     ISysConfigService iSysConfigService;

    @Autowired
    private ZfxwTsdjService zfxwTsdjService;

    @Autowired
    private IJhptTsjb8Service iJhptTsjb8Service;
    @RequestMapping("addressTranslation")
    public void tsjbAddressTranslation(){
        String errorJson="";
        Map errorMap=new HashMap();
        try {
            String GetAddressTranslation_URL = iSysConfigService.getValueforName("GetAddressTranslation_URL");
            List<JhptTsjb8> zfxwTsdjList= zfxwTsdjService.getZfxwTsdj();

            //地址转换接口参数集合
            Map map=new HashMap();

            Map<String,JhptTsjb8> map1 = new HashMap<>();

            Map<String,String> map2 = new HashMap<>();

            Map<String,Map<String,String>> map3 = new HashMap<>();

            Console.log("过滤前要转换的数量"+zfxwTsdjList.size());
            for (JhptTsjb8 jhptTsjb8:zfxwTsdjList) {
//                //map1存储<数据id,数据对象>
//                map1.put(jhptTsjb8.getDjcllsh(),jhptTsjb8);
//                //map2存储<数据id,要转换的地址>
//                map2.put(jhptTsjb8.getDjcllsh(),jhptTsjb8.getAddr());
//                //map3存储<要转换的地址,经纬度集合>
//                map3.put(jhptTsjb8.getAddr(),new HashMap<>());
                map.put("city","北京市");
                map.put("appKey","b1ed42d36fdb4ca3bba2413e9a7ee7e9");
                map.put("page_num","1");
                map.put("page_size","1");
                map.put("keywords",jhptTsjb8.getAddr());
                System.out.println("keywords=========="+jhptTsjb8.getAddr());
                if (StrUtil.isBlankIfStr(jhptTsjb8.getAddr())){
                    jhptTsjb8.setJd("");
                    jhptTsjb8.setWd("");
                }else {
                    String reslut = HttpUtil.get(GetAddressTranslation_URL, map);
                    errorJson=reslut;
                    errorMap=map;
                    map.clear();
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
                    jhptTsjb8.setJd(split[0]);
                    jhptTsjb8.setWd(split[1]);
                }

//                Map jwd = new HashMap();
//                jwd.put("jd",split[0]);
//                jwd.put("wd",split[1]);
            }

//            for (String address:map3.keySet()){
////                map.put("city","北京市");
////                map.put("appKey","b1ed42d36fdb4ca3bba2413e9a7ee7e9");
////                map.put("page_num","1");
////                map.put("page_size","1");
////                map.put("keywords",address);
////                String reslut = HttpUtil.get(GetAddressTranslation_URL, map);
////                errorJson=reslut;
////                errorMap=map;
////                map.clear();
////                JSONObject jsonObject = JSONObject.parseObject(reslut);
////                Object data = jsonObject.get("data");
////                JSONObject jsonData = (JSONObject) JSONObject.toJSON(data);
////                JSONArray rows = jsonData.getJSONArray("rows");
////                if (rows.size()==0){
////                    continue;
////                }
////                JSONObject jsonRowsData = (JSONObject) JSONObject.toJSON(rows.get(0));
////
////                String location = jsonRowsData.getString("location");
////                String[] split = location.split(",");
////
////                Map jwd = new HashMap();
////                jwd.put("jd",split[0]);
////                jwd.put("wd",split[1]);
////                map3.put(address,jwd);
////                Thread.sleep(100);
//
//            }
//            Console.log("去重后的数据大小====" + map3.size());
//            List<JhptTsjb8> zhlist = new ArrayList<>();
//            for (String djcllsh:map2.keySet()){
//                Map<String,String> jwdmap = map3.get(map2.get(djcllsh));//经纬度
//                JhptTsjb8 jhptTsjb8 = map1.get(djcllsh);
//                jhptTsjb8.setJd(jwdmap.get("jd"));
//                jhptTsjb8.setWd(jwdmap.get("wd"));
//                if (StrUtil.isBlankIfStr(jhptTsjb8.getScdd()) && StrUtil.isBlankIfStr(jhptTsjb8.getScdd()) ){
//                    jhptTsjb8.setJd("");
//                    jhptTsjb8.setWd("");
//                }
//
//                map1.put(djcllsh,jhptTsjb8);
//
//                zhlist.add(jhptTsjb8);
//            }
            System.out.println(zfxwTsdjList.get(0).getWd());
            //存储zhlist
            iJhptTsjb8Service.saveBatch(zfxwTsdjList);
//            Console.log("已转换数量====" + zhlist.size());
        }catch (Exception e){
            System.out.println("异常的json=============================="+errorJson);
            System.out.println("异常的Map=============================="+errorMap);
            e.printStackTrace();
        }
    }

}
