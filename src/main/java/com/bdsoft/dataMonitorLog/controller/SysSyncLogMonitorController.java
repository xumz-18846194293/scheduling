package com.bdsoft.dataMonitorLog.controller;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;
import com.bdsoft.dataMonitorLog.entity.SysSyncLog;
import com.bdsoft.dataMonitorLog.enums.DataMonitorEnum;
import com.bdsoft.dataMonitorLog.enums.DataSourceEnum;
import com.bdsoft.dataMonitorLog.enums.DataTypeEnum;
import com.bdsoft.dataMonitorLog.service.ActualPushDataService;
import com.bdsoft.dataMonitorLog.service.DataMonitorLogService;
import com.bdsoft.dataMonitorLog.service.SysSyncLogService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 各包到数据中心汇聚日志的监测
 * @ClassName: ConvergenceLogMonitorController
 * @Author
 * @Date 2022/12/26
 * @Version 1.0
 */
@RestController
@RequestMapping("/sysSyncLogMonitor")
@Slf4j
public class SysSyncLogMonitorController {
    /*
     * 定时任务
     * */
    public void timedTask() {
        Console.log("……各包到数据中心汇聚日志的监测(SYS_SYNC_LOG)定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getSysSyncLogMonitor");
        Console.log("获取各包到数据中心汇聚日志的监测(SYS_SYNC_LOG)接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }
    @Autowired
    private DataMonitorLogService dataMonitorLogService;

    @Autowired
    private SysSyncLogService sysSyncLogService;

    @Autowired
    private ActualPushDataService actualPushDataService;

    public static void main(String[] args) {
        //获取当前时间
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        //根据当前定时任务周期设置查询时间范围
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date selectDate = calendar.getTime();
        System.out.println(DateUtil.format(selectDate, "yyyy-MM-dd HH:mm:ss"));
    }

    @GetMapping("/saveMonitorLog")
    public ResultData saveConvergenceLogMonitor(){
        try {
            //查询汇聚日志表
            //获取当前时间
            Date date = new Date();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            //根据当前定时任务周期设置查询时间范围
            calendar.add(Calendar.DAY_OF_MONTH, -1);
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            Date selectDate = calendar.getTime();
            //监测日志集合
            List<SysMonitorLog> monitorLogs = new ArrayList<>();
            //查询
            List<SysSyncLog> sysSyncLogs = sysSyncLogService.selectSysSyncLog(selectDate);

            //封装代码表信息
            Map<String, String> dataTypes = new HashMap<>();
            for (DataTypeEnum dataTypeEnum : DataTypeEnum.values()) {
                dataTypes.put(dataTypeEnum.getCode(), dataTypeEnum.getName());
            }
            Map<String, String> dataSources = new HashMap<>();
            for (DataSourceEnum dataSourceEnum : DataSourceEnum.values()) {
                dataSources.put(dataSourceEnum.getCode(), dataSourceEnum.getName());
            }
            if (!sysSyncLogs.isEmpty()) {
                boolean chufa = false, jiancha = false;
                //根据表名筛选
                for (DataSourceEnum sourceEnum : DataSourceEnum.values()) {
                    SysMonitorLog monitorLog = new SysMonitorLog();
                    String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                    monitorLog.setId(uuid);
                    monitorLog.setInterfaceName(sourceEnum.getCode());
                    monitorLog.setLevel("ERROR");
                    StringBuilder sb = new StringBuilder();
                    for(SysSyncLog sysSyncLog : sysSyncLogs) {
                        // 监测数据推送是否有问题
                        if(sysSyncLog.getDataSource().equals(sourceEnum.getCode())){
                            // 是否有检查推送日志
                            if(sourceEnum.equals(DataSourceEnum.ZFJC_JCJBXX)){
                                jiancha = true;
                            }
                            // 是否有处罚推送日志
                            if(sourceEnum.equals(DataSourceEnum.ZFXW_LAXX)){
                                chufa = true;
                            }
                            if (StrUtil.isEmpty(sysSyncLog.getIdList()) || sysSyncLog.getSum() == 0){
                                continue;
                            }
                            List<String> ids = new ArrayList<>(Arrays.asList(sysSyncLog.getIdList().split(",")));
                            //如果日志的id数量和日志的记录的sum不相等，则记录一条监测数据
                            if (ids.size() != sysSyncLog.getSum()) {
                                sb.append("|==日志日期为:" + DateUtil.format(sysSyncLog.getCreateDate(), "yyyy-MM-dd HH:mm:ss") + ";数据来源为："
                                        + dataTypes.get(sysSyncLog.getDataType()) + "-" + sysSyncLog.getDataSource() + "表的数据有误①,idList中数量与sum数对不上；==|");
                            } else {
                                List<String> list = new ArrayList<>();
                                //id集合长度大于200就开始拆分
                                if (sysSyncLog.getSum() > 200) {
                                    List<List<String>> arrList = ListUtil.split(ids, 200);
                                    for(List<String> arr : arrList){
                                        list.addAll(select(arr, sysSyncLog));
                                    }
                                } else {
                                    list.addAll(select(ids, sysSyncLog));
                                }
                                //比较汇聚日志id集合和查询到的数据集合
                                boolean flag = false;
                                if (ids.size() == list.size()) {
                                    String stream1 = ids.stream().sorted().collect(Collectors.joining());
                                    String stream2 = list.stream().sorted().collect(Collectors.joining());
                                    if (stream1.equals(stream2)) {
                                        flag = true;
                                    }
                                }
                                //不相等
                                if (!flag) {
                                    List<String> list1 = (ArrayList)((ArrayList)ids).clone();
                                    ids.removeAll(list);
                                    if(ids.size() == 0) {
                                        list.removeAll(list1);
                                        sb.append("|==日志日期为:" + DateUtil.format(sysSyncLog.getCreateDate(), "yyyy-MM-dd HH:mm:ss") + ";数据来源为："
                                                + dataTypes.get(sysSyncLog.getDataType()) + "-" + sysSyncLog.getDataSource() + "表的数据有误②,有多余重复数据,重复的集合为"
                                                + ArrayUtil.join(list.toArray(), ",") +"==|");
                                    } else {
                                        sb.append("|==日志日期为:" + DateUtil.format(sysSyncLog.getCreateDate(), "yyyy-MM-dd HH:mm:ss") + ";数据来源为："
                                                + dataTypes.get(sysSyncLog.getDataType()) + "-" + sysSyncLog.getDataSource() + "表的数据有误③,拿idList去表中查询获" +
                                                "取的数量与sum数对不上；在idList中无法查到的集合为："+ ArrayUtil.join(ids.toArray(), ",") +"==|");
                                    }
                                }
                            }
                        }
                    }
                    monitorLog.setContent(sb.toString());
                    monitorLog.setCreateDate(date);
                    if (sb.length() > 0){
                        monitorLogs.add(monitorLog);
                    }
                }

                // 没有处罚数据
                if(!chufa) {
                    SysMonitorLog monitorLog = new SysMonitorLog();
                    String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                    monitorLog.setId(uuid);
                    monitorLog.setInterfaceName(DataSourceEnum.ZFXW_LAXX.getCode());
                    monitorLog.setLevel("ERROR");
                    monitorLog.setContent("-----" + DateUtil.format(date, "yyyy-MM-dd HH:mm:ss") + "没有推送处罚数据④-----");
                    monitorLog.setCreateDate(date);
                    monitorLogs.add(monitorLog);
                }
                // 没有检查数据
                if(!jiancha) {
                    SysMonitorLog monitorLog = new SysMonitorLog();
                    String uuid = UUID.randomUUID().toString().replaceAll("-", "");
                    monitorLog.setId(uuid);
                    monitorLog.setInterfaceName(DataSourceEnum.ZFJC_JCJBXX.getCode());
                    monitorLog.setLevel("ERROR");
                    monitorLog.setContent("-----" + DateUtil.format(date, "yyyy-MM-dd HH:mm:ss") + "没有推送检查数据⑤-----");
                    monitorLog.setCreateDate(date);
                    monitorLogs.add(monitorLog);
                }
            }
            //插入处理后的监测指标数据
            if (monitorLogs.isEmpty()) {
                return new ResultData(ResultEnum.SUCCESS).setMessage("所有日志数据正常，未生成监测指标数据");
            }
            dataMonitorLogService.batchInsertSysMonitorLog(monitorLogs);
            Console.log(new Date() + "====插入监测指标数据成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("插入监测指标数据成功");
        }catch (Exception e){
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("插入监测指标数据失败");
        }
    }

    private List<String> select(List<String> arr, SysSyncLog sysSyncLog) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Map<String, Object> map = new HashMap<>();
        //数据字段标识
        map.put("dataColumn", sysSyncLog.getDataColumn());
        //数据来源
        map.put("dataSource", sysSyncLog.getDataSource());
        //id集合
        map.put("ids", arr);
        try {
            //去源表查询数据
            return actualPushDataService.selectActualPushData(map);
        } catch (Exception e) {
            Console.log("===格式不对的数据====" + sysSyncLog.getDataType() + "." + sysSyncLog.getDataSource()
                    + "---" + sdf.format(sysSyncLog.getCreateDate()));
            log.info("===格式不对的数据====" + sysSyncLog.getDataType() + "." + sysSyncLog.getDataSource()
                    + "---" + sdf.format(sysSyncLog.getCreateDate()));
            e.printStackTrace();
//            continue;
            throw new Exception(e);
        }
    }


    @GetMapping("/getErrorDataLog")
    public ResultData getErrorDataLog(String dataSource, String dateTime){
        LambdaQueryWrapper<SysSyncLog> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SysSyncLog::getDataSource, dataSource);
        wrapper.eq(SysSyncLog::getCreateDate, DateUtil.parse(dateTime));
        //查询
        SysSyncLog sysSyncLog = sysSyncLogService.getOne(wrapper);
        Map<String, Object> map = new HashMap<>();
        List<String> ids = Arrays.asList(sysSyncLog.getIdList().split(","));
        //数据字段标识
        map.put("dataColumn", sysSyncLog.getDataColumn());
        //数据来源
        map.put("dataSource", dataSource);
        //id集合
        map.put("ids", ids);
        List<String> idList = null;
        try {
            idList = actualPushDataService.selectActualPushData(map);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        ids.removeAll(idList);
        return new ResultData(ResultEnum.SUCCESS).setMessage("|==日志日期为:" + DateUtil.format(sysSyncLog.getCreateDate(), "yyyy-MM-dd HH:mm:ss")
                + ";数据来源为："+ sysSyncLog.getDataType() + "-" + sysSyncLog.getDataSource() + "的表中查询不到一下主键：" + ArrayUtil.join(ids.toArray(), ",") + "==|");
    }
}
