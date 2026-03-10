package com.bdsoft.laxxGpsZh.controller;


import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
import com.bdsoft.laxxGpsZh.service.IZfxwLaxxService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 执法行为_立案信息 前端控制器
 * </p>
 *
 * @author 徐明志
 * @since 2022-10-02
 */
@RestController
@RequestMapping("/ZfxwLaxx")
public class ZfxwLaxxController {

    @Autowired
    private IZfxwLaxxService iZfxwLaxxService;

    //        JCDDJWZBWD    检查地点经度坐标经度
//        JCDDJWZBJD    检查地点经度坐标纬度


    /*
     * 定时任务启动CronUtil.restart();
     * */
    @RequestMapping("/setTaskState")
    public void starTask(String state){
        ResultData resultData = new ResultData();
        try {
            List<ZfxwLaxx> list = iZfxwLaxxService.list();
            for (ZfxwLaxx zfx:list) {
               String jd =  zfx.getJcddjwzbjd();
               String wd =  zfx.getJcddjwzbwd();
               if(StrUtil.isEmpty(jd) || StrUtil.isEmpty(wd)){
                    continue;
               }
                Map<String,String> map = CommonUtils.GPSformatConversion("WGS-84",jd,wd);
                zfx.setJcddjwzbjd(map.get("GCJ-02_JD"));
                zfx.setJcddjwzbwd(map.get("GCJ-02_WD"));
            }
           boolean result = iZfxwLaxxService.updateBatchById(list);
            Console.log("结果："+result);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
