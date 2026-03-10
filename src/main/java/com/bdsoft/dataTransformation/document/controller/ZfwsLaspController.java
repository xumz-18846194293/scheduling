package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsLasp;
import com.bdsoft.dataTransformation.document.service.IZfwsLaspService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-03
 */
@RestController
@RequestMapping("/ZfwsLasp")
public class ZfwsLaspController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……文书相关——立案审批数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsLasp");
        Console.log("文书相关——立案审批数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsLaspService iZfwsLaspService;

    //获取前置机文书相关——立案审批数据
    @RequestMapping("getQzjZfwsLaspData")
    public List<ZfwsLasp> getQzjZfwsLaspData(){
        return frontService.getQzjZfwsLaspData();
    }
    //获取老处罚文书相关——立案审批数据
    @RequestMapping("getLcfZfwsLaspData")
    public List<ZfwsLasp> getLcfZfwsLaspData(){
        return oldPunishService.getLcfZfwsLaspData();
    }
    //处罚文书相关——立案审批数据
    @RequestMapping("setZfwsLaspData")
    public void  setZfwsLaspData(){
        iZfwsLaspService.setZfwsLaspData();
    }
}
