package com.bdsoft.dataTransformation.other.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.other.entity.YsjCzYh;
import com.bdsoft.dataTransformation.other.service.IYsjCzYhService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@RestController
@RequestMapping("/ysjCzYh")
public class YsjCzYhController {
    @Autowired
    private IYsjCzYhService iYsjCzYhService;
    @Autowired
    private OldPunishService oldPunishService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……出租汽车企业信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getYsjCzYh");
        Console.log("出租汽车企业信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @RequestMapping("getYsjCzYhData")
    public List<YsjCzYh> getYsjCzYhData(){
        return oldPunishService.getYsjCzYhData();
    }
    @RequestMapping("setYsjCzYhData")
    public void setYsjCzYhData(){
        iYsjCzYhService.setYsjCzYhData();
    }
    @RequestMapping("deleteYsjCzYhData")
    public void deleteYsjCzYhData(){
        iYsjCzYhService.deleteYsjCzYhData();
    }
}
