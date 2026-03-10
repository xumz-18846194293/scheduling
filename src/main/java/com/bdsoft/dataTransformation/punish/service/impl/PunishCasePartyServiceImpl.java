package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.mapper.PunishCasePartyMapper;
import com.bdsoft.dataTransformation.punish.model.PunishCasePartyModel;
import com.bdsoft.dataTransformation.punish.service.DsrDataService;
import com.bdsoft.dataTransformation.punish.service.HjCfjczkspService;
import com.bdsoft.dataTransformation.punish.service.IPunishCasePartyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.service.IZfxwDsrxxbService;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingPeople;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-17
 */
@Service
@DS("slave_1")
public class PunishCasePartyServiceImpl extends ServiceImpl<PunishCasePartyMapper, PunishCaseParty> implements IPunishCasePartyService {

    @Resource
    private PunishCasePartyMapper punishCasePartyMapper;
    @Autowired
    public ISysLogService iSysLogService;
    @Autowired
    private IPunishCasePartyService iPunishCasePartyService;
    @Autowired
    private IZfxwDsrxxbService iZfxwDsrxxbService;
    @Autowired
    private SfjService sfjService;

    @Override
    public void SetPunishCaseParty() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚信息-当事人数据");
        log.setInterfaceNameUrl("/punishCaseParty/SetPunishCaseParty");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
//        iZfxwDsrxxbService.setZfxwDsrxxbData();
        System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
        String lastUpTime = punishCasePartyMapper.getLastUpdateTime();
        log.setType("服务器实时对接，上次数据更新时间：" + lastUpTime);
        if(StrUtil.isEmpty(lastUpTime)) {
            lastUpTime = "2024-01-01 00:00:00";
        }
        List<PunishCaseParty> punishCasePartyData =iZfxwDsrxxbService.getPunishCasePartyData(lastUpTime);
        System.out.println("punishCasePartyData数据量："+punishCasePartyData.size());
        List< List<PunishCaseParty>>lists=new ArrayList<>();
        List<PunishCaseParty> punishCasePartyList=new ArrayList<>();
        int count = 0;
        for (PunishCaseParty punishCaseParty:punishCasePartyData) {
            count++;
            punishCasePartyList.add(punishCaseParty);
            if (punishCasePartyList.size() == 10000) {
                lists.add(punishCasePartyList);
                punishCasePartyList = new ArrayList<PunishCaseParty>();                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == punishCasePartyData.size()) {
                lists.add(punishCasePartyList);
                Console.log("——导入处罚案件当事人信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入处罚案件当事人信息——准备入库数据量" + count);
//        this.deletePunishCaseParty();
        //保存或更新到数据库
        Boolean result = true;
        for ( List<PunishCaseParty> list : lists) {
            if (result) {
                result = iPunishCasePartyService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入处罚案件当事人信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入处罚案件当事人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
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
    public void deletePunishCaseParty() {
        punishCasePartyMapper.deletePunishCaseParty();
    }

    //入库司法局处罚当事人信息
    @Override
    public void setSfjDsrxx() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚信息-司法局当事人数据");
        log.setInterfaceNameUrl("/punishCaseParty/setSfjDsrxx");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            //查询司法局一般案件,简易案件当事人数据
           List<PunishCaseParty> DsrDate= sfjService.getSfjDsrxx();

            Boolean result = true;
                if (result) {
                    result = iPunishCasePartyService.saveOrUpdateBatch(DsrDate);
                    Console.log("——导入司法局当事人数据——已导入数据" + DsrDate.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            if (result) {
                Console.log("——导入司法局当事人数据——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(DsrDate.size());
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
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void SetPunishCasePartyWithDate(String startDate, String endDate) {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚信息-当事人数据");
        log.setInterfaceNameUrl("/punishCaseParty/SetPunishCasePartyWithDate");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
//        iZfxwDsrxxbService.setZfxwDsrxxbData();
        System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
        List<PunishCaseParty> punishCasePartyData =iZfxwDsrxxbService.getPunishCasePartyDataWithDate(startDate, endDate);
        System.out.println("punishCasePartyData数据量："+punishCasePartyData.size());
        List< List<PunishCaseParty>>lists=new ArrayList<>();
        List<PunishCaseParty> punishCasePartyList=new ArrayList<>();
        int count = 0;
        for (PunishCaseParty punishCaseParty:punishCasePartyData) {
            count++;
            punishCasePartyList.add(punishCaseParty);
            if (punishCasePartyList.size() == 10000) {
                lists.add(punishCasePartyList);
                punishCasePartyList = new ArrayList<PunishCaseParty>();                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == punishCasePartyData.size()) {
                lists.add(punishCasePartyList);
                Console.log("——导入处罚案件当事人信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入处罚案件当事人信息——准备入库数据量" + count);
//        this.deletePunishCaseParty();
        //保存或更新到数据库
        Boolean result = true;
        for ( List<PunishCaseParty> list : lists) {
            if (result) {
                result = iPunishCasePartyService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入处罚案件当事人信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入处罚案件当事人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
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
}
