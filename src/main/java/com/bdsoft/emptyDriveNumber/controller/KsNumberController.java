package com.bdsoft.emptyDriveNumber.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.emptyDriveNumber.entity.KsNumber;
import com.bdsoft.emptyDriveNumber.model.KsNumberModel;
import com.bdsoft.emptyDriveNumber.service.IKsNumberService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 空驶订单表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-09
 */
@RestController
@RequestMapping("/ksNumber")
public class KsNumberController {

    @Autowired //注入空驶订单service
    private IKsNumberService iKsNumberService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("…………空驶订单定时任务调用………………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getKsNumber");
        Console.log("空驶订单获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //获取空驶订单信息
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage() {
        TimeInterval timer = DateUtil.timer();

        SysLog log = new SysLog();
        log.setInterfaceName("获取空驶订单信息");
        log.setInterfaceNameUrl("/ksNumber/getCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        String GetKsNumber_FILE_PATH;
        try {
            String GetKsNumber = iSysConfigService.getValueforName("getKsNumber_one");
            GetKsNumber_FILE_PATH = iSysConfigService.getValueforName("GetKsNumber_FILE_PATH");

            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("空驶订单信息one_URL：" + GetKsNumber);
            //删除临时文件
            FileUtil.del(GetKsNumber_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetKsNumber, FileUtil.file(GetKsNumber_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("空驶订单信息Download size: " + reslutOneSize);//104654

            List<List<KsNumber>> lists = new ArrayList<List<KsNumber>>();
            List<KsNumber> VehicleList = new ArrayList<KsNumber>();
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetKsNumber_FILE_PATH);
            final List<KsNumberModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetKsNumber_FILE_PATH, CharsetUtil.CHARSET_GBK), KsNumberModel.class);
            Console.log("文件读取数据条数" + Vehicleresult.size());
            //去掉重复数据
            Map<String,KsNumberModel> ksMap = new HashMap<>();
            for (KsNumberModel ks : Vehicleresult) {
                ksMap.put(ks.getId(),ks);
            }
            Console.log("去重后数据条数" + ksMap.size());
            //循环遍历
            int count = 0;
            Set<Map.Entry<String, KsNumberModel>> entries = ksMap.entrySet();
            for (Map.Entry<String, KsNumberModel> entry : entries) {
//                System.out.println("方法五的key为："+entry.getKey()+",value为："+entry.getValue());
                KsNumberModel ksNumberModel = entry.getValue();
                count++;
                KsNumber ksNumber = new KsNumber();
                //copy文件的值到实体类
                BeanUtils.copyProperties(ksNumberModel, ksNumber);
                //单独处理
                if (!ksNumberModel.getCreateTime().isEmpty() && !"".equals(ksNumberModel.getCreateTime())){
                    ksNumber.setCreateTime(ksNumberModel.getCreateTime().replace(".0",""));
                }
                VehicleList.add(ksNumber);
                if (VehicleList.size() == 10000) {
                    lists.add(VehicleList);
                    VehicleList =new ArrayList<>();
                    Console.log("——导入空驶订单信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == ksMap.size()) {
                    lists.add(VehicleList);
                    Console.log("——导入空驶订单信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }


                //实体类添加到集合
                loglist.add(String.valueOf(ksNumber.getId()));
            }

            if (count > 0) {
                Console.log("——导入空驶订单信息——准备入库数据量" + count);

                //保存或更新到数据库
                Boolean result = true;
                for (List<KsNumber> list : lists) {
                    if (result) {
                        result = iKsNumberService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入空驶订单信息——已导入数据" + list.size() + "   耗时" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }
                if (result) {
                    Console.log("——导入空驶订单信息——导入成功" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            }else {
                Console.log("无数据" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                log.setContent("无数据");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());

        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }
    }

    /***
     * 转换类型
     * @param time
     * @return
     */
    public Date transerTime(String time){
        if(!time.isEmpty() && time != null){
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                Date date = sdf1.parse(time);
                return date;
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        return null;
    }


    //获取空驶订单导入信息
    @RequestMapping("/imputCoachMessage")
    public void imputCoachMessage() {
        TimeInterval timer = DateUtil.timer();

        SysLog YehuLog = new SysLog();
        YehuLog.setInterfaceName("获取空驶订单导入信息");
        YehuLog.setInterfaceNameUrl("/ksNumber/getCoachMessage");
        String GetKsNumber_FILE_PATH;
        YehuLog.setType("外部接入数据程序监测内容");
        YehuLog.setStartTime(new Date());
        try {
            String GetKsNumber = iSysConfigService.getValueforName("getKsNumber_one");
            GetKsNumber_FILE_PATH = iSysConfigService.getValueforName("GetKsNumber_FILE_PATH");

            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("空驶订单信息one_URL：" + GetKsNumber);

            List<List<KsNumber>> lists = new ArrayList<List<KsNumber>>();
            List<KsNumber> VehicleList = new ArrayList<KsNumber>();
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetKsNumber_FILE_PATH);
            final List<KsNumberModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetKsNumber_FILE_PATH, CharsetUtil.CHARSET_UTF_8), KsNumberModel.class);
            Console.log("文件读取数据条数" + Vehicleresult.size());
            //去掉重复数据
            Map<String,KsNumberModel> ksMap = new HashMap<>();
            for (KsNumberModel ks : Vehicleresult) {
                ksMap.put(ks.getId(),ks);
            }
            Console.log("去重后数据条数" + ksMap.size());
            //循环遍历
            int count = 0;
            Set<Map.Entry<String, KsNumberModel>> entries = ksMap.entrySet();
            for (Map.Entry<String, KsNumberModel> entry : entries) {
//                System.out.println("方法五的key为："+entry.getKey()+",value为："+entry.getValue());
                KsNumberModel ksNumberModel = entry.getValue();
                count++;
                KsNumber ksNumber = new KsNumber();
                //copy文件的值到实体类
                BeanUtils.copyProperties(ksNumberModel, ksNumber);
                //单独处理
                if (!ksNumberModel.getCreateTime().isEmpty() && !"".equals(ksNumberModel.getCreateTime())){
                    ksNumber.setCreateTime(ksNumberModel.getCreateTime().replace(".0",""));
                }
                VehicleList.add(ksNumber);
                if (VehicleList.size() == 10000) {
                    lists.add(VehicleList);
                    VehicleList.clear();
                    Console.log("——导入空驶订单信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == ksMap.size()) {
                    lists.add(VehicleList);
                    Console.log("——导入空驶订单信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }


                //实体类添加到集合
                loglist.add(String.valueOf(ksNumber.getId()));
            }

            if (count > 0) {
                Console.log("——导入空驶订单信息——准备入库数据量" + count);

                //保存或更新到数据库
                Boolean result = true;
                for (List<KsNumber> list : lists) {
                    if (result) {
                        result = iKsNumberService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入空驶订单信息——已导入数据" + list.size() + "   耗时" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }
                if (result) {
                    Console.log("——导入空驶订单信息——导入成功" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    YehuLog.setContent("导入成功");
                    YehuLog.setDataCount(count);
                    YehuLog.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("导入失败" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                    YehuLog.setContent("导入失败");
                    YehuLog.setDataCount(0);
                    YehuLog.setCode(ResultEnum.FAIL.getCode());
                }
            }else {
                Console.log("无数据" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                YehuLog.setContent("无数据");
                YehuLog.setDataCount(0);
                YehuLog.setCode(ResultEnum.SUCCESS.getCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            YehuLog.setContent("程序异常:" + e.getMessage());
            YehuLog.setDataCount(0);
            YehuLog.setCode(ResultEnum.FAIL.getCode());
        }finally {
            YehuLog.setCreateTime(new Date());
            YehuLog.setEndTime(new Date());
            //保存日志
            iSysLogService.save(YehuLog);
        }

    }

}
