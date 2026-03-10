package com.bdsoft.TeamMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.bdsoft.TeamMessage.entity.CzList;
import com.bdsoft.TeamMessage.service.ICzListService;
import com.bdsoft.TeamMessage.entity.DysjList;
import com.bdsoft.TeamMessage.service.IDysjListService;
import com.bdsoft.TeamMessage.entity.TeamCase;
import com.bdsoft.TeamMessage.service.ITeamCaseService;
import com.bdsoft.TeamMessage.entity.XcList;
import com.bdsoft.TeamMessage.service.IXcListService;
import com.bdsoft.TeamMessage.entity.YkList;
import com.bdsoft.TeamMessage.service.IYkListService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 团队详细信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@RestController
@RequestMapping("/teamCase")
public class TeamCaseController {

    @Autowired //注入service层
    private ITeamCaseService caseService;


    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    @Autowired //注入 游客信息表Service
    private IYkListService iYkListService;

    @Autowired//注入 导游司机信息表Service
    private IDysjListService dysjListService;

    @Autowired//注入 操作日志信息表Service
    private ICzListService iCzListService;

    @Autowired//注入 行程信息表Service
    private IXcListService iXcListService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………团队详细信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTeamCase");
        Console.log("团队详细信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("/setTeamCase")
    @Transactional
    public void setTeamCase(){
        //团队列表接口地址
        String getTeamCase_Url = iSysConfigService.getValueforName("getTeamCase_Url");
        //根据团号获取团队详情接口地址
        String getTeamCase_Data_Url = iSysConfigService.getValueforName("getTeamCase_Data_Url");


        SysLog log = new SysLog();
        log.setInterfaceName("获取团队详细信息数据");
        log.setInterfaceNameUrl("/teamCase/setTeamCase");
        log.setStartTime(new Date());
        log.setType("内部系统");
        SimpleDateFormat sim=new SimpleDateFormat("yyyyMMddHHmmss");
        Calendar ca = Calendar.getInstance();
        ca.setTime(new Date());
        ca.add(Calendar.DATE, -1);
        Date lastMonth = ca.getTime();
        //当前日期前一天的时间
        String format = sim.format(lastMonth);
        //创建参数map集合
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("key", CommonUtils.getCommonConfig("getKey"));
        paramMap.put("ks_datetime",format);
        paramMap.put("js_datetime",sim.format(new Date()));
        paramMap.put("signStr",SecureUtil.md5(format+sim.format(new Date())+CommonUtils.getCommonConfig("getKey")+CommonUtils.getCommonConfig("lyw")));
        //发请求查询团队列表信息数据r
        String post = HttpUtil.post(getTeamCase_Url, paramMap);
        //转成map（json）
        JSONObject jsonObject = JSONObject.parseObject(post);
        List data = (List) jsonObject.get("data");

        boolean result = false;

        //遍历团队信息list        //遍历团队信息list发请求
        for (int i = 0; i <data.size() ; i++) {
            Map o = (Map) data.get(i);
            String groupno = (String) o.get("groupno");
            //清空map
            paramMap.clear();
            paramMap.put("key",CommonUtils.getCommonConfig("getKey"));
            paramMap.put("groupno",groupno);
            paramMap.put("signStr",SecureUtil.md5(paramMap.get("groupno")+CommonUtils.getCommonConfig("getKey")+CommonUtils.getCommonConfig("lyw")));
            //发请求查询团队详细信息数据
            String timeList = HttpUtil.post(getTeamCase_Data_Url, paramMap);
            //插入数据
            if (!timeList.equals("")){
                TeamCase teamCase = JSONUtil.toBean(timeList, TeamCase.class);


                //保存游客信息
                String ykList = teamCase.getYkList();
                List<YkList> ykLists=JSONUtil.toList(ykList,YkList.class);
                iYkListService.saveOrUpdateBatch(ykLists,ykLists.size());

                //保存导游司机信息
                String dysjList = teamCase.getDysjList();
                List<DysjList> dysjLists=JSONUtil.toList(dysjList,DysjList.class);
                if (dysjLists.size()>0){
                    dysjListService.saveOrUpdateBatch(dysjLists,dysjLists.size());
                }

                //保存操作日志信息
                String czList = teamCase.getCzList();
                List<CzList> czLists=JSONUtil.toList(czList, CzList.class);
                for (int j = 0; j <czLists.size() ; j++) {
                    czLists.get(j).setMId(teamCase.getId());
//                    czLists[i].setMId();
                }


                iCzListService.saveOrUpdateBatch(czLists,czLists.size());

                //保存行程信息
                String xcList = teamCase.getXcList();
                List<XcList> xcLists=JSONUtil.toList(xcList, XcList.class);
                iXcListService.saveOrUpdateBatch(xcLists,xcLists.size());

                result=caseService.saveOrUpdate(teamCase);
                System.out.println("新增第"+i+"条数据");
            }
        }
        if (result) {
            Console.log("请求成功 数据更新" + data.size() + " 条");
            log.setDataCount(data.size());
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("数据保存成功");
        } else {
            Console.log("请求失败");
            log.setContent("数据保存失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setCreateTime(new Date());
        log.setEndTime(new Date());
        iSysLogService.save(log);
    }

}
