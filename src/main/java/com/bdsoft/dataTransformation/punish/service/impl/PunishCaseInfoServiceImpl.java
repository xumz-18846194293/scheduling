package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcdxxx;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoMapper;
import com.bdsoft.dataTransformation.punish.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.PassageOfTimeUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 处罚案件信息表 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-06
 */
@Service
@DS("slave_1")
public class PunishCaseInfoServiceImpl extends ServiceImpl<PunishCaseInfoMapper, PunishCaseInfo> implements IPunishCaseInfoService {

    @Autowired
    private ZfxwLaxxbService zfxwLaxxbService;
    @Resource
    private PunishCaseInfoMapper punishCaseInfoMapper;
    @Autowired
    private ISysLogService iSysLogService;
    @Autowired
    private FrontService frontService;
    @Autowired
    private PassageOfTimeUtil passageOfTimeUtil;


    @Override
    public void setPunishCaseInfoData() {
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚案件立案信息");
        log.setInterfaceNameUrl("/punishCaseInfo/setPunishCaseInfoData");
        log.setStartTime(new Date());
        try {
            System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
            TimeInterval timer = DateUtil.timer();
            //获取上一次同步的最新时间
            String lastUpdateTime = punishCaseInfoMapper.getLastUpdateTime();
            if(StrUtil.isEmpty(lastUpdateTime)) {
                lastUpdateTime = "2024-01-01 00:00:00";
            } else {
                lastUpdateTime = lastUpdateTime.substring(0,lastUpdateTime.indexOf("."));
            }
            log.setType("服务器实时对接，上次数据更新时间：" + lastUpdateTime);
            String lastLcfUpdateTime = punishCaseInfoMapper.lastLcfUpdateTime();
            if(StrUtil.isNotEmpty(lastLcfUpdateTime)) {
                DateTime dateTime = DateUtil.parse(lastLcfUpdateTime,"yyyyMMddHHmmss");
                lastLcfUpdateTime = DateUtil.format(dateTime,"yyyy-MM-dd HH:mm:ss");
            } else {
                lastLcfUpdateTime = "2024-01-01 00:00:00";
            }
//            zfxwLaxxbService.setzfxwLaxxbData();
            List<Map> lcfRhData = zfxwLaxxbService.getLcfRhData(lastLcfUpdateTime);
            Console.log("lcfRhDate数据条数:"+lcfRhData.size());
            List<Map> wycRhData = zfxwLaxxbService.getWycRhData(lastUpdateTime);
            Console.log("wycRhData数据条数:"+wycRhData.size());
            List<Map> xxtRhData = zfxwLaxxbService.getXxtRhData(lastUpdateTime);
            Console.log("xxtRhData非质监数据条数:"+xxtRhData.size());
            List<Map> xxtRhZjData = zfxwLaxxbService.getXxtZjRhData(lastUpdateTime);
            Console.log("xxtRhData质监数据条数:"+xxtRhZjData.size());
            List<Map> gdRhData = zfxwLaxxbService.getGdRhData(lastUpdateTime);
            Console.log("gdRhData数据条数:"+gdRhData.size());
            lcfRhData.addAll(wycRhData);
            lcfRhData.addAll(xxtRhData);
            lcfRhData.addAll(xxtRhZjData);
            lcfRhData.addAll(gdRhData);
            Console.log("融合后数据条数:"+lcfRhData.size());
            List<PunishCaseInfo> punishCaseInfoList=new ArrayList<>();
            List<List<PunishCaseInfo>> lists=new ArrayList<>();
            int count=0;
//            Boolean result = true;
            for (Map map:lcfRhData) {
                count++;
                PunishCaseInfo punishCaseInfo = BeanUtil.fillBeanWithMap(map, new PunishCaseInfo(), false);
                punishCaseInfo.setWAREHOUSING_TIME(new DateTime());
                if(map.get("IS_LEGAL_REVIEW")!=null && !"null".equals(map.get("IS_LEGAL_REVIEW"))){
                    punishCaseInfo.setIS_LEGAL_REVIEW(String.valueOf(map.get("IS_LEGAL_REVIEW")));
                }else{
                    punishCaseInfo.setIS_LEGAL_REVIEW("0");
                }
                punishCaseInfoList.add(punishCaseInfo);
                if (punishCaseInfoList.size() == 10000) {
                    lists.add(punishCaseInfoList);
                    punishCaseInfoList = new ArrayList<PunishCaseInfo>();
                    Console.log("——导入立案信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == lcfRhData.size()) {
                    lists.add(punishCaseInfoList);
                    Console.log("——导入立案信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
//                System.out.println(punishCaseInfo);
//                   result = iPunishCaseInfoService.saveOrUpdate(punishCaseInfo);

            }
            Console.log("——导入立案信息——准备入库数据量" + count);

//            punishCaseInfoMapper.deletePunishCaseInfoData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<PunishCaseInfo> list : lists) {
                if (result) {
                    result = this.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入立案信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入立案信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                System.out.println("接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
//
        }catch (Exception e){
            log.setContent("导入失败"+e.getMessage()+e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        }finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }

    @Override
    public void setPunishCaseInfoDataWithDate(String startDate, String endDate) {
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚案件立案信息");
        log.setInterfaceNameUrl("/punishCaseInfo/setPunishCaseInfoData");
        log.setType("服务器实时对接-手动");
        log.setStartTime(new Date());
        try {
            System.out.println("接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
            TimeInterval timer = DateUtil.timer();
//            zfxwLaxxbService.setzfxwLaxxbData();
            List<Map> lcfRhData = zfxwLaxxbService.getLcfRhDataWithDate(startDate,endDate);
            Console.log("------数据汇聚-punishCaseInfo--------lcfRhDate数据条数:"+lcfRhData.size());
            List<Map> wycRhData = zfxwLaxxbService.getWycRhDataWithDate(startDate,endDate);
            Console.log("------数据汇聚-punishCaseInfo--------wycRhData数据条数:"+wycRhData.size());
            List<Map> xxtRhData = zfxwLaxxbService.getXxtRhDataWithDate(startDate,endDate);
            Console.log("------数据汇聚-punishCaseInfo--------xxtRhData非质监数据条数============ZFXW_LAXX:"+xxtRhData.size());
            List<Map> xxtRhZjData = zfxwLaxxbService.getXxtZjRhDataWithDate(startDate,endDate);
            Console.log("------数据汇聚-punishCaseInfo--------xxtRhData质监数据条数:"+xxtRhData.size());
            List<Map> gdRhData = zfxwLaxxbService.getGdRhData();
            Console.log("------数据汇聚-punishCaseInfo--------gdRhData数据条数:"+gdRhData.size());
            lcfRhData.addAll(wycRhData);
            lcfRhData.addAll(xxtRhData);
            lcfRhData.addAll(xxtRhZjData);
            lcfRhData.addAll(gdRhData);
            Console.log("------数据汇聚-punishCaseInfo--------融合后数据条数:"+lcfRhData.size());
            List<PunishCaseInfo> punishCaseInfoList=new ArrayList<>();
            List<List<PunishCaseInfo>> lists=new ArrayList<>();
            int count=0;
//            Boolean result = true;
            for (Map map:lcfRhData) {
                count++;
                PunishCaseInfo punishCaseInfo = BeanUtil.fillBeanWithMap(map, new PunishCaseInfo(), false);
                if(map.get("IS_LEGAL_REVIEW")!=null && !"null".equals(map.get("IS_LEGAL_REVIEW"))){
                    punishCaseInfo.setIS_LEGAL_REVIEW(String.valueOf(map.get("IS_LEGAL_REVIEW")));
                }else{
                    punishCaseInfo.setIS_LEGAL_REVIEW("0");
                }
                punishCaseInfo.setWAREHOUSING_TIME(new DateTime());
                punishCaseInfoList.add(punishCaseInfo);
                if (punishCaseInfoList.size() == 10000) {
                    lists.add(punishCaseInfoList);
                    punishCaseInfoList = new ArrayList<PunishCaseInfo>();
                    Console.log("------数据汇聚-punishCaseInfo--------——导入立案信息——遍历数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == lcfRhData.size()) {
                    lists.add(punishCaseInfoList);
                    Console.log("------数据汇聚-punishCaseInfo--------——导入立案信息—，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
//                System.out.println(punishCaseInfo);
//                   result = iPunishCaseInfoService.saveOrUpdate(punishCaseInfo);

            }
            Console.log("------数据汇聚-punishCaseInfo--------——导入立案信息——准备入库数据量" + count);

//            punishCaseInfoMapper.deletePunishCaseInfoData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<PunishCaseInfo> list : lists) {
                if (result) {
                    result = this.saveOrUpdateBatch(list, list.size());
                    Console.log("------数据汇聚-punishCaseInfo--------——导入立案信息——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("------数据汇聚-punishCaseInfo--------——导入立案信息——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                System.out.println("接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("------数据汇聚-punishCaseInfo--------导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
//
        }catch (Exception e){
            log.setContent("导入失败"+e.getMessage()+e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        }finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }

    @Override
    public String getLastUpdateTime() {
        return punishCaseInfoMapper.getLastUpdateTime();
    }

    //对比处罚前置机与分析研判库数据量，对不上跑下当天数据
    @Override
    public void contrastPunsihInfo() {
        SysLog log=new SysLog();
        log.setInterfaceName("对比处罚前置机与分析研判库数据量");
        log.setInterfaceNameUrl("/punishCaseInfo/contrastPunsihInfo");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            log.setCode(ResultEnum.SUCCESS.getCode());
            String Date = passageOfTimeUtil.passageOfTimeSix();
            String startDate= Date+" 00:00:00";
            String endDate= Date+" 23:59:59";
            int qzjSize = frontService.contrastPunsihInfo(startDate,endDate);
            int fxypSize = zfxwLaxxbService.contrastPunsihInfo(startDate,endDate);
            Console.log("前置机数据条数===="+qzjSize);
            Console.log("分析研判数据条数===="+fxypSize);
            log.setContent("前置机数据条数="+qzjSize+"分析研判数据条数="+fxypSize);
            if (qzjSize!=fxypSize){
                zfxwLaxxbService.setzfxwLaxxbDataWithDate(startDate, endDate);
                setPunishCaseInfoDataWithDate(startDate,endDate);
            }
            iSysLogService.save(log);
        }catch (Exception e){
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("程序异常:" + e.getMessage());
            iSysLogService.save(log);
        }
          }


    public static void main(String[] args) {
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetDay(date, -1);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd");
        String startDate= Date+" 00:00:00";
        String endDate= Date+" 23:59:59";
        System.out.println(startDate);
        System.out.println(endDate);
    }

}
