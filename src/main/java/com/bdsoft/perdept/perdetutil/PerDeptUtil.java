package com.bdsoft.perdept.perdetutil;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.bdsoft.dataTransformation.punish.entity.ZfryJbxx;
import com.bdsoft.perdept.model.PeopleInfo;
import com.bdsoft.util.CommonUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author bdsoft
 * @version 1.0
 * @description: TODO
 * @date 2023/12/29 16:46
 */
public class PerDeptUtil {
    /* @description: 获取四包人员接口token
     * @author 徐明志
     * @date 2023/12/29 16:45
     * @version 1.0
     */
    public static String getToken() {
        String tokenUrl = CommonUtils.getCommonConfig("persondept_token");
        String token = "";
        JSONObject requestBody = new JSONObject();
        requestBody.put("password","35DB167974A3C090C48DDF4FB7F54A5F");
        requestBody.put("username","bjzf");

        String relust = HttpUtil.post(tokenUrl,requestBody.toString());
        if(StrUtil.isNotEmpty(relust)){
            JSONObject relustJson =  JSONUtil.parseObj(relust);
            //返回成功
            if(relustJson.getInt("code") == 200){
                JSONObject dataJson = relustJson.getJSONObject("data");
                if(!dataJson.isEmpty()){
                    token = dataJson.getStr("access_token");
                }
            }
        }
        return token;
    }

    /**
     * @description: 获取人员信息
     * @author 徐明志
     * @date 2023/12/29 17:27
     * @version 1.0
     */
    public static JSONObject getperson(int pageNum){
        String persondept_getperson = CommonUtils.getCommonConfig("persondept_getperson");

        RestTemplate restTemplate = new RestTemplate();
        //获取token
        String token = PerDeptUtil.getToken();
        Map<String, Integer> requestBody = new HashMap<>();
        int pageSize = 100;
        requestBody.put("pageNum",pageNum);
        requestBody.put("pageSize",pageSize);
        HttpHeaders header = new HttpHeaders();
        header.setContentType(MediaType.APPLICATION_JSON);
        header.add("Authorization",token);

        // 构造请求体内容（JSON字符串）
        String jsonbody = JSONUtil.toJsonStr(requestBody);

        Console.log("获取人员信息参数=="+jsonbody);

        HttpEntity<String> httpEntity = new HttpEntity<>(jsonbody, header);
        JSONObject responseJson = restTemplate.postForObject(persondept_getperson,httpEntity, JSONObject.class);
//        JSONObject responseJson = restTemplate.exchange(persondept_getperson, HttpMethod.POST, httpEntity, JSONObject.class).getBody();
        return responseJson;
    }


    /**
     * @description: 装载数据
     * @author 徐明志
     * @date 2023/12/29 17:48
     * @version 1.0
     */
    public static List<ZfryJbxx> LoadData(List<PeopleInfo> peoList) {
        List<ZfryJbxx> zfryJbxxList = new ArrayList<>();
        for (PeopleInfo peopleInfo:peoList) {
            ZfryJbxx zfryJbxx = new ZfryJbxx();
            if(peopleInfo.getId()==null){
                continue;
            }
            zfryJbxx.setYhid(peopleInfo.getId());
            zfryJbxx.setYhm(peopleInfo.getUsername());
            zfryJbxx.setNc(peopleInfo.getChineseName());
            zfryJbxx.setSjh(peopleInfo.getPhone());
            zfryJbxx.setDlkl(peopleInfo.getPassword());
            zfryJbxx.setSsjgid(peopleInfo.getSysOrgId().intValue());
            zfryJbxx.setZwgwid(peopleInfo.getSysPostId().intValue());
            zfryJbxx.setQyzt(peopleInfo.getStatus());
            zfryJbxx.setTx(peopleInfo.getIconUrl());
            zfryJbxx.setZfzh(peopleInfo.getLawNumber());
            zfryJbxx.setRylx(peopleInfo.getType());
            zfryJbxx.setGwjb(peopleInfo.getPostLevel());
            zfryJbxx.setZppc(peopleInfo.getHireTurn());
            zfryJbxx.setZwxm(peopleInfo.getChineseName());
            zfryJbxx.setXb(peopleInfo.getSex());
            zfryJbxx.setSfz(peopleInfo.getIdcard());
            zfryJbxx.setSfzzm(peopleInfo.getIdcardFront());
            zfryJbxx.setSfzbm(peopleInfo.getIdcardBack());
            zfryJbxx.setSfzyxq(peopleInfo.getIdcardValidity());
            zfryJbxx.setCsrq(peopleInfo.getBirthday());
            zfryJbxx.setHyzk(peopleInfo.getMarriage());
            zfryJbxx.setMz(peopleInfo.getNation());
            zfryJbxx.setZzmm(peopleInfo.getPoliticlawCategory());
            zfryJbxx.setZfml(peopleInfo.getJoinPartDate());
            zfryJbxx.setRdrq(peopleInfo.getJoinPartDate());
            zfryJbxx.setCjgzrq(peopleInfo.getJoinWorkDate());
            zfryJbxx.setCszfrq(peopleInfo.getJoinLawDate());
            zfryJbxx.setGl(peopleInfo.getWorkAge());
            zfryJbxx.setSftw(peopleInfo.getVeteran());
            zfryJbxx.setZc(peopleInfo.getProfessionalTitle());
            zfryJbxx.setRzqdw(peopleInfo.getBeforeCompany());
            zfryJbxx.setRzqzw(peopleInfo.getBeforePost());
            zfryJbxx.setRzqsbjnyf(peopleInfo.getBeforeInsuranceMonth());
            zfryJbxx.setHk(peopleInfo.getHousehold());
            zfryJbxx.setHjd(peopleInfo.getHouseholdPlace());
            zfryJbxx.setJg(peopleInfo.getNativePlace());
            zfryJbxx.setCdbh(peopleInfo.getArchiveNo());
            zfryJbxx.setZgxl(peopleInfo.getHighestDegree());
            zfryJbxx.setSwtzz(peopleInfo.getOrganization());
            zfryJbxx.setZfqy(peopleInfo.getLawArea());
            zfryJbxx.setTcxq(peopleInfo.getInterest());
            zfryJbxx.setBgzj(peopleInfo.getTelephone());
            zfryJbxx.setYxdz(peopleInfo.getEmail());
            zfryJbxx.setWxh(peopleInfo.getWechat());
            zfryJbxx.setZz(peopleInfo.getHomeAddress());
            zfryJbxx.setGzk(peopleInfo.getSalaryCard());
            zfryJbxx.setSthh(peopleInfo.getCallNoheight());
            zfryJbxx.setRzrq(peopleInfo.getJoinDate());
            zfryJbxx.setZzrq(peopleInfo.getFormalDate());
            zfryJbxx.setTzrq(peopleInfo.getStopDate());
            zfryJbxx.setLzrq(peopleInfo.getLeaveDate());
            zfryJbxx.setHtjzrq(peopleInfo.getExpireDate());
            zfryJbxx.setTxrq(peopleInfo.getRetireDate());
            zfryJbxx.setRyzt(peopleInfo.getPersonStatus());
            zfryJbxx.setQm(peopleInfo.getSignUrl());
            zfryJbxx.setCjsj(DateUtil.parse(peopleInfo.getCreateTime()));
            zfryJbxx.setGxjs(DateUtil.parse(peopleInfo.getUpdateTime()));
            zfryJbxxList.add(zfryJbxx);
        }
        Console.log("获取执法人员信息---装载数据数："+zfryJbxxList.size());
        return zfryJbxxList;
    }

    public static JSONObject getJgxx(int pageNum) {
        String persondept_getJgxx = CommonUtils.getCommonConfig("persondept_getJgxx");
        Console.log("获取机构接口地址"+persondept_getJgxx);
        RestTemplate restTemplate = new RestTemplate();
        //获取token
        String token = PerDeptUtil.getToken();
        Map<String, Integer> requestBody = new HashMap<>();
        int pageSize = 100;
        requestBody.put("pageNum",pageNum);
        requestBody.put("pageSize",pageSize);
        HttpHeaders header = new HttpHeaders();
        header.setContentType(MediaType.APPLICATION_JSON);
        header.add("Authorization",token);
        // 构造请求体内容（JSON字符串）
        String jsonbody = JSONUtil.toJsonStr(requestBody);
        Console.log("获取机构信息参数=="+jsonbody);
        HttpEntity<String> httpEntity = new HttpEntity<>(jsonbody, header);
        JSONObject responseJson = restTemplate.postForObject(persondept_getJgxx,httpEntity, JSONObject.class);
        return responseJson;
    }
}
