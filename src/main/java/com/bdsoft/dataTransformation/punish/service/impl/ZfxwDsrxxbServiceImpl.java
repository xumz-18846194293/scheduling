package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.mapper.FrontMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.entity.ZfxwDsrxxb;
import com.bdsoft.dataTransformation.punish.mapper.ZfxwDsrxxbMapper;
import com.bdsoft.dataTransformation.punish.service.DsrDataService;
import com.bdsoft.dataTransformation.punish.service.HjCfjczkspService;
import com.bdsoft.dataTransformation.punish.service.IZfxwDsrxxbService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.PassageOfTimeUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
 * @since 2022-12-24
 */
@Service
@DS("slave_1")
public class ZfxwDsrxxbServiceImpl extends ServiceImpl<ZfxwDsrxxbMapper, ZfxwDsrxxb> implements IZfxwDsrxxbService {
    @Autowired
    private HjCfjczkspService hjCfjczkspService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IZfxwDsrxxbService iZfxwDsrxxbService;

    @Autowired
    private DsrDataService dsrDataService;
    @Resource
    private ZfxwDsrxxbMapper zfxwDsrxxbMapper;

    @Resource
    PassageOfTimeUtil passageOfTimeUtil;

    @Resource
    private FrontService frontService;

    //时间偏移
    @Value("${passageOfTime}")
    private Integer minute;
    @Override
    public void setZfxwDsrxxbData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库当事人信息到中间表");
        log.setInterfaceNameUrl("/zfxwDsrxxb/setZfxwDsrxxbData");
        log.setStartTime(new Date());
        TimeInterval timer = DateUtil.timer();
        System.out.println("新增zfxwDsrxxb接口开始时间"+new Date());
        String lastUpTime = zfxwDsrxxbMapper.getLastUpdateTime();
//        List<Map> dsr = dsrDataService.getDsr();
//        System.out.println("当事人数据条数："+dsr.size());
        List<Map> hjCfjczksp = hjCfjczkspService.getHjCfjczksp(lastUpTime);
//        dsr.addAll(hjCfjczksp);
//        List<Map> fuseList = dsr.stream().distinct().collect(Collectors.toList());
        List< List<ZfxwDsrxxb>>lists=new ArrayList<>();
//        HBlist.add(dsr);
        List<ZfxwDsrxxb> zfxwDsrxxbList=new ArrayList<>();
        int count = 0;
        for (Map map:hjCfjczksp) {
            count++;
            ZfxwDsrxxb zfxwDsrxxb = BeanUtil.fillBeanWithMap(map, new ZfxwDsrxxb(), false);
//            PunishCaseParty punishCaseParty=new PunishCaseParty();
//            BeanUtils.copyProperties(punishCasePartyModel,punishCaseParty);
            zfxwDsrxxb.setAJID(map.get("AJID").toString());
            if (!StrUtil.isBlankIfStr(map.get("CLSYRXZBM"))){
                zfxwDsrxxb.setCLSYRXZBM(map.get("CLSYRXZBM").toString());
            }
            zfxwDsrxxbList.add(zfxwDsrxxb);
            if (zfxwDsrxxbList.size() == 10000) {
                lists.add(zfxwDsrxxbList);
                zfxwDsrxxbList = new ArrayList<ZfxwDsrxxb>();                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == hjCfjczksp.size()) {
                lists.add(zfxwDsrxxbList);
                Console.log("——导入处罚案件当事人信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入处罚案件当事人信息——准备入库数据量" + count);
//        this.delZfxwDsrxxbData();
        //保存或更新到数据库
        Boolean result = true;
        for ( List<ZfxwDsrxxb> list : lists) {
            if (result) {
                result = iZfxwDsrxxbService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入处罚案件当事人信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入处罚案件当事人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            System.out.println("新增zfxwDsrxxb接口结束时间"+new Date());
        } else {
            Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            System.out.println("新增zfxwDsrxxb接口结束时间"+new Date());
        }
        log.setEndTime(new Date());
        log.setCreateTime(new Date());
        iSysLogService.save(log);
    }

    @Override
    public void delZfxwDsrxxbData() {
        zfxwDsrxxbMapper.delZfxwDsrxxbData();
    }

    @Override
    public List<PunishCaseParty> getPunishCasePartyData(String lastUpTime) {
//        Date date=new Date();
//        Date Date = DateUtil.offsetMinute(date, -20);
//        return zfxwDsrxxbMapper.getPunishCasePartyData(DateUtil.format(Date, "yyyy-MM-dd HH:mm:ss"));
        return zfxwDsrxxbMapper.getPunishCasePartyData(lastUpTime);
//        return zfxwDsrxxbMapper.getPunishCasePartyData("2024-01-04 00:00:00");
    }

    @Override
    public List<PunishCaseParty> getPunishCasePartyDataWithDate(String startDate, String endDate) {
        return zfxwDsrxxbMapper.getPunishCasePartyDataWithDate(startDate + "00:00:00", endDate + "00:00:00");
    }

    @Override
    public void setZfxwDsrxxbDataWithDate(String startDate, String endDate) {
        SysLog log = new SysLog();
        TimeInterval timer = DateUtil.timer();
        System.out.println("新增zfxwDsrxxb接口开始时间"+new Date());

//        List<Map> dsr = dsrDataService.getDsr();
//        System.out.println("当事人数据条数："+dsr.size());
        List<Map> hjCfjczksp = hjCfjczkspService.getHjCfjczkspWithDate(startDate, endDate);
//        dsr.addAll(hjCfjczksp);
//        List<Map> fuseList = dsr.stream().distinct().collect(Collectors.toList());
        List< List<ZfxwDsrxxb>>lists=new ArrayList<>();
//        HBlist.add(dsr);
        List<ZfxwDsrxxb> zfxwDsrxxbList=new ArrayList<>();
        int count = 0;
        for (Map map:hjCfjczksp) {
            count++;
            ZfxwDsrxxb zfxwDsrxxb = BeanUtil.fillBeanWithMap(map, new ZfxwDsrxxb(), false);
//            PunishCaseParty punishCaseParty=new PunishCaseParty();
//            BeanUtils.copyProperties(punishCasePartyModel,punishCaseParty);
            zfxwDsrxxb.setAJID(map.get("AJID").toString());
            if (!StrUtil.isBlankIfStr(map.get("CLSYRXZBM"))){
                zfxwDsrxxb.setCLSYRXZBM(map.get("CLSYRXZBM").toString());
            }
            zfxwDsrxxbList.add(zfxwDsrxxb);
            if (zfxwDsrxxbList.size() == 10000) {
                lists.add(zfxwDsrxxbList);
                zfxwDsrxxbList = new ArrayList<ZfxwDsrxxb>();                    Console.log("——导入网约车驾驶人信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            } else if (count == hjCfjczksp.size()) {
                lists.add(zfxwDsrxxbList);
                Console.log("——导入处罚案件当事人信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        Console.log("——导入处罚案件当事人信息——准备入库数据量" + count);
//        this.delZfxwDsrxxbData();
        //保存或更新到数据库
        Boolean result = true;
        for ( List<ZfxwDsrxxb> list : lists) {
            if (result) {
                result = iZfxwDsrxxbService.saveOrUpdateBatch(list, list.size());
                Console.log("——导入处罚案件当事人信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
        }
        if (result) {
            Console.log("——导入处罚案件当事人信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入成功");
            log.setDataCount(count);
            log.setCode(ResultEnum.SUCCESS.getCode());
            System.out.println("新增zfxwDsrxxb接口结束时间"+new Date());
        } else {
            Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            log.setContent("导入失败");
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            System.out.println("新增zfxwDsrxxb接口结束时间"+new Date());
        }
        log.setEndTime(new Date());
        log.setCreateTime(new Date());
    }

}
