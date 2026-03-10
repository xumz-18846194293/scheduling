package com.bdsoft.dataTransformation.inspect.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcmbxxService;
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
 *  执法检查检查模板消息
 * @author 刘雨晨
 * @since 2022-11-24
 */
@RestController
@RequestMapping("/zfjcJcmbxxx")
public class ZfjcJcmbxxController {

    @Autowired
    private IZfjcJcmbxxService iZfjcJcmbxxService;

    @Autowired
    private FrontService frontService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法检查——检查模板定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfjcJcmbxx");
        Console.log("执法检查——检查模板获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    /*
     * TODO
     *  获取执法检查检查模板消息数据
     * @Description
     * @Author bdrj
     * @Date 2022/11/24 19:57
     **/
    @RequestMapping("getZfjcJcmbxxxData")
    public List<Map> getZfjcJcmbxxxData(){
        return frontService.getZfjcJcmbxxxData();
    }
    /*
     * TODO
     *
     * @Description
     * @Author bdrj
     * @Date 2022/11/24 19:58
     **/
    @RequestMapping("setZfjcJcmbxxxData")
    public void setZfjcJcmbxxxData(){
        iZfjcJcmbxxService.setZfjcJcmbxxxData();
    }
}
