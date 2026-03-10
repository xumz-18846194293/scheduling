package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoMapper;
import com.bdsoft.dataTransformation.punish.mapper.PunishCaseInfoZdMapper;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoService;
import com.bdsoft.dataTransformation.punish.service.IPunishCaseInfoZdService;
import com.bdsoft.dataTransformation.punish.service.ZfxwLaxxbService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@DS("slave_5")
public class PunishCaseInfoServiceZdImpl extends ServiceImpl<PunishCaseInfoZdMapper, PunishCaseInfo> implements IPunishCaseInfoZdService {
    @Autowired
    private ZfxwLaxxbService zfxwLaxxbService;
    @Resource
    private PunishCaseInfoZdMapper punishCaseInfoZdMapper;
    @Autowired
    private ISysLogService iSysLogService;
    @Autowired
    private IPunishCaseInfoZdService iPunishCaseInfoZdService;

    @Override
    public void setPunishCaseInfoZdData() {
        SysLog log = new SysLog();
        log.setInterfaceName("导入处罚案件立案信息到gxzfzd");
        log.setInterfaceNameUrl("/punishCaseInfo/setPunishCaseInfoData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            System.out.println("接口开始时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
            TimeInterval timer = DateUtil.timer();
//            zfxwLaxxbService.setzfxwLaxxbData();
            List<Map> lcfRhData = zfxwLaxxbService.getLcfRhData();
            Console.log("lcfRhDate数据条数:" + lcfRhData.size());
            List<Map> wycRhData = zfxwLaxxbService.getWycRhData();
            Console.log("wycRhData数据条数:" + wycRhData.size());
            List<Map> xxtRhData = zfxwLaxxbService.getXxtRhData();
            Console.log("xxtRhData非质监数据条数:" + xxtRhData.size());
            List<Map> xxtRhZjData = zfxwLaxxbService.getXxtZjRhData();
            Console.log("xxtRhData质监数据条数:" + xxtRhZjData.size());
            List<Map> gdRhData = zfxwLaxxbService.getGdRhData();
            Console.log("gdRhData数据条数:" + gdRhData.size());
            lcfRhData.addAll(wycRhData);
            lcfRhData.addAll(xxtRhData);
            lcfRhData.addAll(xxtRhZjData);
            lcfRhData.addAll(gdRhData);
            Console.log("融合后数据条数:" + lcfRhData.size());
            List<PunishCaseInfo> punishCaseInfoList = new ArrayList<>();
            List<List<PunishCaseInfo>> lists = new ArrayList<>();
            int count = 0;
            for (Map map : lcfRhData) {
                count++;
                PunishCaseInfo punishCaseInfo = BeanUtil.fillBeanWithMap(map, new PunishCaseInfo(), false);
                punishCaseInfoList.add(punishCaseInfo);
                punishCaseInfo.setWAREHOUSING_TIME(new DateTime());
                if (punishCaseInfoList.size() == 10000) {
                    lists.add(punishCaseInfoList);
                    punishCaseInfoList = new ArrayList<PunishCaseInfo>();
                    Console.log("——导入立案信息GXZFZD——遍历数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == lcfRhData.size()) {
                    lists.add(punishCaseInfoList);
                    Console.log("——导入立案信息GXZFZD—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入立案信息GXZFZD——准备入库数据量" + count);

//            punishCaseInfoMapper.deletePunishCaseInfoData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<PunishCaseInfo> list : lists) {
                // 过滤掉case_id为空的数据
                list = list.stream().filter(x -> StringUtils.isNotBlank(x.getCase_num())).collect(Collectors.toList());
                if (result) {
                    result = iPunishCaseInfoZdService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入立案信息GXZFZD——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入立案信息GXZFZD——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                System.out.println("接口结束时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
//
        } catch (Exception e) {
            log.setContent("导入失败" + e.getMessage() + e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        } finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }

    @Override
    public void setPunishCaseInfoZdDataWithDate(String startDate, String endDate) {
        SysLog log = new SysLog();
        log.setInterfaceName("指定时间段导入处罚案件立案信息到gxzfzd");
        log.setInterfaceNameUrl("/punishCaseInfo/setPunishCaseInfoZdDataWithDate");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            TimeInterval timer = DateUtil.timer();
            List<Map> lcfRhData = zfxwLaxxbService.getLcfRhDataWithDate(startDate, endDate);
            Console.log("lcfRhDate数据条数:" + lcfRhData.size());
            List<Map> wycRhData = zfxwLaxxbService.getWycRhDataWithDate(startDate, endDate);
            Console.log("wycRhData数据条数:" + wycRhData.size());
            List<Map> xxtRhData = zfxwLaxxbService.getXxtRhDataWithDate(startDate, endDate);
            Console.log("xxtRhData非质监数据条数:" + xxtRhData.size());
            List<Map> xxtRhZjData = zfxwLaxxbService.getXxtZjRhDataWithDate(startDate, endDate);
            Console.log("xxtRhData质监数据条数:" + xxtRhZjData.size());
            List<Map> gdRhData = zfxwLaxxbService.getGdRhData();
            Console.log("gdRhData数据条数:" + gdRhData.size());
            lcfRhData.addAll(wycRhData);
            lcfRhData.addAll(xxtRhData);
            lcfRhData.addAll(xxtRhZjData);
            lcfRhData.addAll(gdRhData);
            Console.log("融合后数据条数:" + lcfRhData.size());
            List<PunishCaseInfo> punishCaseInfoList = new ArrayList<>();
            List<List<PunishCaseInfo>> lists = new ArrayList<>();
            int count = 0;
            for (Map map : lcfRhData) {
                count++;
                PunishCaseInfo punishCaseInfo = BeanUtil.fillBeanWithMap(map, new PunishCaseInfo(), false);
                punishCaseInfoList.add(punishCaseInfo);
                punishCaseInfo.setWAREHOUSING_TIME(new DateTime());
                if (punishCaseInfoList.size() == 10000) {
                    lists.add(punishCaseInfoList);
                    punishCaseInfoList = new ArrayList<PunishCaseInfo>();
                    Console.log("——导入立案信息GXZFZD——遍历数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == lcfRhData.size()) {
                    lists.add(punishCaseInfoList);
                    Console.log("——导入立案信息GXZFZD—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入立案信息GXZFZD——准备入库数据量" + count);

//            punishCaseInfoMapper.deletePunishCaseInfoData();
            //保存或更新到数据库
            Boolean result = true;
            for (List<PunishCaseInfo> list : lists) {
                list = list.stream().filter(x -> StringUtils.isNotBlank(x.getCase_num())).collect(Collectors.toList());
                if (result) {
                    result = iPunishCaseInfoZdService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入立案信息GXZFZD——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入立案信息GXZFZD——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                System.out.println("接口结束时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
        } catch (Exception e) {
            log.setContent("指定时间段导入失败" + e.getMessage() + e);
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
            e.printStackTrace();
        } finally {
            log.setEndTime(new Date());
            log.setCreateTime(new Date());
            iSysLogService.save(log);
        }
    }
}
