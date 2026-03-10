package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.codeTable.service.IOldPunishService;
import com.bdsoft.dataTransformation.codeTable.service.IWfxwWfqxService;
import com.bdsoft.dataTransformation.codeTable.service.impl.OldPunishService;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.punish.SszdqyEnum;
import com.bdsoft.dataTransformation.punish.entity.ZfxwLaxxb;
import com.bdsoft.dataTransformation.punish.mapper.ZfxwLaxxbMapper;
import com.bdsoft.dataTransformation.punish.service.IWfxwWfqxWycService;
import com.bdsoft.dataTransformation.punish.service.IZfryJbxxService;
import com.bdsoft.dataTransformation.punish.service.ZfxwLaxxbService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.PassageOfTimeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@DS("slave_1")
public class ZfxwLaxxbServiceImpl extends ServiceImpl<ZfxwLaxxbMapper, ZfxwLaxxb> implements ZfxwLaxxbService {
    @Autowired
    private FrontService frontService;
    @Autowired
    private OldPunishService oldPunishService;
    @Autowired
    private IOldPunishService iOldPunishService;
    @Autowired
    private ZfxwLaxxbService laxxbService;
    @Resource
    private ZfxwLaxxbMapper zfxwLaxxbMapper;
    @Autowired
    private IWfxwWfqxWycService iWfxwWfqxWycService;
    @Autowired
    private ZfxwLaxxbService zfxwLaxxbService;
    @Autowired
    private IZfryJbxxService iZfryJbxxService;

    @Autowired
    private IWfxwWfqxService iWfxwWfqxService;

    @Resource
    private PassageOfTimeUtil passageOfTimeUtil;

    @Autowired
    private ISysLogService iSysLogService;

    //时间偏移
    @Value("${passageOfTime}")
    private Integer minute;

    @Override
    public void setzfxwLaxxbData() {
        SysLog log = new SysLog();
        try {
            TimeInterval timer = DateUtil.timer();
            log.setInterfaceName("汇聚老处罚、前置机数据到处罚立案信息中间表");
            log.setInterfaceNameUrl("/zfxwLaxxb/setzfxwLaxxbData");
            log.setStartTime(new Date());
            String lastUpTime = zfxwLaxxbMapper.getLastUpdateTime();
            if (StrUtil.isNotEmpty(lastUpTime)) {
                lastUpTime = lastUpTime.substring(0, lastUpTime.indexOf("."));
            }
            System.out.println("新增zfxwLaxxB接口开始时间" + new Date() + "，上次数据更新时间：" + lastUpTime);
            log.setType("服务器实时对接，上次数据更新时间：" + lastUpTime);
            List<Map> qzjCfData = new ArrayList<>();
            List<Map> lcfCfData = new ArrayList<>();
            try {
                qzjCfData = frontService.getQzjCfData(lastUpTime);
                System.out.println("前置机数据条数：" + qzjCfData.size());
//                System.out.println("前直接数据json："+qzjCfData.toString());
            } catch (Exception e) {
                e.printStackTrace();
                qzjCfData = new ArrayList<>();
            }
            try {
                lcfCfData = oldPunishService.getLcfCfData(lastUpTime);
                System.out.println("老处罚数据条数：" + lcfCfData.size());
            } catch (Exception e) {
                lcfCfData = new ArrayList<>();
            }
            // 对重点区域命中进行处理
            for (Map map : qzjCfData) {
                if (!StrUtil.isBlankIfStr(map.get("address"))) {
                    map.put("SSZDQY", SszdqyEnum.getSszdqy(map.get("address").toString()));
                }
                if (!StrUtil.isBlankIfStr(map.get("is_discuss"))) {
                    if("是".equals(map.get("is_discuss").toString())) {
                        map.put("is_discuss", "1");
                    }
                    if("否".equals(map.get("is_discuss").toString())) {
                        map.put("is_discuss", "0");
                    }
                }
            }

            qzjCfData.addAll(lcfCfData);
            List<Map> fuseList = qzjCfData.stream().distinct().collect(Collectors.toList());
            System.out.println("zfxwLaxxb要入库数量:" + fuseList.size());
            List<List<ZfxwLaxxb>> lists = new ArrayList<>();
//        HBlist.add(dsr);
            List<ZfxwLaxxb> zfxwLaxxbList = new ArrayList<>();
            int count = 0;
            for (Map map : fuseList) {
                count++;
                ZfxwLaxxb zfxwLaxxb = BeanUtil.fillBeanWithMap(map, new ZfxwLaxxb(), false);
                zfxwLaxxbList.add(zfxwLaxxb);
                if (zfxwLaxxbList.size() == 10000) {
                    lists.add(zfxwLaxxbList);
                    zfxwLaxxbList = new ArrayList<ZfxwLaxxb>();
                    Console.log("——导入zfxwLaxxb信息——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfxwLaxxbList);
                    Console.log("——导入zfxwLaxxb信息——遍历数据数量—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入zfxwLaxxb信息——遍历数据数量——准备入库数据量" + lists.size());
            //保存到数据库
            Boolean result = true;
//            laxxbService.deleteData();
//            System.out.println("删除成功");
            for (List<ZfxwLaxxb> list : lists) {
                if (result) {
                    result = laxxbService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入zfxwLaxxb信息——遍历数据数量——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入zfxwLaxxb信息——遍历数据数量——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent(count+"");
                log.setDataCount(count);
                System.out.println("新增zfxwLaxxB接口结束时间" + new Date());
            } else {
                Console.log("导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(0);
                System.out.println("新增zfxwLaxxB接口结束时间" + new Date());
            }
            iSysLogService.save(log);
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("导入失败:"+ e);
            log.setDataCount(0);
            iSysLogService.save(log);

        }

    }

    @Override
    public List<Map> getZfxwLaxxb() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
//        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getZfxwLaxxb(passageOfTimeUtil.passageOfTimeFour(minute));
//        return zfxwLaxxbMapper.getZfxwLaxxb("202310010000");
    }

    @Override
    public List<Map> getLcfRhData() {
        //四包数据源数据
//        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        //老处罚前置机数据集

        List<Map> zfxwLaxxb = zfxwLaxxbService.getZfxwLaxxb();
        List<Map> wfxw = iOldPunishService.getWfxw();
//        //前置机网约车数据
//        List<Map> wfxwWfqxWyc = iWfxwWfqxWycService.getWfxwWfqxWyc();

        for (Map map : zfxwLaxxb) {
            for (int i = 0; i < wfxw.size(); i++) {
                if (map.get("Illegal_activities_code").equals(wfxw.get(i).get("LBBM"))) {
//                    map.putAll(wfxw.get(i));
                    map.put("CFDX", wfxw.get(i));
                }
            }

        }
        System.out.println("老处罚前置机数据集条数：" + zfxwLaxxb.size());

        return zfxwLaxxb;
    }

    @Override
    public List<Map> getWycZfxwLaxxb() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
//        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getWycZfxwLaxxb(passageOfTimeUtil.passageOfTime(minute));
//        return zfxwLaxxbMapper.getWycZfxwLaxxb("2023-10-01");
    }

    @Override
    public List<Map> getXxtZfxwLaxxb() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
////        String Date = DateUtil.format(dateTime, "yyyyMMdd");
//        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getXxtZfxwLaxxb(passageOfTimeUtil.passageOfTimeSeven(minute));
//        return zfxwLaxxbMapper.getXxtZfxwLaxxb("2024-01-04");
    }

    @Override
    public List<Map> getXxtZfxwLaxxbZj() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
//        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getXxtZfxwLaxxbZj(passageOfTimeUtil.passageOfTimeSeven(minute));
//        return zfxwLaxxbMapper.getXxtZfxwLaxxbZj("2024-01-04");
    }

    @Override
    public List<Map> getXxtZjRhData() {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //老处罚前置机数据集

        List<Map> zfxwLaxxbZj = zfxwLaxxbService.getXxtZfxwLaxxbZj();
        System.out.println("新系统（质检）融合zfxwLaxxb.size" + zfxwLaxxbZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频
        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbZj;
    }

    @Override
    public int getLaxxbCount(String date) {
        return frontService.getQzjCfData(date).size();
    }

    @Override
    public void setzfxwLaxxbDataWithDate(String startDate, String endDate) {
        SysLog log = new SysLog();
        try {
            TimeInterval timer = DateUtil.timer();
            log.setInterfaceName("汇聚老处罚、前置机数据到处罚立案信息中间表");
            log.setInterfaceNameUrl("/zfxwLaxxb/setzfxwLaxxbData");
            log.setType("服务器实时对接-手动调用");
            log.setStartTime(new Date());
            System.out.println("新增zfxwLaxxB接口开始时间" + new Date());
            List<Map> qzjCfData = new ArrayList<>();
            List<Map> lcfCfData = new ArrayList<>();
            try {
                qzjCfData = frontService.getQzjCfData(startDate, endDate);
                System.out.println("------数据汇聚-分析研判临时表---------前置机数据条数：" + qzjCfData.size());
//                System.out.println("前直接数据json："+qzjCfData.toString());
            } catch (Exception e) {
                e.printStackTrace();
                qzjCfData = new ArrayList<>();
            }
            try {
                lcfCfData = oldPunishService.getLcfCfData(startDate, endDate);
                System.out.println("------数据汇聚-分析研判临时表---------老处罚数据条数：" + lcfCfData.size());
            } catch (Exception e) {
                lcfCfData = new ArrayList<>();
            }
            qzjCfData.addAll(lcfCfData);
            List<Map> fuseList = qzjCfData.stream().distinct().collect(Collectors.toList());
            System.out.println("------数据汇聚-分析研判临时表---------zfxwLaxxb要入库数量:" + fuseList.size());
            List<List<ZfxwLaxxb>> lists = new ArrayList<>();
//        HBlist.add(dsr);
            List<ZfxwLaxxb> zfxwLaxxbList = new ArrayList<>();
            int count = 0;
            for (Map map : fuseList) {
                count++;
                ZfxwLaxxb zfxwLaxxb = BeanUtil.fillBeanWithMap(map, new ZfxwLaxxb(), false);
                zfxwLaxxbList.add(zfxwLaxxb);
                if (zfxwLaxxbList.size() == 10000) {
                    lists.add(zfxwLaxxbList);
                    zfxwLaxxbList = new ArrayList<ZfxwLaxxb>();
                    Console.log("——导入zfxwLaxxb信息——遍历数据数量，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == fuseList.size()) {
                    lists.add(zfxwLaxxbList);
                    Console.log("——导入zfxwLaxxb信息——遍历数据数量—，复制对象：" + count + "____" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("------数据汇聚-分析研判临时表---------——导入zfxwLaxxb信息——遍历数据数量——准备入库数据量" + lists.size());
            //保存到数据库
            Boolean result = true;
//            laxxbService.deleteData();
//            System.out.println("删除成功");
            for (List<ZfxwLaxxb> list : lists) {
                if (result) {
                    result = laxxbService.saveOrUpdateBatch(list, list.size());
                    Console.log("------数据汇聚-分析研判临时表---------——导入zfxwLaxxb信息——遍历数据数量——已导入数据" + list.size() + "   耗时" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("------数据汇聚-分析研判临时表---------——导入zfxwLaxxb信息——遍历数据数量——导入成功" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent(lists.toString());
                log.setDataCount(count);
                System.out.println("新增zfxwLaxxB接口结束时间" + new Date());
            } else {
                Console.log("------数据汇聚-分析研判临时表---------导入失败" + timer.interval() / 1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("导入成功");
                log.setDataCount(0);
                System.out.println("新增zfxwLaxxB接口结束时间" + new Date());
            }
            iSysLogService.save(log);
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("导入失败");
            log.setDataCount(0);
            iSysLogService.save(log);

        }
    }

    @Override
    public List<Map> getLcfRhDataWithDate(String startDate, String endDate) {
        List<Map> zfxwLaxxb = zfxwLaxxbService.getZfxwLaxxbWithDate(startDate, endDate);
        List<Map> wfxw = iOldPunishService.getWfxw();
        for (Map map : zfxwLaxxb) {
            for (int i = 0; i < wfxw.size(); i++) {
                if (map.get("Illegal_activities_code").equals(wfxw.get(i).get("LBBM"))) {
                    map.put("CFDX", wfxw.get(i));
                }
            }

        }
        System.out.println("老处罚前置机数据集条数：" + zfxwLaxxb.size());
        return zfxwLaxxb;
    }

    @Override
    public List<Map> getZfxwLaxxbWithDate(String startDate, String endDate) {
        return zfxwLaxxbMapper.getZfxwLaxxbWithDate(startDate.replaceAll("-", "") + "0000", endDate.replaceAll("-", "") + "0000");
    }

    @Override
    public List<Map> getWycRhDataWithDate(String startDate, String endDate) {
        List<Map> zfxwLaxxb = zfxwLaxxbService.getWycZfxwLaxxbWithDate(startDate, endDate);
        System.out.println("wyc融合数据zfxwLaxxb.size" + zfxwLaxxb.size());
//        //前置机网约车数据
        List<Map> wfxwWfqxWyc = iWfxwWfqxWycService.getWfxwWfqxWyc();
        System.out.println("wyc融合数据wfxwWfqxWyc.size" + wfxwWfqxWyc.size());
        for (Map map : zfxwLaxxb) {

            for (int i = 0; i < wfxwWfqxWyc.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("clbz")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZ")) && !StrUtil.isBlankIfStr(map.get("clbzbm")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqxWyc.get(i).get("WFXW"))
                            && map.get("clbz").equals(wfxwWfqxWyc.get(i).get("CLJZ")) && map.get("clbzbm").equals(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                        map.putAll(wfxwWfqxWyc.get(i));
                    }
                }
            }
        }
        return zfxwLaxxb;
    }

    @Override
    public List<Map> getWycZfxwLaxxbWithDate(String startDate, String endDate) {
        return zfxwLaxxbMapper.getWycZfxwLaxxbWithDate(startDate, endDate);
    }

    @Override
    public List<Map> getXxtRhDataWithDate(String startDate, String endDate) {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("------数据汇聚-punishCaseInfo--------新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //新系统执法行为立案信息表
        List<Map> zfxwLaxxbFZj = zfxwLaxxbService.getXxtZfxwLaxxbWithDate(startDate, endDate);
        System.out.println("------数据汇聚-punishCaseInfo--------新系统（非质检）融合zfxwLaxxb.size" + zfxwLaxxbFZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频

        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("------数据汇聚-punishCaseInfo--------新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbFZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_type_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_type_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbFZj;
    }

    @Override
    public List<Map> getXxtZfxwLaxxbWithDate(String startDate, String endDate) {
        return zfxwLaxxbMapper.getXxtZfxwLaxxbWithDate(startDate.replaceAll("-", "") + "0000", endDate.replaceAll("-", "") + "0000");
    }

    @Override
    public List<Map> getXxtZjRhDataWithDate(String startDate, String endDate) {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //老处罚前置机数据集

        List<Map> zfxwLaxxbZj = zfxwLaxxbService.getXxtZfxwLaxxbZjWithDate(startDate, endDate);
        System.out.println("新系统（质检）融合zfxwLaxxb.size" + zfxwLaxxbZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频
        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbZj;
    }

    @Override
    public List<Map> getXxtZfxwLaxxbZjWithDate(String startDate, String endDate) {
        return zfxwLaxxbMapper.getXxtZfxwLaxxbZjWithDate(startDate, endDate);
    }

    @Override
    public List<Map> getLcfRhData(String lastUpdateTime) {
        //根据上一次更新的最新时间获取数据
        List<Map> zfxwLaxxb = zfxwLaxxbService.getZfxwLaxxb(lastUpdateTime);
//        List<Map> wfxw =iOldPunishService.getWfxw();
//        for (Map map:zfxwLaxxb) {
//            for (int i = 0; i <wfxw.size() ; i++) {
//                if (map.get("Illegal_activities_code").equals(wfxw.get(i).get("LBBM"))){
//                    map.put("CFDX",wfxw.get(i));
//                }
//            }
//        }
        System.out.println("老处罚前置机数据集条数：" + zfxwLaxxb.size());
        return zfxwLaxxb;
    }

    /**
     * 根据上一次更新的最新时间获取数据
     *
     * @param lastUpdateTime 上一次更新时间
     * @return List<Map>
     */
    @Override
    public List<Map> getZfxwLaxxb(String lastUpdateTime) {
        DateTime dateTime = DateUtil.parseDateTime(lastUpdateTime);
        String Date = DateUtil.format(dateTime, "yyyyMMddHHmm");
        return zfxwLaxxbMapper.getZfxwLaxxb(Date);
    }

    @Override
    public List<Map> getWycRhData(String lastUpdateTime) {
        //老处罚前置机数据集
        List<Map> zfxwLaxxb = zfxwLaxxbService.getWycZfxwLaxxb(lastUpdateTime);
        System.out.println("wyc融合数据zfxwLaxxb.size" + zfxwLaxxb.size());
//        //前置机网约车数据
        List<Map> wfxwWfqxWyc = iWfxwWfqxWycService.getWfxwWfqxWyc();
        System.out.println("wyc融合数据wfxwWfqxWyc.size" + wfxwWfqxWyc.size());
        for (Map map : zfxwLaxxb) {

            for (int i = 0; i < wfxwWfqxWyc.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("clbz")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZ")) && !StrUtil.isBlankIfStr(map.get("clbzbm")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqxWyc.get(i).get("WFXW"))
                            && map.get("clbz").equals(wfxwWfqxWyc.get(i).get("CLJZ")) && map.get("clbzbm").equals(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                        map.putAll(wfxwWfqxWyc.get(i));
                    }
                }
            }
        }
        return zfxwLaxxb;
    }

    @Override
    public List<Map> getWycZfxwLaxxb(String lastUpdateTime) {
        DateTime dateTime = DateUtil.parseDateTime(lastUpdateTime);
        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getWycZfxwLaxxb(Date);
    }

    @Override
    public List<Map> getXxtRhData(String lastUpdateTime) {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //老处罚前置机数据集
        List<Map> zfxwLaxxbFZj = zfxwLaxxbService.getXxtZfxwLaxxb(lastUpdateTime);
        System.out.println("新系统（非质检）融合zfxwLaxxb.size" + zfxwLaxxbFZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频

        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbFZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_type_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_type_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbFZj;
    }

    @Override
    public List<Map> getXxtZjRhData(String lastUpdateTime) {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //老处罚前置机数据集

        List<Map> zfxwLaxxbZj = zfxwLaxxbService.getXxtZfxwLaxxbZj(lastUpdateTime);
        System.out.println("新系统（质检）融合zfxwLaxxb.size" + zfxwLaxxbZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频
        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbZj;
    }

    @Override
    public List<Map> getXxtZfxwLaxxbZj(String lastUpdateTime) {
        DateTime dateTime = DateUtil.parseDateTime(lastUpdateTime);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd");
        return zfxwLaxxbMapper.getXxtZfxwLaxxbZj(Date);
    }

    @Override
    public List<Map> getGdRhData(String lastUpdateTime) {
        //立案信息表轨道系统数据
        List<Map> zfxwLaxxb = getGdZfxwLaxxb(lastUpdateTime);
        System.out.println("轨道融合zfxwLaxxb.size" + zfxwLaxxb.size());
        List<Map> wfxwWfqxGd = frontService.getWfxwWfqxGd();
        System.out.println("轨道融合wfxwWfqxGdx.size" + wfxwWfqxGd.size());

        for (Map map : zfxwLaxxb) {
            for (int i = 0; i < wfxwWfqxGd.size(); i++) {
                if (map != null && wfxwWfqxGd.get(i) != null) {
                    if (!StrUtil.isBlankIfStr(map.get("Illegal_activities")) && !StrUtil.isBlankIfStr(wfxwWfqxGd.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqxGd.get(i).get("WFQX"))) {
                        if (map.get("Illegal_activities").equals(wfxwWfqxGd.get(i).get("WFXW")) && map.get("Illegal_situation").equals(wfxwWfqxGd.get(i).get("WFQX"))) {
                            map.put("WFXWFL_CF", wfxwWfqxGd.get(i).get("WFXWFL_CF"));
                            map.put("CFGSQX_CF", wfxwWfqxGd.get(i).get("CFGSQX_CF"));
                            map.put("SDGSQX_CF", wfxwWfqxGd.get(i).get("SDGSQX_CF"));
                            map.put("CFSYFLFG", wfxwWfqxGd.get(i).get("CFSYFLFG"));
                            map.put("WFSYFLFG", wfxwWfqxGd.get(i).get("WFSYFLFG"));
                            map.put("CFT", wfxwWfqxGd.get(i).get("CFT"));
                            map.put("WFT", wfxwWfqxGd.get(i).get("WFT"));
                            map.put("CFDX", wfxwWfqxGd.get(i).get("CFDX"));
                        }
                    }

                }
            }
        }
        return zfxwLaxxb;
    }

    @Override
    public List<Map> getXxtZfxwLaxxb(String lastUpdateTime) {
        DateTime date = DateUtil.parseDateTime(lastUpdateTime);
        String DateTime = DateUtil.format(date, "yyyy-MM-dd");
        return zfxwLaxxbMapper.getXxtZfxwLaxxb(DateTime);
    }

    @Override
    public int contrastPunsihInfo(String startDate, String endDate) {
        return zfxwLaxxbMapper.contrastPunsihInfo(startDate, endDate);
    }

    private List<Map> getGdZfxwLaxxb(String lastUpdateTime) {
        DateTime date = DateUtil.parseDateTime(lastUpdateTime);
        String DateTime = DateUtil.format(date, "yyyy-MM-dd");
        return zfxwLaxxbMapper.getGdZfxwLaxxb(DateTime);
    }

    @Override
    public List<Map> getWycRhData() {
        //四包数据源数据
//        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
//        //获取不需要共享经信局的违法行为数据（为了与网约车数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        //老处罚前置机数据集
        List<Map> zfxwLaxxb = zfxwLaxxbService.getWycZfxwLaxxb();
        System.out.println("wyc融合数据zfxwLaxxb.size" + zfxwLaxxb.size());
//        //前置机网约车数据
        List<Map> wfxwWfqxWyc = iWfxwWfqxWycService.getWfxwWfqxWyc();
        System.out.println("wyc融合数据wfxwWfqxWyc.size" + wfxwWfqxWyc.size());
        for (Map map : zfxwLaxxb) {

            for (int i = 0; i < wfxwWfqxWyc.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("clbz")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZ")) && !StrUtil.isBlankIfStr(map.get("clbzbm")) && !StrUtil.isBlankIfStr(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqxWyc.get(i).get("WFXW"))
                            && map.get("clbz").equals(wfxwWfqxWyc.get(i).get("CLJZ")) && map.get("clbzbm").equals(wfxwWfqxWyc.get(i).get("CLJZBM "))) {
                        map.putAll(wfxwWfqxWyc.get(i));
                    }
                }
            }
        }
        return zfxwLaxxb;
    }

    @Override
    public List<Map> getXxtRhData() {
        //四包数据源数据
        List<Map> zfryJbxxData = iZfryJbxxService.getZfryJbxxData();
        System.out.println("新系统融合zfryJbxxData.size" + zfryJbxxData.size());
        //老处罚前置机数据集
        List<Map> zfxwLaxxbFZj = zfxwLaxxbService.getXxtZfxwLaxxb();
        System.out.println("新系统（非质检）融合zfxwLaxxb.size" + zfxwLaxxbFZj.size());
        //WFXW_WFQX_数据中心前置机_新建汇聚库_处罚检查暂扣重点视频

        List<Map> wfxwWfqx = iWfxwWfqxService.getWfxwWfqx();
//        List<Map> wfxwWfqx = frontService.getWfxwWfqx();
        System.out.println("新系统融合wfxwWfqx.size" + wfxwWfqx.size());
        //获取不需要共享经信局的违法行为数据（为了与新系统数据融合）
//        List<Map> wfxwNotToSgs = frontService.getWfxwNotToSgs();
        for (Map map : zfxwLaxxbFZj) {
            for (int i = 0; i < zfryJbxxData.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("enforce_people1_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people1_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people1_code", zfryJbxxData.get(i).get("enforce_people1_code"));
                    }
                }
                if (!StrUtil.isBlankIfStr(map.get("enforce_people2_id")) && !StrUtil.isBlankIfStr(zfryJbxxData.get(i).get("YHID"))) {
                    if (map.get("enforce_people2_id").equals(zfryJbxxData.get(i).get("YHID").toString())) {
//                        map.putAll(zfryJbxxData.get(i));
                        map.put("enforce_people2_code", zfryJbxxData.get(i).get("enforce_people2_code"));
                    }
                }
            }
            for (int i = 0; i < wfxwWfqx.size(); i++) {
                if (!StrUtil.isBlankIfStr(map.get("Illegal_activities"))
                        && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("WFQX"))
                        && !StrUtil.isBlankIfStr(map.get("industry_type_code")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                    if (map.get("Illegal_activities").equals(wfxwWfqx.get(i).get("WFXW"))
                            && map.get("Illegal_situation").equals(wfxwWfqx.get(i).get("WFQX")) && map.get("industry_type_code").equals(wfxwWfqx.get(i).get("HYLB_CODE"))) {
                        Map XxtMap = wfxwWfqx.get(i);
//                        map.putAll(wfxwWfqx.get(i));
//                        map.put("CFSYFLFG", XxtMap.get("CFSYFLFG"));
//                        map.put("WFSYFLFG", XxtMap.get("WFSYFLFG"));
                        map.put("CFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("WFSYFLFG", XxtMap.get("SYFLFG"));
                        map.put("CFT", XxtMap.get("CFT"));
                        map.put("WFT", XxtMap.get("WFT"));
                        map.put("WFXWFL_CF", XxtMap.get("WFXWFL_CF"));
                        map.put("CFGSQX_CF", XxtMap.get("CFGSQX_CF"));
                        break;
                    }
                }

            }
        }
        return zfxwLaxxbFZj;
    }

    //立案信息表轨道系统数据
    @Override
    public List<Map> getGdZfxwLaxxb() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -20);
//        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return zfxwLaxxbMapper.getGdZfxwLaxxb(passageOfTimeUtil.passageOfTimeSeven(minute));
//        return zfxwLaxxbMapper.getGdZfxwLaxxb("2023-09-01 00:00:00");
    }

    //轨道融合数据
    @Override
    public List<Map> getGdRhData() {

        //立案信息表轨道系统数据
        List<Map> zfxwLaxxb = getGdZfxwLaxxb();
        System.out.println("轨道融合zfxwLaxxb.size" + zfxwLaxxb.size());
        List<Map> wfxwWfqxGd = frontService.getWfxwWfqxGd();
        System.out.println("轨道融合wfxwWfqxGdx.size" + wfxwWfqxGd.size());

        for (Map map : zfxwLaxxb) {
            for (int i = 0; i < wfxwWfqxGd.size(); i++) {
                if (map != null && wfxwWfqxGd.get(i) != null) {
                    if (!StrUtil.isBlankIfStr(map.get("Illegal_activities")) && !StrUtil.isBlankIfStr(wfxwWfqxGd.get(i).get("WFXW")) && !StrUtil.isBlankIfStr(map.get("Illegal_situation")) && !StrUtil.isBlankIfStr(wfxwWfqxGd.get(i).get("WFQX"))) {
                        if (map.get("Illegal_activities").equals(wfxwWfqxGd.get(i).get("WFXW")) && map.get("Illegal_situation").equals(wfxwWfqxGd.get(i).get("WFQX"))) {
                            map.put("WFXWFL_CF", wfxwWfqxGd.get(i).get("WFXWFL_CF"));
                            map.put("CFGSQX_CF", wfxwWfqxGd.get(i).get("CFGSQX_CF"));
                            map.put("SDGSQX_CF", wfxwWfqxGd.get(i).get("SDGSQX_CF"));
                            map.put("CFSYFLFG", wfxwWfqxGd.get(i).get("CFSYFLFG"));
                            map.put("WFSYFLFG", wfxwWfqxGd.get(i).get("WFSYFLFG"));
                            map.put("CFT", wfxwWfqxGd.get(i).get("CFT"));
                            map.put("WFT", wfxwWfqxGd.get(i).get("WFT"));
                            map.put("CFDX", wfxwWfqxGd.get(i).get("CFDX"));
                        }
                    }

                }
            }
        }
        return zfxwLaxxb;
    }

    @Override
    public void deleteData() {
        zfxwLaxxbMapper.deleteData();
    }


    public static void main(String[] args) {
        String lastUpTime = "2024-01-09 14:19:59.000000";
        lastUpTime = lastUpTime.substring(0, lastUpTime.indexOf("."));
        System.out.println(lastUpTime);
    }
}
