package com.bdsoft.qiAnAn.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcjbxxMapper;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxService;
import com.bdsoft.qiAnAn.entity.PushQiananRecord;
import com.bdsoft.qiAnAn.model.GxyhzgModel;
import com.bdsoft.qiAnAn.model.JcdNrxxModel;
import com.bdsoft.qiAnAn.model.JcdxxModel;
import com.bdsoft.qiAnAn.service.GxjtwService;
import com.bdsoft.qiAnAn.service.GxsjsjService;
import com.bdsoft.qiAnAn.service.IPushQiananRecordService;
import com.bdsoft.qiAnAn.util.LoginUtil;
import com.bdsoft.qiAnAn.util.RSAUtils;
import com.bdsoft.qiAnAn.util.guomi.SM2Utils;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.controller
 * @Author: lyc
 * @CreateTime: 2023-08-31  15:47
 * @Description: 企安安检查单信息推送接口
 * @Version: 1.0
 */

@RestController
@RequestMapping("/jcdxx")
public class JcdxxController {

    @Value("${qiAnAn.qiAnAnUrl}")
    private String qiAnAnUrl;


    @Resource
    private LoginUtil loginUtil;

    @Autowired
    private GxjtwService gxjtwService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private IPushQiananRecordService iPushQiananRecordService;

    @Resource
    private ZfjcJcjbxxMapper zfjcJcjbxxMapper;

    @Resource
    private IZfjcJcjbxxService zfjcJcjbxxService;

    @Autowired
    private GxsjsjService GxsjsjService;
    @Autowired //注入日志service
    public ISysLogService iSysLogService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………企安安推送信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getJcdxx");
        Console.log("企安安推送信息接口链接=="+url);
        HttpUtil.get(url);
    }

    /*
     * 定时任务2
     * */
    public void timedTask2() {
        Console.log("………………企安安推送信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getJcdgxxx");
        Console.log("企安安推送信息接口链接=="+url);
        HttpUtil.get(url);
    }
    @GetMapping("/pushJcdxx")
    public void pushJcdxx(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("企安安检查单数据推送");
        log.setInterfaceNameUrl("/jcdxx/pushJcdxx");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            // 如果请求参数有配置起始时间、结束时间
            String startDateStr = request.getParameter("startDate");
            String endDateStr = request.getParameter("endDate");

            //获取登录token
            String token = loginUtil.getToken();
            String jcdxxUrl = iSysConfigService.getValueforName("JCDXX");
            String checklistId="";
            String checkDateTime="";
            //查询检查单信息
            List<JcdxxModel> jcdxxList= gxjtwService.getJcdxx(startDateStr, endDateStr);
            //过滤后的数据集合
            List<JcdxxModel> filterateList=new ArrayList<>();
            System.out.println("检查单“主表”推送数量======"+jcdxxList.size());
            //先过滤case_Id重复数据
            Map<String,JcdxxModel> map=new HashMap();
            for (JcdxxModel jcdxxModel :jcdxxList) {
//                //公司名称（经营场所名称）不能为空 否则推不过去
//                if (StrUtil.isBlankIfStr(jcdxxModel.getCheckPlaceName())){
//                    jcdxxModel.setCheckPlaceName("暂无");
//                }
//                //公司名称（经营场所名称）不能为空 否则推不过去
//                if (StrUtil.isBlankIfStr(jcdxxModel.getCheckPlaceAdress())){
//                    jcdxxModel.setCheckPlaceAdress("暂无");
//                }
                map.put(jcdxxModel.getChecklistId(),jcdxxModel);
            }

            for (String key : map.keySet()) {
                filterateList.add(map.get(key));
            }
            log.setDataCount(filterateList.size());
            System.out.println("过滤后检查单推送数量======"+filterateList.size());
            for (JcdxxModel jcdxxModel :filterateList) {
                switch (jcdxxModel.getXzjcdxsxlx()){
                    case "20":
                        jcdxxModel.setCheckPlaceName(jcdxxModel.getMc1());
                        jcdxxModel.setCheckPlaceAdress(jcdxxModel.getJycs());
                        jcdxxModel.setSocialUnifiedCreditCode(jcdxxModel.getTyshxydm1());
                        jcdxxModel.setSiteLeaderName(jcdxxModel.getJyz());
                        jcdxxModel.setSiteLeaderMobile(jcdxxModel.getLxfs());
                        break;
                    case "30":
                        jcdxxModel.setCheckPlaceName(jcdxxModel.getMc2());
                        jcdxxModel.setCheckPlaceAdress(jcdxxModel.getZs1());
                        jcdxxModel.setSocialUnifiedCreditCode(jcdxxModel.getTyshxydm2());
                        jcdxxModel.setSiteLeaderName(jcdxxModel.getFddbr());
                        jcdxxModel.setSiteLeaderMobile(jcdxxModel.getLxfs2());
                        break;
                    case "40":
                        jcdxxModel.setCheckPlaceName(jcdxxModel.getMc3());
                        jcdxxModel.setCheckPlaceAdress(jcdxxModel.getZs2());
                        jcdxxModel.setSocialUnifiedCreditCode(jcdxxModel.getTyshxydm3());
                        jcdxxModel.setSiteLeaderName(jcdxxModel.getFzrxm());
                        jcdxxModel.setSiteLeaderMobile(jcdxxModel.getLxfs3());
                        break;
                }

                if (StrUtil.isBlankIfStr(jcdxxModel.getSiteLeaderCard())){
                    jcdxxModel.setSiteLeaderCard("0");
                }

                checklistId=jcdxxModel.getChecklistId();
                checkDateTime=jcdxxModel.getCheckDateTime();
                //第一执法人员手机号
                jcdxxModel.setCheckerMobile("0");
                jcdxxModel.setPlaceRegion("市交通委");
                jcdxxModel.setPlaceRegionCode("3");
                jcdxxModel.setPlaceStreet("市交通委");
                jcdxxModel.setSiteLeaderCard("1");
                jcdxxModel.setPlaceStreetCode("3");
                jcdxxModel.setCheckerDeptCode("3");

                if (StrUtil.isBlankIfStr(jcdxxModel.getCheckerDept())){
                    jcdxxModel.setCheckerDept("市交通委");
                }
                //第二执法人员手机号
                jcdxxModel.setWithCheckerMobile("0");
                //处理多个执法人员
                if (!StrUtil.isBlankIfStr(jcdxxModel.getCheckerName())){
                    if (jcdxxModel.getCheckerName().split(",").length>=2){
                        String[] checkerNames = jcdxxModel.getCheckerName().split(",");
                        List<String> list = new ArrayList<>(Arrays.asList(checkerNames));
                        jcdxxModel.setCheckerName(list.get(0));
                        jcdxxModel.setWithCheckerName(list.get(1));

                    }
                }
                ObjectMapper objectMapper = new ObjectMapper();
                String string = objectMapper.writeValueAsString(jcdxxModel);
//                String REAMap = RSAUtils.encryptAsPublicKey(string);
                String REAMap = SM2Utils.encrypt(string.getBytes());
                Map parameMap=new HashMap();
                parameMap.put("info",REAMap);
                //发送推送请求
//                System.out.println("请求推送检查单地址========"+qiAnAnUrl+jcdxxUrl);
                String result =  HttpUtil.createPost(qiAnAnUrl+jcdxxUrl)
                        .header("X-Access-Token",token)
                        .contentType("application/json")
                        .body(JSON.toJSONString(parameMap)).execute().body();
                Thread.sleep(200);
                JSONObject resultObj = JSONObject.parseObject(result);
                //保存推送数据日志
                PushQiananRecord pushQiananRecord=new PushQiananRecord();
                pushQiananRecord.setUuid(IdUtil.simpleUUID());
                pushQiananRecord.setChecklistId(checklistId);
                pushQiananRecord.setDataType("0");
                pushQiananRecord.setPushDate(new Date());
                pushQiananRecord.setCheckDateTime(checkDateTime);
                pushQiananRecord.setPushStatus(resultObj.getString("code"));
                pushQiananRecord.setMessage(resultObj.getString("message"));
                /**创建检查单对象 修改是否上传企安安状态*/
                ZfjcJcjbxx zfjcJcjbxx=new ZfjcJcjbxx();
                zfjcJcjbxx.setCASE_ID(jcdxxModel.getChecklistId());
                if (resultObj.getString("code").equals("200")){
                    pushQiananRecord.setStatus("true");
                    zfjcJcjbxx.setIsQaa("1");//是否上传企安安
                }else {
                    pushQiananRecord.setStatus("false");
                    zfjcJcjbxx.setIsQaa("0");//是否上传企安安
                }
                zfjcJcjbxx.setIsShouldQaa("1");
                iPushQiananRecordService.save(pushQiananRecord);
//                LambdaQueryWrapper<ZfjcJcjbxx> wrapper=new LambdaQueryWrapper<>();
//                wrapper.eq(ZfjcJcjbxx::getCASE_ID,jcdxxModel.getChecklistId());
                /**修改是否上传企安安状态*/
                zfjcJcjbxxService.updatebyCaseId(zfjcJcjbxx.getIsQaa(),zfjcJcjbxx.getIsShouldQaa(),jcdxxModel.getChecklistId());
            }
            log.setCode(200);
        }catch (Exception e){
            e.printStackTrace();
            log.setContent(e.getMessage());
            log.setCode(500);
        }finally {
            iSysLogService.save(log);
        }
    }

    @RequestMapping("/pushJcdGxxx")
    public void pushJcdGxxx(HttpServletRequest request){
        SysLog log = new SysLog();
        log.setInterfaceName("企安安检查单各项数据推送");
        log.setInterfaceNameUrl("/jcdxx/pushJcdGxxx");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //获取登录token
            String token = loginUtil.getToken();
            String jcdgxUrl = iSysConfigService.getValueforName("JCDGX");
            String checklistId="";
            String checkItemId="";
            List<JcdNrxxModel>  jcdNrxxModelList= GxsjsjService.getjcdNrxx();
            List<JcdNrxxModel> filterateList=new ArrayList<>();
            Map<String,JcdNrxxModel> map=new HashMap();
            log.setDataCount(filterateList.size());
            //先过滤重复数据
            for (JcdNrxxModel jcdNrxxModel:jcdNrxxModelList) {
                map.put(jcdNrxxModel.getChecklistId()+jcdNrxxModel.getCheckItemId(),jcdNrxxModel);
            }
            for (String key : map.keySet()) {
                filterateList.add(map.get(key));
            }
            for (JcdNrxxModel jcdNrxxModel:filterateList) {
                if (jcdNrxxModel.getRectifyLimitTime().equals("-")){
                    jcdNrxxModel.setRectifyLimitTime("");
                }
                if (!StrUtil.isBlankIfStr(jcdNrxxModel.getCheckStatus())){
                    if (jcdNrxxModel.getCheckStatus().equals("4")){
                        jcdNrxxModel.setCheckStatus("3");
                    }
                    if (jcdNrxxModel.getCheckStatus().equals("2")){
                        jcdNrxxModel.setRectifyType("1");
                    }
                }
                checklistId=jcdNrxxModel.getChecklistId();
                checkItemId=jcdNrxxModel.getCheckItemId();
                //bean转json
                ObjectMapper objectMapper = new ObjectMapper();
                String string = objectMapper.writeValueAsString(jcdNrxxModel);
//                System.out.println("参数原文："+string);
//                String REAMap = RSAUtils.encryptAsPublicKey(string);
                String REAMap = SM2Utils.encrypt(string.getBytes());
                Map parameMap=new HashMap();
                parameMap.put("info",REAMap);
//                System.out.println("请求推送检查项（内容）地址========"+qiAnAnUrl+jcdgxUrl);
                String result =  HttpUtil.createPost(qiAnAnUrl+jcdgxUrl)
                        .header("X-Access-Token",token)
                        .contentType("application/json")
                        .body(JSON.toJSONString(parameMap)).execute().body();
                Thread.sleep(200);

                JSONObject resultObj = JSONObject.parseObject(result);
                //保存推送数据日志
                PushQiananRecord pushQiananRecord=new PushQiananRecord();
                pushQiananRecord.setUuid(IdUtil.simpleUUID());
                pushQiananRecord.setChecklistId(checklistId);
                pushQiananRecord.setCheckItemId(checkItemId);
                pushQiananRecord.setDataType("1");
                pushQiananRecord.setPushDate(new Date());
                pushQiananRecord.setPushStatus(resultObj.getString("code"));
                pushQiananRecord.setMessage(resultObj.getString("message"));
                if (resultObj.getString("code").equals("200")){
                    pushQiananRecord.setStatus("true");
                }else {
                    pushQiananRecord.setStatus("false");
                }
                iPushQiananRecordService.save(pushQiananRecord);
            }
            log.setCode(200);
        }catch (Exception e){
            e.printStackTrace();
            log.setContent(e.getMessage());
            log.setCode(500);
        }finally {
            iSysLogService.save(log);
        }
    }


    //更新隐患整改
    @RequestMapping("/PushJcdGxyhzgxx")
    public void pushJcdGxyhzg(){
        SysLog log = new SysLog();
        log.setInterfaceName("企安安检查单更新隐患数据推送");
        log.setInterfaceNameUrl("/jcdxx/PushJcdGxyhzgxx");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //获取登录token
            String token = loginUtil.getToken();
            System.out.println("token:"+token);
            String gxyhzgjgUrl = iSysConfigService.getValueforName("GXYHZGJG");
            String checklistId="";
            List<GxyhzgModel> gxyhzgModelList=GxsjsjService.getJcdGxyhzgxx();
            for (GxyhzgModel gxyhzgModel:gxyhzgModelList) {
                if (StrUtil.isBlankIfStr(gxyhzgModel.getRectifyStatus())){
                    gxyhzgModel.setRectifyStatus("1");
                }
                //bean转json
                ObjectMapper objectMapper = new ObjectMapper();
                String string = objectMapper.writeValueAsString(gxyhzgModel);
                System.out.println("参数原文："+string);
//                String REAMap = RSAUtils.encryptAsPublicKey(string);
                String REAMap = SM2Utils.encrypt(string.getBytes());
//                System.out.println(REAMap);
                Map parameMap=new HashMap();
                parameMap.put("info",REAMap);
                String result =  HttpUtil.createPost(qiAnAnUrl+gxyhzgjgUrl)
                        .header("X-Access-Token",token)
                        .contentType("application/json")
                        .body(JSON.toJSONString(parameMap)).execute().body();
                Thread.sleep(200);

                JSONObject resultObj = JSONObject.parseObject(result);
                System.out.println(resultObj);
                //保存推送数据日志
                PushQiananRecord pushQiananRecord=new PushQiananRecord();
                pushQiananRecord.setUuid(IdUtil.simpleUUID());
                pushQiananRecord.setChecklistId(checklistId);
                pushQiananRecord.setDataType("2");
                pushQiananRecord.setPushDate(new Date());
                pushQiananRecord.setPushStatus(resultObj.getString("code"));
                pushQiananRecord.setMessage(resultObj.getString("message"));
                if (resultObj.getString("code").equals("200")){
                    pushQiananRecord.setStatus("true");
                }else {
                    pushQiananRecord.setStatus("false");
                }
                iPushQiananRecordService.save(pushQiananRecord);
            }
            log.setCode(200);
        }catch (Exception e){
            e.printStackTrace();
            log.setContent(e.getMessage());
            log.setCode(500);
        }finally {
            iSysLogService.save(log);
        }
    }

}
