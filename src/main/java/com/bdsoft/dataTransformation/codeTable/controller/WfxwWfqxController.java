package com.bdsoft.dataTransformation.codeTable.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.IWfxwWfqxService;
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
 * @since 2022-12-01
 */
@RestController
@RequestMapping("/wfxwWfqx")
public class WfxwWfqxController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……违法行为——违法情形定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getWfxwWfqx");
        Console.log("违法行为——违法情形数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private IWfxwWfqxService iWfxwWfqxService;
    @Autowired
    private FrontService frontService;
    //获取违法行为——违法情形数据
    @RequestMapping("getWfxwWfqxData")
    public List<Map> getWfxwWfqxData(){
        return frontService.getWfxwWfqxData();
    }
    //入库违法行为——违法情形数据
    @RequestMapping("setWfxwWfqxData")
    public void setWfxwWfqxData(){
        iWfxwWfqxService.setWfxwWfqxData();
    }
    @RequestMapping("getWfxwWfqx")
    public List<Map>getWfxwWfqx(){
        return frontService.getWfxwWfqx();
    }
    public void delWfxwWfqxData(){
        iWfxwWfqxService.delWfxwWfqxData();
    }
}
