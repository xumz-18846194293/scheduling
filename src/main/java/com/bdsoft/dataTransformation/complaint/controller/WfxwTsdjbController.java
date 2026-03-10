package com.bdsoft.dataTransformation.complaint.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.complaint.service.WfxwTsdjDpService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 老处罚系统投诉登记相关数据定时抽取
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName WfxwTsdjbController.java
 * @createTime 2022年11月28日 11:53:00
 */
@RestController
@RequestMapping("/wfxwTsdjb")
public class WfxwTsdjbController {

    @Autowired
    private WfxwTsdjDpService wfxwTsdjDpService;

    /**
     * 全量数据手动同步
     * @return
     */
    @RequestMapping("/setWfxwTsdjb")
    public Map setWfxwTsdjb() {
        Map map = new HashMap();
        try {
            wfxwTsdjDpService.setWfxwTsdjb();
            map.put("code",200);
            map.put("massage","老处罚投诉等级数据插入成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","老处罚投诉等级数据插入失败：" + e.getMessage());
            return map;
        }
        return map;
    }

    /**
     * 定时同步数据
     * @return
     */
    @RequestMapping("/setWfxwTsdjbEveryDay")
    public Map setWfxwTsdjbEveryDay() {
        Map map = new HashMap();
        try {
            wfxwTsdjDpService.setWfxwTsdjbEveryDay();
            map.put("code",200);
            map.put("massage","老处罚投诉登记数据定时同步成功");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("code",500);
            map.put("massage","老处罚投诉登记数据定时同步失败：" + e.getMessage());
            return map;
        }
        return map;
    }

    /**
     * 定时任务调用，其中再hutool的公用线程池中调用接口，抽取数据
     */
    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        // 老处罚系统投诉登记相关数据定时抽取
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("setWfxwTsdjbEveryDay");
                Console.log("…………老处罚系统投诉登记相关数据定时抽取开始………" + url);
                HttpUtil.get(url);
            }
        });
    }
}
