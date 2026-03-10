package com.bdsoft.dataTransformation.document.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.document.service.IZfwsJabgService;
import com.bdsoft.dataTransformation.document.service.impl.IZfwsJabgZdServiceImpl;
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
 *  执法文书——结案报告（前置机，老处罚融合入库）
 * @author 刘雨晨
 * @since 2022-12-03
 */
@RestController
@RequestMapping("/zfwsJabg")
public class ZfwsJabgController {
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……结案报告相关数据定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfwsJabgData");
        Console.log("结案报告相关数据获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IZfwsJabgService iZfwsJabgService;
    @Autowired
    private IZfwsJabgZdServiceImpl iZfwsJabgZdService;
    //获取前置机结案报告相关数据
    @RequestMapping("getQzjZfwsJabgData")
    public List<ZfwsJabg> getQzjZfwsJabgData(){
        return frontService.getQzjZfwsJabgData();
    }
    //获取老处罚结案报告相关数据
    @RequestMapping("getLcfZfwsJabgData")
    public List<ZfwsJabg> getLcfZfwsJabgData(){
        return oldPunishService.getLcfZfwsJabgData();
    }
    //入库结案报告相关数据（AP_DEV_JTW_DATA_ANALYSIS）
    @RequestMapping("setZfwsJabgData")
    public void setZfwsJabgData(){
        iZfwsJabgService.setZfwsJabgData();
    }
    //入库结案报告相关数据（GXZFZD）
    @RequestMapping("setZfwsJabgZdData")
    public void setZfwsJabgZdData(){
        iZfwsJabgZdService.setZfwsJabgZdData();
    }
    public void deleteZfwsJabgData(){
        iZfwsJabgService.deleteZfwsJabgData();
    }
    public void deleteZfwsJabgZdData(){
        iZfwsJabgZdService.deleteZfwsJabgZdData();
    }
}
