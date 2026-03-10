package com.bdsoft.foreignPortCharteredCar.controller;


import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.foreignPortCharteredCar.entity.ForeignPortCharteredCar;
import com.bdsoft.foreignPortCharteredCar.service.IForeignPortCharteredCarService;
import com.bdsoft.foreignPortPassengerCar.service.IForeignPortPassengerCarService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 * 外埠包车备案信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-10-11
 */
@RestController
@RequestMapping("/foreignPortCharteredCar")
public class ForeignPortCharteredCarController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private IForeignPortCharteredCarService iForeignPortCharteredCarService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………外埠包车备案信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getForeignPortCharteredCar");
        Console.log("外埠包车备案信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    @RequestMapping("/setForeignPortCharteredCar")
    public void setForeignPortCharteredCar(String strDate,String endDate){
        SysLog log = new SysLog();
        log.setInterfaceName("获取外埠包车备案信息");
        log.setInterfaceNameUrl("/foreignPortCharteredCar/setForeignPortCharteredCar");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //创建获取签名参数map
            Map<String,Object> paramMap =new HashMap<>();
            //取到签名Sing
            paramMap.put("version", "V1.0");
            long time = System.currentTimeMillis();
            paramMap.put("timestamp",System.currentTimeMillis());
            paramMap.put("user_name", "09E026F5495411ED99B2FA163EEB6958");
            paramMap.put("pass_word", "90964FB82EE211EBA80915B443FF85A790964FB92EE211EBA80915B443EE85A7");
            String sing = getSign(paramMap, "e0fbab1c403b40568c5fec91fe45a577");

            //外埠包车登录接口地址
            String GetForeignPortCharteredCarLogin_URL = iSysConfigService.getValueforName("GetForeignPortCharteredCarLogin_URL");
            //创建拼接登录接口参数
            Map<String,Object> paramLoginMap =new HashMap<>();
            Map requestHeadMap=new HashMap();
            requestHeadMap.put("version", "V1.0");
            requestHeadMap.put("timestamp",time );
            requestHeadMap.put("sign",sing );
            Map requestBodyMap=new HashMap();
            requestBodyMap.put("user_name", "09E026F5495411ED99B2FA163EEB6958");
            requestBodyMap.put("pass_word", "90964FB82EE211EBA80915B443FF85A790964FB92EE211EBA80915B443EE85A7");
            paramLoginMap.put("request_head", requestHeadMap);
            paramLoginMap.put("request_body", requestBodyMap);

            //调用登录接口拿到Token
            String loginResult =  HttpUtil.createPost(GetForeignPortCharteredCarLogin_URL)
                    .contentType("application/json")
                    .body(JSON.toJSONString(paramLoginMap)).execute().body();
            System.out.println(loginResult);
            JSONObject loginObj = JSONObject.parseObject(loginResult);
            JSONObject tokenObj = JSONObject.parseObject(loginObj.getString("result"));
            String token = tokenObj.getString("token");
            //拿到Token后再次加密取到Sing（查询外埠包车备案订单数据用）
            paramMap.clear();
            paramMap.put("version", "V1.0");
            long tokenTime = System.currentTimeMillis();
            paramMap.put("timestamp",tokenTime);
            paramMap.put("token", token);

            //如果不传开始时间 默认当前时间 前一天
            if (!StrUtil.isBlankIfStr(strDate)){
                paramMap.put("startUpdateTime", strDate);
            }else {
                //时间偏移 如果不传时间 默认查前一天到当前时间
                String  dateStr = DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss");
                Date date = DateUtil.parse(dateStr);
                DateTime dateTime = DateUtil.offsetDay(date, -1);
                strDate = DateUtil.format(dateTime, "yyyy-MM-dd HH:mm:ss");
                paramMap.put("startUpdateTime", strDate);
            }
            //如果不传结束时间 默认到当前时间
            if (!StrUtil.isBlankIfStr(endDate)){
                paramMap.put("endUpdateTime", endDate);
            }else {
                endDate = DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss");
                paramMap.put("endUpdateTime", endDate);
            }
            //拿到查询外埠包车备案订单数据 要用的sing签名
            String querySing = getSign(paramMap, "e0fbab1c403b40568c5fec91fe45a577");
            //拼接查询外埠包车备案订单数据 的参数
            Map<String,Object> paramQueryMap =new HashMap<>();
            Map HeadMap=new HashMap();
            HeadMap.put("version", "V1.0");
            HeadMap.put("timestamp",tokenTime );
            HeadMap.put("token", token);
            HeadMap.put("sign",querySing );
            Map BodyMap=new HashMap();
            BodyMap.put("startUpdateTime",strDate);
            BodyMap.put("endUpdateTime", endDate);
            paramQueryMap.put("request_head", HeadMap);
            paramQueryMap.put("request_body", BodyMap);

            //站点信息接口地址
            String GetForeignPortCharteredCar_URL = iSysConfigService.getValueforName("GetForeignPortCharteredCar_URL");
            //发送请求查询外埠包车备案订单数据
            String json =  HttpUtil.createPost(GetForeignPortCharteredCar_URL)
                    .contentType("application/json")
                    .body(JSON.toJSONString(paramQueryMap)).execute().body();

            List<ForeignPortCharteredCar> foreignPortCharteredCarList=new ArrayList<>();
            JSONObject jsonObject = JSONObject.parseObject(json);
            JSONArray results = jsonObject.getJSONArray("result");
            for (int i = 0; i <results.size() ; i++) {

                ForeignPortCharteredCar foreignPortCharteredCar1 = JSONUtil.toBean(results.get(i).toString(), ForeignPortCharteredCar.class);
                JSONObject jsonObject1 = (JSONObject) JSONObject.toJSON(results.get(i));
                foreignPortCharteredCar1.setTranscertificateCode( jsonObject1.getString("transCertificateCode"));
                foreignPortCharteredCar1.setValidbeginDate( jsonObject1.getString("validBeginDate"));
                foreignPortCharteredCarList.add(foreignPortCharteredCar1);
            }
            boolean result = false;
            Console.log("获取外埠包车备案信息数据条数-longdistanceCarList:" + foreignPortCharteredCarList.size());
            if (foreignPortCharteredCarList.size() > 0) {
                //保存或者更新数据
                result = iForeignPortCharteredCarService.saveOrUpdateBatch(foreignPortCharteredCarList, foreignPortCharteredCarList.size());
                if (result) {
                    Console.log("获取外埠包车备案信息请求成功 数据更新" + foreignPortCharteredCarList.size() + " 条");
                    log.setDataCount(foreignPortCharteredCarList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("外埠包车备案信息保存成功");
                } else {
                    Console.log("外埠包车备案信息请求失败");
                    log.setContent("外埠包车备案信息保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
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

    /**
     * 获取参数签名
     *
     * @param paramMap   签名参数
     * @param signSecret 签名密钥
     * @return
     */
    public static String getSign(Map<String, Object> paramMap, String signSecret) {
        SortedMap<String, Object> smap = new TreeMap<String, Object>(paramMap);
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, Object> m : smap.entrySet()) {
            Object value = m.getValue();
            if (value != null && StrUtil.isNotBlank(String.valueOf(value))) {
                stringBuffer.append(m.getKey()).append("=").append(value).append("&");
            }
        }
        stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());

        String argPreSign = stringBuffer.append("&signSecret=").append(signSecret).toString();
        String signStr = SecureUtil.md5(argPreSign).toUpperCase();

        return signStr;
    }



    @RequestMapping("/importForeignPortCharteredCar")
    public void importForeignPortCharteredCar(){
        String str="2022-09-01 00:00:00";
        String end="2022-09-03 00:00:00";

        Date strDate = DateUtil.parse(str);
        Date endDate = DateUtil.parse(end);

        for (int i = 0; i <500 ; i++) {

            strDate = DateUtil.offsetDay(strDate, +2);
            endDate = DateUtil.offsetDay(endDate, +2);
            System.out.println(endDate);
            if (strDate.getTime()>System.currentTimeMillis() || endDate.getTime()>System.currentTimeMillis()){
                break;
            }
            setForeignPortCharteredCar(DateUtil.format(strDate,"yyyy-MM-dd HH:mm:ss" ),DateUtil.format(endDate,"yyyy-MM-dd HH:mm:ss" ));
            System.out.println(DateUtil.format(strDate,"yyyy-MM-dd HH:mm:ss" ));
            System.out.println(DateUtil.format(endDate,"yyyy-MM-dd HH:mm:ss" ));
        }
    }

}
