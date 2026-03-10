package com.bdsoft.dataTransformation.complaint.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.complaint.service.ZfxwTsdjQzjService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 投诉登记前置机数据抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ZfxwTsdjQzjController.java
 * @createTime 2022年11月28日 16:22:00
 */
@RestController
@RequestMapping("/zfxwTsdjQzj")
public class ZfxwTsdjQzjController {

    @Autowired
    private ZfxwTsdjQzjService zfxwTsdjQzjService;

    /**
     * 全量数据手动同步
     * @return
     */
    @RequestMapping("/setZfxwTsdjbQzj")
    public Map setZfxwTsdjbQzj() {
        Map map = new HashMap();
        try {
            zfxwTsdjQzjService.setZfxwTsdjbQzj();
            map.put("code",200);
            map.put("massage","投诉登记前置机数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","投诉登记前置机数据插入失败：" + e.getMessage());
            return map;
        }
        return map;
    }

    /**
     * 定时同步投诉登记前置机数据
     * @return
     */
    @RequestMapping("/setZfxwTsdjbQzjEveryDay")
    public Map setZfxwTsdjbQzjEveryDay() {
        Map map = new HashMap();
        try {
            zfxwTsdjQzjService.setZfxwTsdjbQzjEveryDay();
            map.put("code",200);
            map.put("massage","投诉登记前置机数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","投诉登记前置机数据插入失败：" + e.getMessage());
            return map;
        }
        return map;
    }

    /**
     * 定时任务调用，其中再hutool的公用线程池中调用接口，抽取数据
     */
//    public void timedTask() {
//        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
//        // 投诉登记前置机数据抽取
//        ThreadUtil.execute(new Runnable() {
//            @Override
//            public void run() {
//                String url = myiSysConfigService.getValueforName("setZfxwTsdjbQzjEveryDay");
//                Console.log("…………投诉登记前置机数据抽取开始………" + url);
//                HttpUtil.get(url);
//            }
//        });
//    }
    public void timedTask() {
        Console.log("……投诉登记前置机数据抽取开始…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("setZfxwTsdjbQzjEveryDay");
        Console.log("投诉登记前置机数据抽取开始==接口地址==="+url);
        String result1 = HttpUtil.get(url);
    }
}
