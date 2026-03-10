package com.bdsoft.cruiseCarOrder.controller;


import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.SchedulingApplication;
import com.bdsoft.commissionTransport.entity.HazardousChemicalOrder;
import com.bdsoft.commissionTransport.model.ImportHazardousChemicalOrder;
import com.bdsoft.cruiseCarOrder.entity.CruiseCarOrder;
import com.bdsoft.cruiseCarOrder.model.CruiseCarOrderModel;
import com.bdsoft.cruiseCarOrder.service.ICruiseCarOrderService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 巡游车订单表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-06
 */
@RestController
@RequestMapping("/cruiseCarOrder")
public class CruiseCarOrderController {

    @Autowired //注入巡游车订单service
    private ICruiseCarOrderService iCruiseCarOrderService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("…………巡游车订单定时任务调用………………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getCruiseCarOrder");
        Console.log("巡游车订单获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //获取巡游车订单接口
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage() {
        TimeInterval timer = DateUtil.timer();

        SysLog log = new SysLog();
        log.setInterfaceName("获取巡游车订单信息");
        log.setInterfaceNameUrl("/cruiseCarOrder/getCoachMessage");
        String GetCruiseCarOrder_FILE_PATH;
        String now = DateUtil.now();
        log.setStartTime(new Date());
        log.setType("外部接入数据程序监测内容");
        try {
            String getCruiseCarOrder_one = iSysConfigService.getValueforName("getCruiseCarOrder_one");
            GetCruiseCarOrder_FILE_PATH = iSysConfigService.getValueforName("GetCruiseCarOrder_FILE_PATH");

            Console.log("巡游车车订单接口地址：" + getCruiseCarOrder_one);
            //删除临时文件
            FileUtil.del(GetCruiseCarOrder_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getCruiseCarOrder_one, FileUtil.file(GetCruiseCarOrder_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("巡游车车订单Download size: " + reslutOneSize);//104654


            List<CruiseCarOrder> cruiseCarOrderList = new ArrayList<CruiseCarOrder>();
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetCruiseCarOrder_FILE_PATH);
            final List<CruiseCarOrderModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetCruiseCarOrder_FILE_PATH, CharsetUtil.CHARSET_GBK), CruiseCarOrderModel.class);
            int count = 0;
            Console.log("文件读取数据条数" + Vehicleresult.size());
            Map<String,String> idmap = new HashMap();
            //遍历临时文件一
            for (CruiseCarOrderModel cruiseCarOrderModel : Vehicleresult) {
                if(idmap.get(cruiseCarOrderModel.getId())!=null){
                    continue;
                }
                idmap.put(cruiseCarOrderModel.getId(),cruiseCarOrderModel.getId());
                count++;
                CruiseCarOrder cruiseCarOrder = new CruiseCarOrder();
                cruiseCarOrder.setInDAte(now);
                //copy文件的值到实体类
                BeanUtils.copyProperties(cruiseCarOrderModel, cruiseCarOrder);

                //交易金额
                String transAmount = cruiseCarOrder.getTransAmount();
                if(StrUtil.isNotBlank(transAmount)){
                    cruiseCarOrder.setTransAmount(String.valueOf((Integer.valueOf(transAmount)/100)));
                }
                //上车天数，1为跨天
                String dayNum = cruiseCarOrder.getDayNum();

                //下车时间
                String dealTime = cruiseCarOrder.getDealTime();

                //上车时间
                String dayTime = cruiseCarOrder.getDayTime();

                if(StrUtil.isNotBlank(dayNum) && StrUtil.isNotBlank(dealTime) && dealTime.length() >= 17 && StrUtil.isNotBlank(dayTime) && dayTime.length()==6){
                    if(dealTime.indexOf(".")!=-1){
                        dealTime = dealTime.substring(0,dealTime.indexOf("."));
                    }
                    Date datedealTime = DateUtil.parse(dealTime, "yyyy-MM-dd HH:mm:ss");
                    String formatdealTime  = DateUtil.format(datedealTime, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setDealTime(formatdealTime);
                    String yesterdayStr = "";
                    if(Integer.valueOf(dayNum) > 1){
                        //常用偏移，结果：2017-03-04 22:33:23
                        DateTime yesterday = DateUtil.offsetDay(datedealTime, -1);
                        yesterdayStr  = DateUtil.format(yesterday, "yyyy-MM-dd");
                    }else{
                        yesterdayStr = DateUtil.format(datedealTime, "yyyy-MM-dd");
                    }
                    Date datedayTime = DateUtil.parse(dayTime,"HHmmss");
                    dayTime =  yesterdayStr + " "+DateUtil.format(datedayTime, "HH:mm:ss");
                    cruiseCarOrder.setDayTime(dayTime);
                }


                //应收金额
                String amountRec = cruiseCarOrder.getAmountRec();
                if(StrUtil.isNotBlank(amountRec)){
                    cruiseCarOrder.setAmountRec(String.valueOf(NumberUtil.round((Double.valueOf(amountRec)/100),2)));
                }
                //单价
                String price = cruiseCarOrder.getPrice();
                if(StrUtil.isNotBlank(price)){
                    cruiseCarOrder.setPrice(String.valueOf(NumberUtil.round((Double.valueOf(price)/100),2)));
                }
                //创建时间
                String createdate = cruiseCarOrder.getCreatedate();
                if(StrUtil.isNotBlank(createdate)){
                    if(createdate.indexOf(".")!=-1){
                        createdate = createdate.substring(0,createdate.indexOf("."));
                    }
                    Date datecreatedate = DateUtil.parse(createdate, "dd/MM/yyyy HH:mm:ss");
                    String formatcreatedate = DateUtil.format(datecreatedate, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setCreatedate(formatcreatedate);
                }

                //更新时间
                String updatedate = cruiseCarOrder.getUpdatedate();
                if(StrUtil.isNotBlank(updatedate)){
                    if(updatedate.indexOf(".")!=-1){
                        updatedate = updatedate.substring(0,updatedate.indexOf("."));
                    }
                    Date dateupdatedate = DateUtil.parse(createdate, "dd/MM/yyyy HH:mm:ss");
                    String formatupdatedate = DateUtil.format(dateupdatedate, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setUpdatedate(formatupdatedate);
                }


                cruiseCarOrder.setInDAte(now);
                cruiseCarOrderList.add(cruiseCarOrder);
            }
            Console.log("——导入巡游车订单信息——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
            iCruiseCarOrderService.saveOrUpdateBatch(cruiseCarOrderList);
            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("导入巡游车订单信息成功");
            log.setDataCount(count);
            Console.log("——导入巡游车订单信息成功——导入数量" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数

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

    //获取巡游车订单接口
    @RequestMapping("/ImportCoachMessage")
    public void ImportCoachMessage() {
        TimeInterval timer = DateUtil.timer();
        String now = DateUtil.now();
        SysLog log = new SysLog();
        log.setInterfaceName("获取巡游车导入订单");
        log.setInterfaceNameUrl("/cruiseCarOrder/ImportCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        String GetCruiseCarOrder_FILE_PATH;
        try {
            String ImportCoachMessage_File = iSysConfigService.getValueforName("ImportCoachMessage_File");

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + ImportCoachMessage_File);
            final List<CruiseCarOrderModel> Vehicleresult = reader.read(ResourceUtil.getReader(ImportCoachMessage_File, CharsetUtil.CHARSET_UTF_8), CruiseCarOrderModel.class);

            List<List<CruiseCarOrder>> orderListResult = new ArrayList<>();
            List<CruiseCarOrder> orderList = new ArrayList<>();
            int count = 0;
            Map<String,String> dataidmap = new HashMap();
            for (CruiseCarOrderModel model : Vehicleresult) {

                CruiseCarOrder cruiseCarOrder = new CruiseCarOrder();
                //copy导入文件值到 实体类
                BeanUtils.copyProperties(model, cruiseCarOrder);
                if(dataidmap.get(cruiseCarOrder.getId())!=null){
                    continue;
                }
                dataidmap.put(cruiseCarOrder.getId(),cruiseCarOrder.getId());
                count++;
                //交易金额
                String transAmount = cruiseCarOrder.getTransAmount();
                if(StrUtil.isNotBlank(transAmount)){
                    cruiseCarOrder.setTransAmount(String.valueOf((Integer.valueOf(transAmount)/100)));
                }
                //上车天数，1为跨天
                String dayNum = cruiseCarOrder.getDayNum();

                //下车时间
                String dealTime = cruiseCarOrder.getDealTime();

                //上车时间
                String dayTime = cruiseCarOrder.getDayTime();

                if(StrUtil.isNotBlank(dayNum) && StrUtil.isNotBlank(dealTime) && dealTime.length() >= 17 && StrUtil.isNotBlank(dayTime) && dayTime.length()==6){
                    Date datedealTime = DateUtil.parse(dealTime, "yyyy-MM-dd HH:mm:ss");
                    String formatdealTime  = DateUtil.format(datedealTime, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setDealTime(formatdealTime);
                    String yesterdayStr = "";
                    if(Integer.valueOf(dayNum) > 1){
                        //常用偏移，结果：2017-03-04 22:33:23
                        DateTime yesterday = DateUtil.offsetDay(datedealTime, -1);
                        yesterdayStr  = DateUtil.format(yesterday, "yyyy-MM-dd");
                    }else{
                        yesterdayStr = DateUtil.format(datedealTime, "yyyy-MM-dd");
                    }
                    Date datedayTime = DateUtil.parse(dayTime,"HHmmss");
                    dayTime =  yesterdayStr + " "+DateUtil.format(datedayTime, "HH:mm:ss");
                    cruiseCarOrder.setDayTime(dayTime);
                }


                //应收金额
                String amountRec = cruiseCarOrder.getAmountRec();
                if(StrUtil.isNotBlank(amountRec)){
                    cruiseCarOrder.setAmountRec(String.valueOf(NumberUtil.round((Double.valueOf(amountRec)/100),2)));
                }
                //单价
                String price = cruiseCarOrder.getPrice();
                if(StrUtil.isNotBlank(price)){
                    cruiseCarOrder.setPrice(String.valueOf(NumberUtil.round((Double.valueOf(price)/100),2)));
                }
                //创建时间
                String createdate = cruiseCarOrder.getCreatedate();
                if(StrUtil.isNotBlank(createdate)){
                    Date datecreatedate = DateUtil.parse(createdate, "dd/MM/yyyy HH:mm:ss");
                    String formatcreatedate = DateUtil.format(datecreatedate, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setCreatedate(formatcreatedate);
                }

                //更新时间
                String updatedate = cruiseCarOrder.getUpdatedate();
                if(StrUtil.isNotBlank(updatedate)){
                    Date dateupdatedate = DateUtil.parse(createdate, "dd/MM/yyyy HH:mm:ss");
                    String formatupdatedate = DateUtil.format(dateupdatedate, "yyyy-MM-dd HH:mm:ss");
                    cruiseCarOrder.setUpdatedate(formatupdatedate);
                }


                cruiseCarOrder.setInDAte(now);
                orderList.add(cruiseCarOrder);
                if (orderList.size() == 10000) {
                    orderListResult.add(orderList);
                    orderList = new ArrayList<>();
                    Console.log("——导入巡游车订单——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                }
            }
            orderListResult.add(orderList);

            if(count>0){
                Console.log("——导入巡游车订单接口——准备入库数据量" + count);
                boolean result = true;
                for (List<CruiseCarOrder> cruiseCarOrder:orderListResult) {
                    result = iCruiseCarOrderService.saveOrUpdateBatch(cruiseCarOrder);
                }
                if (result) {
                    Console.log("——导入巡游车订单接口——导入成功" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
                    log.setContent("导入失败");
                    log.setCode(ResultEnum.FAIL.getCode());
                    log.setDataCount(0);
                }
            } else {
                Console.log("无数据" + timer.interval()/1000 + "秒_____" + timer.intervalMinute());//花费分钟数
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
}
