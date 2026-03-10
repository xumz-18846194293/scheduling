package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcmblxQt;
import com.bdsoft.dataTransformation.inspect.mapper.ZfjcJcjbxxMapper;
import com.bdsoft.dataTransformation.inspect.service.FrontService;
import com.bdsoft.dataTransformation.inspect.service.ITreenodeService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxService;
import com.bdsoft.dataTransformation.inspect.service.IZfjcJcjbxxZdService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@DS("slave_2")
public class ZfjcJcjbxxZdServiceImpl extends ServiceImpl<ZfjcJcjbxxMapper, ZfjcJcjbxx> implements IZfjcJcjbxxZdService {
    @Autowired
    private IZfjcJcjbxxZdService iZfjcJcjbxxZdService;
    @Autowired
    private FrontService frontService;
    @Autowired
    private IZfjcJcjbxxService iZfjcJcjbxxService;
    @Autowired
    private ISysLogService iSysLogService;
    @Autowired
    private ITreenodeService iTreenodeService;

    @Autowired
    private ZfjcJcjbxxMapper zfjcJcjbxxMapper;
    @Override
    public void setZfjcJcjbxxZdData() {
        SysLog log = new SysLog();
        log.setInterfaceName("入库检查基本信息到GXZFZD数据库下");
        log.setInterfaceNameUrl("/zfjcJcjbxx/setZfjcJcjbxxZdData");
        log.setType("服务器实时对接");
        log.setStartTime(new Date());
        try {

            System.out.println("入库检查基本信息到GXZFZD数据库下接口开始时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
            TimeInterval timer = DateUtil.timer();
//            zfxwLaxxbService.setzfxwLaxxbData();
            //获取上一次同步的最新时间
            String lastUpdateTime = zfjcJcjbxxMapper.getLastUpdateTime();
            if(StrUtil.isEmpty(lastUpdateTime)) {
                lastUpdateTime = "2024-01-01 00:00:00";
            } else {
//                lastUpdateTime = lastUpdateTime.substring(0,lastUpdateTime.indexOf("."));
            }
            log.setType("服务器实时对接，上次数据更新时间：" + lastUpdateTime);
            List<Map> jcdData = frontService.getJcdData(lastUpdateTime);
            System.out.println("检查单数据条数="+jcdData.size());
            List<Map> jccfajData = iZfjcJcjbxxService.getJccfajData();
            System.out.println("检查的处罚案件条数="+jccfajData.size());
            List<Map>  TreenodeData=iTreenodeService.getTreenodeData();
            List<ZfjcJcmblxQt> mbList = frontService.getZfjcJcmblxQtData();
            String qtlxbm = "";
            for (Map map:jcdData) {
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
            for (Map map:fuseList) {
                count++;
                ZfjcJcjbxx zfjcJcjbxx = BeanUtil.fillBeanWithMap(map, new ZfjcJcjbxx(), false);
                zfjcJcjbxx.setWAREHOUSING_TIME(new DateTime());
                zfjcJcgkxxList.add(zfjcJcjbxx);
                if (zfjcJcgkxxList.size() == 10000) {
                    lists.add(zfjcJcgkxxList);
                    Console.log("——导入执法检查_检查基本信息到GXZFZD---复制对象数："+zfjcJcgkxxList.size() + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    zfjcJcgkxxList = new ArrayList<ZfjcJcjbxx>();
                } else if (count == fuseList.size()) {
                    lists.add(zfjcJcgkxxList);
                    Console.log("——导入执法检查_检查基本信息到GXZFZD---复制对象数："+zfjcJcgkxxList.size() + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            Console.log("——导入执法检查_检查基本信息到GXZFZD——准备入库数据量" + jcdData.size());
            //保存或更新到数据库
            Boolean result = true;
            for (List<ZfjcJcjbxx> list : lists) {
                if (result) {
                    result = iZfjcJcjbxxZdService.saveOrUpdateBatch(list, list.size());
                    Console.log("——导入执法检查_检查基本信息到GXZFZD——已导入数据" + list.size() + "   耗时" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            if (result) {
                Console.log("——导入执法检查_检查基本信息到GXZFZD——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                System.out.println("入库检查基本信息到GXZFZD数据库下接口结束时间="+DateUtil.format(new Date(),"yyyy-MM-dd HH:mm:ss"));
                log.setContent("导入成功");
                log.setDataCount(count);
                log.setCode(ResultEnum.SUCCESS.getCode());
                Date endDate=new Date();
                System.out.println(endDate);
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

}
