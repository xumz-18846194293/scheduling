package com.bdsoft.dataTransformation.jtzfzd2zfsjgs.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.jtzfzd2zfsjgs.service.IJtzfzd2zfsjgsService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 描述.养护数据定时抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName Jtzfzd2zfsjgsController.java
 * @createTime 2023年11月30日 18:39:00
 */
@RestController
@RequestMapping("/jtzfzd2zfsjgs")
public class Jtzfzd2zfsjgsController {

    @Resource
    private IJtzfzd2zfsjgsService iJtzfzd2zfsjgsService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……处罚案件立案信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("syncJtzfzd2zfsjgsData");
        Console.log("处罚案件立案信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("syncJtzfzd2zfsjgsData")
    public Map syncJtzfzd2zfsjgsData(){
        Map map = new HashMap();
        try {
            iJtzfzd2zfsjgsService.syncJtzfzd2zfsjgsData();
            map.put("code",200);
            map.put("massage","养护数据同步成功");
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","养护数据同步失败");
            return map;
        }
    }
}
