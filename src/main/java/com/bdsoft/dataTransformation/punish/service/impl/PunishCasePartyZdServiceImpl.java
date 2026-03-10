package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoZdMapper;
import com.bdsoft.dataTransformation.punish.mapper.PunishCasePartyMapper;
import com.bdsoft.dataTransformation.punish.mapper.PunishCasePartyZdMapper;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyZdService;
import com.bdsoft.dataTransformation.punish.service.IZfxwDsrxxbService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/*
 * @description:入库处罚信息——当事人信息到（GXZFZD）模式下
 * @author: lyc
 * @date: 2022/12/29 9:24
 * @param:
 * @return:
 **/
@Service
@DS("slave_5")
public class PunishCasePartyZdServiceImpl extends ServiceImpl<PunishCasePartyMapper, PunishCaseParty> implements IPunishCasePartyZdService {

    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private IPunishCasePartyZdService iPunishCasePartyZdService;
    @Autowired
    private IZfxwDsrxxbService iZfxwDsrxxbService;
    @Resource
    private PunishCasePartyZdMapper punishCasePartyZdMapper;
    @Resource
    private PunishCasePartyMapper punishCasePartyMapper;

    @Override
    public void SetPunishCasePartyZd() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚信息-当事人数据到GXZFZD");
        log.setInterfaceNameUrl("/punishCaseParty/SetPunishCasePartyZd");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
//        iZfxwDsrxxbService.setZfxwDsrxxbData();
        String lastUpTime = punishCasePartyMapper.getLastUpdateTime();
        log.setType("服务器实时对接，上次数据更新时间：" + lastUpTime);
        if(StrUtil.isEmpty(lastUpTime)) {
            lastUpTime = "2024-01-01 00:00:00";
        }
        List<PunishCaseParty> punishCasePartyData =iZfxwDsrxxbService.getPunishCasePartyData(lastUpTime);
        List< List<PunishCaseParty>>lists=new ArrayList<>();
        List<PunishCaseParty> punishCasePartyList=new ArrayList<>();
        int count = 0;
        for (PunishCaseParty punishCaseParty:punishCasePartyData) {
            count++;
            punishCasePartyList.add(punishCaseParty);
            if (punishCasePartyList.size() == 10000) {
                lists.add(punishCasePartyList);
                punishCasePartyList = new ArrayList<PunishCaseParty>();
                Console.log("——导入处罚案件当事人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == punishCasePartyData.size()) {
                lists.add(punishCasePartyList);
                Console.log("——导入处罚案件当事人信息到GXZFZD—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入处罚案件当事人信息到GXZFZD——准备入库数据量" + count);
        //删除表数据
//        punishCasePartyZdMapper.deletePunishCasePartyZd();
        //保存或更新到数据库
        Boolean result = true;
        for ( List<PunishCaseParty> list : lists) {
            if (result) {
                result = iPunishCasePartyZdService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入处罚案件当事人信息到GXZFZD——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入处罚案件当事人信息到GXZFZD——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
        } else {
            Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }
        log.setEndTime(new Date());
        log.setCreateTime(new Date());
        iSysLogService.save(log);
    }

    @Override
    public List<Map> getTest() {
        return punishCasePartyZdMapper.getTest();
    }


}