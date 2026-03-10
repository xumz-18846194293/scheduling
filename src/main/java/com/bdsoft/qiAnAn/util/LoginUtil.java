package com.bdsoft.qiAnAn.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.qiAnAn.util
 * @Author: lyc
 * @CreateTime: 2023-08-31  15:54
 * @Description: TODO
 * @Version: 1.0
 */

@Component
public class LoginUtil {

    @Value("${qiAnAn.qiAnAnUrl}")
    private String qiAnAnUrl;

    @Value("${qiAnAn.username}")
    private String username;

    @Value("${qiAnAn.password}")
    private String password;

    @RequestMapping("/getToken")
    public  String getToken(){
        Map paramLoginMap=new HashMap();
        paramLoginMap.put("password", password);
        paramLoginMap.put("username", username);
        System.out.println(paramLoginMap);
        System.out.println("请求登录地址========"+qiAnAnUrl+"external/getToken");
        String loginResult =  HttpUtil.createPost(qiAnAnUrl+"external/getToken")
                .contentType("application/json")
                .body(JSON.toJSONString(paramLoginMap)).execute().body();
        System.out.println(loginResult);
        JSONObject loginObj = JSONObject.parseObject(loginResult);
        JSONObject tokenObj = JSONObject.parseObject(loginObj.getString("result"));
        String token = tokenObj.getString("token");
        return token;
    }



}