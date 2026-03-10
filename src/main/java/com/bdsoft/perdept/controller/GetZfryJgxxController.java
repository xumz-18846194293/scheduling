package com.bdsoft.perdept.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.dataTransformation.punish.entity.ZfryJgxx;
import com.bdsoft.dataTransformation.punish.service.IZfryJgxxService;
import com.bdsoft.perdept.model.ZfryJgxxModel;
import com.bdsoft.perdept.perdetutil.PerDeptUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

/**
 * 机构信息同步
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName GetZfryJgxxController.java
 * @createTime 2024年01月10日 11:45:00
 */
@RestController
@RequestMapping("/getzfryjgxx")
public class GetZfryJgxxController {

    @Autowired
    private IZfryJgxxService jgxxService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法机构信息表(ZFRYXGXXSJ.ZFRY_JGXX)更新,定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("updatezfryjgxx");
        Console.log("执法机构信息表(ZFRYXGXXSJ.ZFRY_JGXX)更新,接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /**
     * 获取机构信息
     */
    @RequestMapping("/updatezfryjgxx")
    public void updatezfryjbxx(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取机构信息GetZfryJgxx");
        log.setInterfaceNameUrl("/getzfryjgxx/updatezfryjgxx");
        log.setType("在四包获取机构信息数据");
        log.setStartTime(new Date());
        try {
            int count = 0;
            int total = 0;
            int pageNum =1;
            JSONObject json = PerDeptUtil.getJgxx(pageNum);
            if(json.isEmpty() || json.getInt("code") != 200){
                Console.log("获取执法机构信息---ZfryJgxxServiceImpl获取token失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
                log.setContent("获取机构信息失败");
                iSysLogService.save(log);
                return;
            }
            QueryWrapper queryWrapper = new QueryWrapper();
            jgxxService.remove(queryWrapper);
            JSONObject datajson = json.getJSONObject("data");
            JSONArray jsonArray =datajson.getJSONArray("items");
            Console.log("获取机构信息---ZfryJgxxServiceImpl请求成功；数据总条数："+datajson.getInt("total"));
            List<ZfryJgxxModel> jgxxList = jsonArray.toList(ZfryJgxxModel.class);
            count = count+jgxxList.size();
            List<ZfryJgxx> zfryJgxxesList = BeanUtil.copyToList(jgxxList,ZfryJgxx.class,null);
            Console.log("获取机构信息---zfryJgxxesList:"+zfryJgxxesList.size());
            total = (datajson.getInt("total")/100)+1;
            for (int i = 1; i< total; i++) { //10
                pageNum = pageNum+1;
                JSONObject myjson = PerDeptUtil.getJgxx(pageNum);
                if(myjson.isEmpty() || myjson.getInt("code") != 200){
                    break;
                }
                JSONObject data = myjson.getJSONObject("data");
                JSONArray items =data.getJSONArray("items");
                List<ZfryJgxxModel> pjgxxInfoList = items.toList(ZfryJgxxModel.class);
                List<ZfryJgxx> zfryJgxxes = BeanUtil.copyToList(pjgxxInfoList,ZfryJgxx.class,null);
                count = count+jgxxList.size();
                zfryJgxxesList.addAll(zfryJgxxes);
            }
            jgxxService.saveBatch(zfryJgxxesList);
            Console.log("获取机构信息---结束count:"+count);
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("获取机构信息保存成功");
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
