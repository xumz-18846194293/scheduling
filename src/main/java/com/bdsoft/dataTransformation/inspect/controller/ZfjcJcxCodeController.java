package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcxCodeService;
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
 *  执法检查_检查项代码
 * @author 刘雨晨
 * @since 2022-11-28
 */
@RestController
@RequestMapping("/zfjcJcxCode")
public class ZfjcJcxCodeController {

    @Autowired
    private IZfjcJcxCodeService iZfjcJcxCodeService;
    @Autowired
    private FrontService frontService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查_检查项代码定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcxCode");
        Console.log("执法检查_检查项代码获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    //获取执法检查_检查项代码数据
    @RequestMapping("getZfjcJcxCode")
    public List<Map> getZfjcJcxCode(){
        return frontService.getZfjcJcxCode();
    }
    //入库执法检查_检查项代码数据
    @RequestMapping("setZfjcJcxCode")
    private void  setZfjcJcxCode(){
        iZfjcJcxCodeService.setZfjcJcxCode();
    }
    public void deleteZfjcJcxCodeData(){
        iZfjcJcxCodeService.deleteZfjcJcxCodeData();
    }
}
