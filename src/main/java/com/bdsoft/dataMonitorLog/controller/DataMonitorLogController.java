package com.bdsoft.dataMonitorLog.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;
import com.bdsoft.dataMonitorLog.enums.DataMonitorEnum;
import com.bdsoft.dataMonitorLog.service.DataMonitorLogService;

import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;

import java.util.stream.Collectors;

/**
 * @ClassName: DataMonitorLogController
 * @Author  drh
 * @Date 2022/12/19
 * @Version 1.0
 */
@RestController
@RequestMapping("/dataMonitorLog")
@Slf4j
public class DataMonitorLogController {
    /*
     * 定时任务
     * */
    public void timedTask() {
        Console.log("……各包到数据中心汇聚日志的监测(SYS_LOG)定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getDataMonitorLog");
        Console.log("获取各包到数据中心汇聚日志的监测接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private DataMonitorLogService dataMonitorLogService;

    @Autowired
    private ISysLogService iSysLogService;

    @GetMapping("/getDataMonitor")
    public ResultData getDataMonitor(){
        try {
            //监测数据指标结果集
            List<SysMonitorLog> monitorLogs = new ArrayList<>();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            //查询条件
            Map<String,Object> map = new HashMap<>();
            //将枚举类中配置的接口名称按查询天数分组
            List<String> oneDay = new ArrayList<>();
            List<String> threeDay = new ArrayList<>();
            List<String> sevenDay = new ArrayList<>();
            for(DataMonitorEnum monitorEnum: DataMonitorEnum.values()){
                //查询前一天符合条件的日志数据
                if(monitorEnum.getType() == 1){
                    String conditions = monitorEnum.getInterfaceName();
                    oneDay.add(conditions);
                }
                //查询前三天符合条件的日志数据
                if(monitorEnum.getType() == 2){
                    String conditions = monitorEnum.getInterfaceName();
                    threeDay.add(conditions);
                }
                //查询前七天符合条件的日志数据
                if(monitorEnum.getType() == 3){
                    String conditions = monitorEnum.getInterfaceName();
                    sevenDay.add(conditions);
                }
            }
            //获取当前时间
            Date date = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.DAY_OF_MONTH,-1);
            map.put("oneDayAgoDate",sdf.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH,-2);
            map.put("threeDayAgoDate",sdf.format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH,-4);
            map.put("sevenDayAgoDate",sdf.format(calendar.getTime()));
            map.put("oneDay",oneDay);
            map.put("threeDay",threeDay);
            map.put("sevenDay",sevenDay);
            //查询符合条件的日志信息
            List<SysLog> logs = iSysLogService.getLogData(map);
            //处理日志信息，生成监测指标数据
            for(DataMonitorEnum monitorEnum: DataMonitorEnum.values()){
                //list过滤
                //过滤条件
                List<String> interfaceName = new ArrayList<>();
                //过滤结果集
                List<SysLog> result =null;
                interfaceName.add(monitorEnum.getInterfaceName());
                result = logs.stream().filter((SysLog l)->interfaceName.contains(l.getInterfaceName()))
                                        .collect(Collectors.toList());

                if(result.size()!=0){
                    //统计出现dataCount为零0的的日志次数
                    int count = 0;
                    //处理过滤结果集
                    for(SysLog s :result){
                        //有状态码为500的日志数据，则直接生成一条监测指标数据
                        if(s.getCode() == null || s.getCode()==500){
                            SysMonitorLog monitorLog = new SysMonitorLog();
                            String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                            monitorLog.setId(uuid);
                            monitorLog.setLevel("ERROR");
                            monitorLog.setContent(s.getContent());
                            monitorLog.setCreateDate(new Date());
                            monitorLog.setInterfaceName(s.getInterfaceName());
                            monitorLog.setPackagePath(monitorEnum.getPackagePath());
                            monitorLogs.add(monitorLog);
                            count=0;
                            break;
                        }else {
                            //状态码为200,但dataCount为空或者dataCount不为空也不为0的，为正常日志数据,不记录
                            if(s.getDataCount()==null||(s.getDataCount()!=null&&s.getDataCount()!=0)){
                                continue;
                            }else{
                                //dataCount为0的数据
                                count++;
                            }
                        }
                    }
                    //出现超过三条日志数据的dataCount为0，则生成一条监测指标数据
                    if(count>=3){
                        SysMonitorLog monitorLog = new SysMonitorLog();
                        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                        monitorLog.setId(uuid);
                        monitorLog.setLevel("WARNING");
                        monitorLog.setContent("该接口出现超过三次dataCount为零的日志数据，请注意");
                        monitorLog.setCreateDate(new Date());
                        monitorLog.setInterfaceName(result.get(0).getInterfaceName());
                        monitorLog.setPackagePath(monitorEnum.getPackagePath());
                        monitorLogs.add(monitorLog);

                    }
                }
            }
            //插入处理后的监测指标数据
            if(monitorLogs.isEmpty()){
                return new ResultData(ResultEnum.SUCCESS).setMessage("所有日志数据正常，未生成监测指标数据");
            }
            dataMonitorLogService.batchInsertSysMonitorLog(monitorLogs);
            Console.log(new Date() + "====插入监测指标数据成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("插入监测指标数据成功");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("插入监测指标数据失败");
        }
    }
}
