package com.bdsoft.dataTransformation.punish.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.entity.ZfxwLaxxb;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoService;
import com.bdsoft.dataTransformation.punish.service.ZfxwLaxxbService;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-10
 */
@RestController
@RequestMapping("/zfxwLaxxb")
public class ZfxwLaxxbController {
    @Autowired
    private ZfxwLaxxbService zfxwLaxxbService;
    @Autowired
    private FrontService frontService;

    @Autowired
    private IPunishCaseInfoService punishCaseInfoService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……zfxwLaxxb定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfxwLaxxb");
        Console.log("处zfxwLaxxb信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("setzfxwLaxxbData")
    public void setzfxwLaxxbData(){
        zfxwLaxxbService.setzfxwLaxxbData();
    }

    @RequestMapping("setzfxwLaxxbDataWithDate")
    public void setzfxwLaxxbDataWithDate(String startDate,String endDate){
        zfxwLaxxbService.setzfxwLaxxbDataWithDate(startDate,endDate);
    }

    //立案信息表老处罚数据
    @RequestMapping("getLcfZfxwLaxxb")
    private List<Map> getLcfZfxwLaxxb(){
        return zfxwLaxxbService.getZfxwLaxxb();
    }
    //立案信息表网约车数据
    @RequestMapping("getWycZfxwLaxxb")
    private List<Map> getWycZfxwLaxxb(){
        return zfxwLaxxbService.getWycZfxwLaxxb();
    }
    //立案信息表新系统数据
    @RequestMapping("getXxtZfxwLaxxb")
    private List<Map> getXxtZfxwLaxxb(){
        return zfxwLaxxbService.getXxtZfxwLaxxb();
    }
    //立案信息表轨道系统数据
    public List<Map> getGdZfxwLaxxb(){
        return zfxwLaxxbService.getGdZfxwLaxxb();
    }
    //获取不需要共享经信局的违法行为数据（为了与zfxwLaxxb表各系统数据融合如：老处罚、网约车、新系统、轨道）
    public List<Map> getWfxwNotToSgs(){
        return frontService.getWfxwNotToSgs();
    }
    //获取WFXW_WFQX_GD表数据（为了与zfxwLaxxb表轨道系统数据融合）
    public List<Map> getWfxwWfqxGd(){
        return frontService.getWfxwWfqxGd();
    }

    //老处罚融合数据
    @RequestMapping("getLcfRhData")
    public List<Map> getLcfRhData(){
        return zfxwLaxxbService.getLcfRhData();
    }
    //网约车融合数据
    @RequestMapping("getWycRhData")
    public List<Map> getWycRhData(){
        return zfxwLaxxbService.getWycRhData();
    }
    //新系统融合数据
    @RequestMapping("getXxtRhData")
    public List<Map> getXxtRhData(){
        return zfxwLaxxbService.getXxtRhData();
    }
    //轨道融合数据
    public List<Map> getGdRhData(){
        return   zfxwLaxxbService.getGdRhData();
    }

    @RequestMapping("getLaxxbCount")
    public int getLaxxbCount(String date) {
        return  zfxwLaxxbService.getLaxxbCount(date);
    }
}
