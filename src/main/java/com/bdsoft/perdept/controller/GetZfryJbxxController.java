package com.bdsoft.perdept.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.dataTransformation.punish.entity.ZfryJbxx;
import com.bdsoft.dataTransformation.punish.service.IZfryJbxxService;
import com.bdsoft.perdept.model.PeopleInfo;
import com.bdsoft.perdept.perdetutil.PerDeptUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 *  执法人员表更新
 * </p>
 *
 * @author 徐明志
 * @since 2023-12-29
 */
@RestController
@RequestMapping("/getzfryjbxx")
public class GetZfryJbxxController {

    @Autowired
    private IZfryJbxxService iZfryJbxxService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……执法人员表(ZFRYXGXXSJ.ZFRY_JBXX)更新,定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("updatezfryjbxx");
        Console.log("执法人员表(ZFRYXGXXSJ.ZFRY_JBXX)更新,接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /***
     * @description: 获取执法人员基本信息
     * @author 徐明志
     * @date 2023/12/29 16:50
     * @version 1.0
     */
    @RequestMapping("/updatezfryjbxx")
    public void updatezfryjbxx(){
        try {
            SysLog log = new SysLog();
            log.setInterfaceName("获取执法人员信息GetZfryJbxx");
            log.setInterfaceNameUrl("/getzfryjbxx/updatezfryjbxx");
            log.setType("在四包获取执法人员数据");
            log.setStartTime(new Date());
            int count = 0;
            int total = 0;
            int pageNum =1;
            JSONObject json = PerDeptUtil.getperson(pageNum);
            if(json.isEmpty() || json.getInt("code") != 200){
                Console.log("获取执法人员信息---ZfryJbxxServiceImpl获取token失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
                log.setContent("获取执法人员信息失败");
                return;
            }
            QueryWrapper queryWrapper = new QueryWrapper();
            iZfryJbxxService.remove(queryWrapper);
            JSONObject datajson = json.getJSONObject("data");
            JSONArray jsonArray =datajson.getJSONArray("items");
            Console.log("获取执法人员信息---ZfryJbxxServiceImpl请求成功；数据总条数："+datajson.getInt("total"));
            List<PeopleInfo> peoList = jsonArray.toList(PeopleInfo.class);
            count = count+peoList.size();
            List<ZfryJbxx> zfryJbxxesList = new ArrayList<>();
            zfryJbxxesList.addAll(LoadData(peoList));
            Console.log("获取执法人员信息---zfryJbxxesList:"+zfryJbxxesList.size());
//            iZfryJbxxService.saveBatch(zfryJbxxesList,zfryJbxxesList.size());
            total = (datajson.getInt("total")/100)+1;
            for (int i = 1; i< total; i++) { //10
                pageNum = pageNum+1;
                JSONObject myjson = PerDeptUtil.getperson(pageNum);
                if(myjson.isEmpty() || myjson.getInt("code") != 200){
                    break;
                }
                JSONObject data = myjson.getJSONObject("data");
                JSONArray items =data.getJSONArray("items");
                List<PeopleInfo> peopleInfoList = items.toList(PeopleInfo.class);
                List<ZfryJbxx> zfryJbxxes = LoadData(peopleInfoList);
                count = count+peoList.size();
                zfryJbxxesList.addAll(zfryJbxxes);
//                iZfryJbxxService.saveBatch(zfryJbxxes,zfryJbxxes.size());
            }
            Map<Integer,ZfryJbxx> zfryjbxxmap = new HashMap<>();
            StringBuffer yhid = new StringBuffer();
            for (ZfryJbxx zfryJbxx:zfryJbxxesList) {
                yhid.append(zfryJbxx.getYhid()+",");
                zfryjbxxmap.put(zfryJbxx.getYhid(),zfryJbxx);
            }
            List<ZfryJbxx> relustList = new ArrayList<>();
//            int jscount = 0;
            for (Map.Entry<Integer,ZfryJbxx> entry:zfryjbxxmap.entrySet()) {
//                jscount ++;
                relustList.add(entry.getValue());
//                if(jscount % 1000 == 0){
//                    iZfryJbxxService.saveBatch(relustList,relustList.size());
//                    relustList = new ArrayList<>();
//                }
            }
            iZfryJbxxService.saveBatch(relustList);

            Console.log("获取执法人员信息---结束count:"+count);
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("获取执法人员信息保存成功yhid=="+yhid);
            iSysLogService.save(log);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public  List<ZfryJbxx> LoadData(List<PeopleInfo> peoList) {
        List<ZfryJbxx> zfryJbxxList = new ArrayList<>();
        for (PeopleInfo peopleInfo:peoList) {
            ZfryJbxx zfryJbxx = new ZfryJbxx();
            if(zfryJbxx == null || peopleInfo.getId()==null){
                continue;
            }
            zfryJbxx.setYhid(peopleInfo.getId());
            zfryJbxx.setYhm(peopleInfo.getUsername());
            zfryJbxx.setNc(peopleInfo.getUsername() );
            zfryJbxx.setSjh(peopleInfo.getPhone());
            zfryJbxx.setDlkl(peopleInfo.getPassword());
            if(peopleInfo.getSysOrgId()!=null){
                zfryJbxx.setSsjgid(peopleInfo.getSysOrgId().intValue());
            }
            if(peopleInfo.getSysPostId()!=null){
                zfryJbxx.setZwgwid(peopleInfo.getSysPostId().intValue());
            }
            zfryJbxx.setQyzt(peopleInfo.getStatus());
            zfryJbxx.setTx(peopleInfo.getIconUrl());
            zfryJbxx.setZfzh(peopleInfo.getLawNumber());
            zfryJbxx.setRylx(peopleInfo.getType());
            zfryJbxx.setGwjb(peopleInfo.getPostLevel());
            zfryJbxx.setZppc(peopleInfo.getHireTurn());
            zfryJbxx.setZwxm(peopleInfo.getChineseName());
            zfryJbxx.setXb(peopleInfo.getSex());
            zfryJbxx.setSfz(peopleInfo.getIdcard());
            zfryJbxx.setSfzzm(peopleInfo.getIdcardFront());
            zfryJbxx.setSfzbm(peopleInfo.getIdcardBack());
            zfryJbxx.setSfzyxq(peopleInfo.getIdcardValidity());
            zfryJbxx.setCsrq(peopleInfo.getBirthday());
            zfryJbxx.setHyzk(peopleInfo.getMarriage());
            zfryJbxx.setMz(peopleInfo.getNation());
            zfryJbxx.setZzmm(peopleInfo.getPoliticlawCategory());
            zfryJbxx.setZfml(peopleInfo.getJoinPartDate());
            zfryJbxx.setRdrq(peopleInfo.getJoinPartDate());
            zfryJbxx.setCjgzrq(peopleInfo.getJoinWorkDate());
            zfryJbxx.setCszfrq(peopleInfo.getJoinLawDate());
            zfryJbxx.setGl(peopleInfo.getWorkAge());
            zfryJbxx.setSftw(peopleInfo.getVeteran());
            zfryJbxx.setZc(peopleInfo.getProfessionalTitle());
            zfryJbxx.setRzqdw(peopleInfo.getBeforeCompany());
            zfryJbxx.setRzqzw(peopleInfo.getBeforePost());
            zfryJbxx.setRzqsbjnyf(peopleInfo.getBeforeInsuranceMonth());
            zfryJbxx.setHk(peopleInfo.getHousehold());
            zfryJbxx.setHjd(peopleInfo.getHouseholdPlace());
            zfryJbxx.setJg(peopleInfo.getNativePlace());
            zfryJbxx.setCdbh(peopleInfo.getArchiveNo());
            zfryJbxx.setZgxl(peopleInfo.getHighestDegree());
            zfryJbxx.setSwtzz(peopleInfo.getOrganization());
            zfryJbxx.setZfqy(peopleInfo.getLawArea());
            zfryJbxx.setTcxq(peopleInfo.getInterest());
            zfryJbxx.setBgzj(peopleInfo.getTelephone());
            zfryJbxx.setYxdz(peopleInfo.getEmail());
            zfryJbxx.setWxh(peopleInfo.getWechat());
            zfryJbxx.setZz(peopleInfo.getHomeAddress());
            zfryJbxx.setGzk(peopleInfo.getSalaryCard());
            zfryJbxx.setSthh(peopleInfo.getCallNoheight());
            zfryJbxx.setRzrq(peopleInfo.getJoinDate());
            zfryJbxx.setZzrq(peopleInfo.getFormalDate());
            zfryJbxx.setTzrq(peopleInfo.getStopDate());
            zfryJbxx.setLzrq(peopleInfo.getLeaveDate());
            zfryJbxx.setHtjzrq(peopleInfo.getExpireDate());
            zfryJbxx.setTxrq(peopleInfo.getRetireDate());
            zfryJbxx.setRyzt(peopleInfo.getPersonStatus());
            zfryJbxx.setQm(peopleInfo.getSignUrl());

            if(peopleInfo.getCreateTime()!=null){
                zfryJbxx.setCjsj(DateUtil.parse(peopleInfo.getCreateTime()));
            }

           if(peopleInfo.getUpdateTime()!=null){
               zfryJbxx.setGxjs(DateUtil.parse(peopleInfo.getUpdateTime()));
           }
            zfryJbxxList.add(zfryJbxx);
        }
        Console.log("获取执法人员信息---装载数据数："+zfryJbxxList.size());
        return zfryJbxxList;
    }
}
