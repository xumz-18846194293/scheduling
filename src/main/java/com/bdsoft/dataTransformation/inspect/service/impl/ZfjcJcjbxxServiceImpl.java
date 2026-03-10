package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.document.entity.ZfwsJabg;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcgkxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjlxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmblxQt;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcjbxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.ITreenodeService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.service.IZfxwLaxxbService;
import com.bdsoft.dataTransformation.punish.service.ZfxwLaxxbService;
import com.bdsoft.hbase.util.StringUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.PassageOfTimeUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Service
@DS("slave_1")
public class ZfjcJcjbxxServiceImpl extends ServiceImpl<ZfjcJcjbxxMapper, ZfjcJcjbxx> implements IZfjcJcjbxxService {

    @Autowired
    private FrontService frontService;
    @Resource
    private ZfjcJcjbxxMapper zfjcJcjbxxMapper;
    @Autowired
    private IZfjcJcjbxxService iZfjcJcjbxxService;
    @Autowired
    private ISysLogService iSysLogService;
    @Autowired
    private ITreenodeService iTreenodeService;
    @Autowired
    private ZfxwLaxxbService zfxwLaxxbService;
    @Autowired
    private SfjService sfjService;

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;

    //时间便宜
    @Value("${passageOfTime}")
    private Integer minute;
    //检查处罚案件信息
    @Override
    public List<Map> getJccfajData() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
//        String Date = DateUtil.format(dateTime, "yyyyMMddHHmmss");
        return zfjcJcjbxxMapper.getJccfajData(passageOfTimeUtil.passageOfTimeTwo(minute));
//        return zfjcJcjbxxMapper.getJccfajData("20230901000000");
    }

    @Override
    public void setZfjcJcjbxxData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库检查基本信息到分析研判模式数据库下");
        log.setInterfaceNameUrl("/zfjcJcjbxx/setZfjcJcjbxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {

            System.out.println("入库检查基本信息到分析研判模式数据库下接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
            TimeInterval timer = DateUtil.timer();
//            zfxwLaxxbService.setzfxwLaxxbData();
            List<Map> jcdData =new ArrayList<>();
            //获取上一次同步的最新时间
            String lastUpdateTime = zfjcJcjbxxMapper.getLastUpdateTime();
            if(StrUtil.isEmpty(lastUpdateTime)) {
                lastUpdateTime = "2024-01-10 00:00:00";
            }
            log.setType("服务器实时对接，上次数据更新时间：" + lastUpdateTime);
            try {
               jcdData = frontService.getJcdData(lastUpdateTime);
            }catch (Exception e){
                jcdData = frontService.getJcdData(lastUpdateTime);
            }
            System.out.println("检查单数据条数="+jcdData.size());
            List<Map> jccfajData = iZfjcJcjbxxService.getJccfajData();
            System.out.println("检查的处罚案件条数="+jccfajData.size());
            List<Map>  TreenodeData=iTreenodeService.getTreenodeData();
            List<ZfjcJcmblxQt> mbList = frontService.getZfjcJcmblxQtData();
            String qtlxbm = "";
            for (Map map:jcdData) {
                if (!StrUtil.isBlankIfStr(map.get("NEW_ZMC1"))){
                    if (map.get("NEW_ZMC1").equals("1组")) {
                        map.put("NEW_ZMC","一组");
                    }else if (map.get("NEW_ZMC1").equals("2组")) {
                        map.put("NEW_ZMC","二组");
                    }else if (map.get("NEW_ZMC1").equals("3组")) {
                        map.put("NEW_ZMC","三组");
                    }else if (map.get("NEW_ZMC1").equals("4组")) {
                        map.put("NEW_ZMC","四组");
                    }else if (map.get("NEW_ZMC1").equals("5组")) {
                        map.put("NEW_ZMC","五组");
                    }else if (map.get("NEW_ZMC1").equals("6组")) {
                        map.put("NEW_ZMC","六组");
                    }else if (map.get("NEW_ZMC1").equals("7组")) {
                        map.put("NEW_ZMC","七组");
                    }else if (map.get("NEW_ZMC1").equals("8组")) {
                        map.put("NEW_ZMC","八组");
                    }else  {
                        map.put("NEW_ZMC",null);
                    }
                }
//                for (Map teenodeMap:TreenodeData) {
//                    if (!StrUtil.isBlankIfStr(map.get("DDID")) && !StrUtil.isBlankIfStr(teenodeMap.get("nodeid")) && !StrUtil.isBlankIfStr(map.get("FDID")) && !StrUtil.isBlankIfStr(teenodeMap.get("nodename"))){
//                        if (map.get("DDID").equals(teenodeMap.get("nodeid")) && map.get("FDID").equals(teenodeMap.get("nodename"))){
//                            map.putAll(teenodeMap);
//                        }
//                    }
//                }
                for (Map teenodeMap:TreenodeData) {
                    if (!StrUtil.isBlankIfStr(map.get("DDID"))){
                        if (map.get("DDID").equals(teenodeMap.get("nodeid"))){
                            map.put("DDMC", teenodeMap.get("nodename"));
                        }
                    }
                    if (!StrUtil.isBlankIfStr(map.get("FDID"))){
                        if (map.get("FDID").equals(teenodeMap.get("nodeid"))){
                            map.put("FDMC", teenodeMap.get("nodename"));
                        }
                    }
                }
                // 自定义检查单-公交行业下
                qtlxbm = map.get("QTLXBM") == null ? "" : map.get("QTLXBM").toString();
                if (mbList != null && mbList.size() > 0) {
                    for (ZfjcJcmblxQt mb : mbList) {
                        if (qtlxbm.equals(mb.getId())) {
                            map.put("QTLX", mb.getCustomName());
                            if ("线路、站点".equals(mb.getCustomName())) {
                                map.put("HYBM", "XLZD");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("场站".equals(mb.getCustomName())) {
                                map.put("HYBM", "CZ");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("车辆".equals(mb.getCustomName())) {
                                map.put("HYBM", "CL");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨秩检".equals(mb.getCustomName())) {
                                map.put("HYBM", "01");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨保检".equals(mb.getCustomName())) {
                                map.put("HYBM", "02");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨巡检".equals(mb.getCustomName())) {
                                map.put("HYBM", "05");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨安检".equals(mb.getCustomName())) {
                                map.put("HYBM", "04");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨站检".equals(mb.getCustomName())) {
                                map.put("HYBM", "03");
                                map.put("HY", mb.getCustomName());
                                break;
                            }
                        }
                    }
                }
            }
            jcdData.addAll(jccfajData);
            System.out.println("融合后数据条数:"+jcdData.size());
            List<Map> fuseList = jcdData.stream().distinct().collect(Collectors.toList());
            List<ZfjcJcjbxx> zfjcJcgkxxList=new ArrayList<>();
            List<List<ZfjcJcjbxx>> lists=new ArrayList<>();

            int count = 0;
            Boolean result = true;
            for (Map map:fuseList) {
                count++;
                if (map.get("jczgfqrq")!=null &&  "".equals(map.get("jczgfqrq").toString())){
                    Date date = DateUtil.parse(map.get("jczgfqrq").toString());
                    map.put("jczgfqrq",date);
                }else{
                    map.put("jczgfqrq",null);
                }
                ZfjcJcjbxx zfjcJcjbxx = null;
                try {
                    zfjcJcjbxx = BeanUtil.mapToBean(map,  ZfjcJcjbxx.class, false,null);
                }catch (Exception e){
//                    Console.log("日期转换出错："+e.getMessage());
//                    Console.log("数据map是："+map.toString());
                    map.remove("jczgfqrq");
                    zfjcJcjbxx = BeanUtil.mapToBean(map,  ZfjcJcjbxx.class, false,null);
                }

                zfjcJcjbxx.setWAREHOUSING_TIME(new DateTime());
                zfjcJcgkxxList.add(zfjcJcjbxx);
                if (zfjcJcgkxxList.size() == 10000) {
                    lists.add(zfjcJcgkxxList);
                    zfjcJcgkxxList = new ArrayList<ZfjcJcjbxx>();
                    Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——遍历数据数量，复制对象：" + fuseList.size() + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfjcJcgkxxList);
                    Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS—，复制对象：" + fuseList.size() + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
//                result = iZfjcJcjbxxService.saveOrUpdate(zfjcJcjbxx);
            }
            for (List<ZfjcJcjbxx> list : lists) {
                if (result) {
                    result = iZfjcJcjbxxService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——准备入库数据量" + jcdData.size());
            //保存或更新到数据库
            if (result) {
                Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                System.out.println("入库检查基本信息到分析研判模式数据库下接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
                Date endDate=new Date();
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

    //入库司法局检查信息数据
    @Override
    public void setSfjJcxx() {
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库执法检查-司法局检查基本数据");
        log.setInterfaceNameUrl("/zfjcJcjbxx/setSfjJcxx");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            //查询司法局检查基本信息数据
            List<ZfjcJcjbxx> zfjcxxList= sfjService.getSfjJcxx();
            for (ZfjcJcjbxx zfjcJcjbxx:zfjcxxList) {
                zfjcJcjbxx.setSYS_CODE("SFJ");
                zfjcJcjbxx.setSYS_NAME("司法局");
            }
            //保存或更新到数据库
            Boolean result = true;
            if (result) {
                result = iZfjcJcjbxxService.saveOrUpdateBatch(zfjcxxList);
                Console.log("——导入执法检查_司法局检查基本数据——已导入数据" + zfjcxxList.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            }
            if (result) {
                Console.log("——导入执法检查_司法局检查基本数据——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(zfjcxxList.size());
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
    public void manualMaintenanceZfjcJcjbxxData(String staDate, String endDate) {
        System.out.println("入库检查基本信息到分析研判模式数据库下接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
        TimeInterval timer = DateUtil.timer();
        SysLog log = new SysLog();
        log.setInterfaceName("入库检查基本信息到分析研判模式数据库下");
        log.setInterfaceNameUrl("/zfjcJcjbxx/manualMaintenanceZfjcJcjbxxData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            //手动更新检查单数据
            List<Map> jcdData = frontService.manualMaintenanceJcdData(staDate,endDate);
            System.out.println("检查单数据条数="+jcdData.size());
            List<Map> jccfajData = iZfjcJcjbxxService.manualMaintenanceJccfajData();
            System.out.println("检查的处罚案件条数="+jccfajData.size());
            List<Map>  TreenodeData=iTreenodeService.getTreenodeData();
            List<ZfjcJcmblxQt> mbList = frontService.getZfjcJcmblxQtData();
            String qtlxbm = "";
            for (Map map:jcdData) {
                if (!StrUtil.isBlankIfStr(map.get("NEW_ZMC1"))){
                    if (map.get("NEW_ZMC1").equals("1组")) {
                        map.put("NEW_ZMC","一组");
                    }else if (map.get("NEW_ZMC1").equals("2组")) {
                        map.put("NEW_ZMC","二组");
                    }else if (map.get("NEW_ZMC1").equals("3组")) {
                        map.put("NEW_ZMC","三组");
                    }else if (map.get("NEW_ZMC1").equals("4组")) {
                        map.put("NEW_ZMC","四组");
                    }else if (map.get("NEW_ZMC1").equals("5组")) {
                        map.put("NEW_ZMC","五组");
                    }else if (map.get("NEW_ZMC1").equals("6组")) {
                        map.put("NEW_ZMC","六组");
                    }else if (map.get("NEW_ZMC1").equals("7组")) {
                        map.put("NEW_ZMC","七组");
                    }else if (map.get("NEW_ZMC1").equals("8组")) {
                        map.put("NEW_ZMC","八组");
                    }else  {
                        map.put("NEW_ZMC",null);
                    }
                }
                for (Map teenodeMap:TreenodeData) {
                    if (!StrUtil.isBlankIfStr(map.get("DDID")) && !StrUtil.isBlankIfStr(teenodeMap.get("nodeid")) && !StrUtil.isBlankIfStr(map.get("FDID")) && !StrUtil.isBlankIfStr(teenodeMap.get("nodename"))){
                        if (map.get("DDID").equals(teenodeMap.get("nodeid")) && map.get("FDID").equals(teenodeMap.get("nodename"))){
                            map.putAll(teenodeMap);
                        }
                    }
                }
                // 自定义检查单-公交行业下
                qtlxbm = map.get("QTLXBM") == null ? "" : map.get("QTLXBM").toString();
                if (mbList != null && mbList.size() > 0) {
                    for (ZfjcJcmblxQt mb : mbList) {
                        if (qtlxbm.equals(mb.getId())) {
                            map.put("QTLX", mb.getCustomName());
                            if ("线路、站点".equals(mb.getCustomName())) {
                                map.put("HYBM", "XLZD");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("场站".equals(mb.getCustomName())) {
                                map.put("HYBM", "CZ");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("车辆".equals(mb.getCustomName())) {
                                map.put("HYBM", "CL");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨秩检".equals(mb.getCustomName())) {
                                map.put("HYBM", "01");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨保检".equals(mb.getCustomName())) {
                                map.put("HYBM", "02");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨巡检".equals(mb.getCustomName())) {
                                map.put("HYBM", "05");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨安检".equals(mb.getCustomName())) {
                                map.put("HYBM", "04");
                                map.put("HY", mb.getCustomName());
                                break;
                            } else if ("轨站检".equals(mb.getCustomName())) {
                                map.put("HYBM", "03");
                                map.put("HY", mb.getCustomName());
                                break;
                            }
                        }
                    }
                }
            }
            jcdData.addAll(jccfajData);
            System.out.println("融合后数据条数:"+jcdData.size());
            List<Map> fuseList = jcdData.stream().distinct().collect(Collectors.toList());
            List<ZfjcJcjbxx> zfjcJcgkxxList=new ArrayList<>();
            List<List<ZfjcJcjbxx>> lists=new ArrayList<>();
            int count = 0;
            Boolean result = true;
            for (Map map:fuseList) {
                count++;
                if (map.get("jczgfqrq")!=null &&  "".equals(map.get("jczgfqrq").toString())){
                    Date date = DateUtil.parse(map.get("jczgfqrq").toString());
                    map.put("jczgfqrq",date);
                }else{
                    map.put("jczgfqrq",null);
                }
                ZfjcJcjbxx zfjcJcjbxx = null;
                try {
                    zfjcJcjbxx = BeanUtil.mapToBean(map,  ZfjcJcjbxx.class, false,null);
                }catch (Exception e){
                    Console.log("日期转换出错："+e.getMessage());
                    Console.log("数据map是："+map.toString());
                    map.remove("jczgfqrq");
                    zfjcJcjbxx = BeanUtil.mapToBean(map,  ZfjcJcjbxx.class, false,null);
                }

                zfjcJcjbxx.setWAREHOUSING_TIME(new DateTime());
                zfjcJcgkxxList.add(zfjcJcjbxx);
                result = iZfjcJcjbxxService.saveOrUpdate(zfjcJcjbxx);
            }
            Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——准备入库数据量" + jcdData.size());
            //保存或更新到数据库
            if (result) {
                Console.log("——导入执法检查_检查基本信息到AP_DEV_JTW_DATA_ANALYSIS——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                System.out.println("入库检查基本信息到分析研判模式数据库下接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
            } else {
                Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入失败");
                log.setDataCount(0);
                log.setCode(ResultEnum.FAIL.getCode());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Map> manualMaintenanceJccfajData() {
        return zfjcJcjbxxMapper.manualMaintenanceJccfajData(passageOfTimeUtil.passageOfTimeTwo(minute));
    }


    //对比前置机与分析研判库数据量，对不上则跑下当天全量数据（每天凌晨12.10分对比前一天数据量）
    @Override
    public void contrastJcjbxx() {
        SysLog log=new SysLog();
        log.setInterfaceName("对比检查基本信息前置机与分析研判库数据量");
        log.setInterfaceNameUrl("/zfjcJcjbxx/contrastJcjbxx");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {
            log.setCode(ResultEnum.SUCCESS.getCode());
            String date = passageOfTimeUtil.passageOfTimeSix();
            String startDate=date+" 00:00:00";
            String endDate=date+" 23:59:59";
            //前置机条数
            int qzjSize= frontService.contrastJcjbxx(startDate,endDate);
            int fxypSize= zfjcJcjbxxMapper.contrastJcjbxx(startDate,endDate);
            Console.log("前置机数据条数===="+qzjSize);
            Console.log("分析研判数据条数===="+fxypSize);
            log.setContent("前置机数据条数="+qzjSize+"分析研判数据条数="+fxypSize);
            //如果前置机条数与分析研判库对不上，则跑下当天全量数据
            if (qzjSize!=fxypSize){
                manualMaintenanceZfjcJcjbxxData(startDate,endDate);
            }
            iSysLogService.save(log);
        }catch (Exception e){
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("程序异常:" + e.getMessage());
            iSysLogService.save(log);

        }

    }

    @Override
    public void updatebyCaseId(String isQaa, String isShouldQaa, String checklistId) {
        zfjcJcjbxxMapper.updatebyCaseId(isQaa,isShouldQaa,checklistId);
    }

}
