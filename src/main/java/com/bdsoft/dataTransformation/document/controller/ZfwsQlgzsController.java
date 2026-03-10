package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.document.entity.ZfwsQlgzs;
import com.bdsoft.dataTransformation.document.service.IZfwsQlgzsService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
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
 * @since 2022-12-02
 */
@RestController
@RequestMapping("/zfwsQlgzs")
public class ZfwsQlgzsController {

    @Autowired
    private IZfwsQlgzsService iZfwsQlgzsService;
    @Autowired
    private FrontService frontService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法文书——权利告知书数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsQlgzs");
        Console.log("执法文书——权利告知书数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    //获取执法文书——权利告知书数据
    @RequestMapping("getZfwsQlgzsData")
    public List<ZfwsQlgzs> getZfwsQlgzsData(){
        return frontService.getzfwsQlgzsData();
    }
    //入库执法文书——权利告知书数据
    @RequestMapping("setZfwsQlgzsData")
    public void setZfwsQlgzsData(){
        iZfwsQlgzsService.setZfwsQlgzsData();
    }
}
