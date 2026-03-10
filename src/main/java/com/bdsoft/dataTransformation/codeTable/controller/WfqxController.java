package com.bdsoft.dataTransformation.codeTable.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.entity.Wfqx;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.codeTable.service.IWfqxService;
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
@RequestMapping("/wfqx")
public class WfqxController {

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法要素——执法情形数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getWfqx");
        Console.log("执法要素——执法情形数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }


    @Autowired
    private IWfqxService iWfqxService;
    @Autowired
    private IOldPunishService iOldPunishService;

    //获取执法要素——执法情形数据
    @RequestMapping("getTleisYwsjCfyjxmData")
    public List<Wfqx> getTleisYwsjCfyjxmData(){
        return iOldPunishService.getTleisYwsjCfyjxmData();
    }
    //入库执法要素——执法情形数据
    @RequestMapping("setTleisYwsjCfyjxmData")
    public void setTleisYwsjCfyjxmData(){
        iWfqxService.setTleisYwsjCfyjxmData();
    }
    @RequestMapping("deleteTleisYwsjCfyjxmData")
    public void deleteTleisYwsjCfyjxmData(){
        iWfqxService.deleteTleisYwsjCfyjxmData();
    }


}
