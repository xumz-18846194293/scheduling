package com.bdsoft.dataTransformation.codeTable.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.entity.WfXWS;
import com.bdsoft.dataTransformation.codeTable.service.IWfxwService;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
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
 * @since 2022-12-01
 */
@RestController
@RequestMapping("/wfxw")
public class WfxwController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法要素——违法行为数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getWfxw");
        Console.log("执法要素——违法行为数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @Autowired
    private IWfxwService iWfxwService;
    @Autowired
    private OldPunishService oldPunishService;
    //获取执法要素——违法行为数据
    @RequestMapping("getWfxwData")
    public List<WfXWS> getWfxwData(){
        return oldPunishService.getWfxwData();
    }
    //入库执法要素——违法行为数据
    @RequestMapping("setWfxwData")
    public void setWfxwData(){
        iWfxwService.setWfxwData();
    }
    public void deleteWfxwData(){
        iWfxwService.deleteWfxwData();
    }
}
