package com.bdsoft.commissionTransport.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.commissionTransport.entity.HazardousChemicalOrder;
import com.bdsoft.commissionTransport.model.ChemicalOderOne;
import com.bdsoft.commissionTransport.model.ChemicalOderTwo;
import com.bdsoft.commissionTransport.model.ImportHazardousChemicalOrder;
import com.bdsoft.commissionTransport.service.IHazardousChemicalOrderService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import com.google.common.base.Joiner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 * 化危电子运单 前端控制器
 * </p>
 *
 * @author xmz
 * @since 2022-01-20
 */
@RestController
@RequestMapping("/hazardousChemicalOrder")
public class HazardousChemicalOrderController {

    @Autowired
    public IHazardousChemicalOrderService hazardousChemicalOrderService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    public IHazardousChemicalOrderService chemicalOrderService;

    @Autowired
    ISysConfigService iSysConfigService;



    /*
    * 定时任务1
    * */
    public void timedTask() {
        Console.log("………………化危订单定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getHazardousChemicalOrder");
        Console.log("化危订单获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    /**
     * 获取电子订单接口
     */
    @RequestMapping("/getHazardousChemicalOrder")
    public void getHazardousChemicalOrder() {
        SysLog orderLog = new SysLog();
        orderLog.setInterfaceName("化危电子订单接口");
        orderLog.setInterfaceNameUrl("/hazardousChemicalOrder/getHazardousChemicalOrder");
        orderLog.setType("外部接入数据程序监测内容");
        orderLog.setStartTime(new Date());
        try {
            String GetOrderURL_one = iSysConfigService.getValueforName("GetHazardousChemicalOrder_one");
//            String GetOrderURL_one = "http://172.26.53.33:2003/file?login=zfzd_sq_1&api=5b7ea7de738011ecbbe5fa163e13fddb";

            String GetOrderURL_two = iSysConfigService.getValueforName("GetHazardousChemicalOrder_two");
//            String GetOrderURL_two="http://172.26.53.33:2003/file?login=zfzd_sq_1&api=448b65a474e811ecbbe5fa163e13fddb";
            String GetOrderFILE_ONE_PATH = iSysConfigService.getValueforName("GetHazardousChemicalOrder_FILE_ONE_PATH");

            String GetOrderFILE_TWO_PATH = iSysConfigService.getValueforName("GetHazardousChemicalOrder_FILE_TWO_PATH");

            //设置存放接口二的map 方便之后拼接
            Map<String, ChemicalOderTwo> twoMap = new HashMap<String, ChemicalOderTwo>();

            //存放log
            List<String> loglist = new ArrayList<>();
            //当返回size为0 时停留一秒继续请求
            Console.log("获取化危电子订单接口one_URL：" + GetOrderURL_one);
            Console.log("获取化危电子订单文件ONE_PATH：" + GetOrderFILE_ONE_PATH);
//            //删除临时文件
            FileUtil.del(GetOrderFILE_ONE_PATH);
//            请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetOrderURL_one, FileUtil.file(GetOrderFILE_ONE_PATH));
            Console.log("获取化危电子订单One_Download size: " + reslutOneSize);//104654
            if(reslutOneSize == 0){
                orderLog.setCode(ResultEnum.SUCCESS.getCode());
                orderLog.setContent("文件数据量为0");
                orderLog.setDataCount(0);
                return;
            }
            Console.log("获取化危电子订单接口two_URL：" + GetOrderURL_two);
            //删除临时文件
            FileUtil.del(GetOrderFILE_TWO_PATH);
            //请求文件下载到临时文件
            long reslutTwoSize = HttpUtil.downloadFile(GetOrderURL_two, FileUtil.file(GetOrderFILE_TWO_PATH));
            if(reslutTwoSize == 0){
                orderLog.setCode(ResultEnum.FAIL.getCode());
                orderLog.setContent("请求文件下载到临时文件失败");
                orderLog.setDataCount(0);
                return;
            }
            Console.log("获取化危电子订单Two_Download size: " + reslutTwoSize);//104654
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件一、二
            Console.log("文件1存放位置"+GetOrderFILE_ONE_PATH);
            Console.log("文件2存放位置"+GetOrderFILE_TWO_PATH);
            final List<ChemicalOderOne> oderOneresult = reader.read(ResourceUtil.getReader(GetOrderFILE_ONE_PATH, CharsetUtil.CHARSET_GBK), ChemicalOderOne.class);
            Console.log("文件1读取数据条数"+oderOneresult.size());
            final List<ChemicalOderTwo> oderTworesult = reader.read(ResourceUtil.getReader(GetOrderFILE_TWO_PATH, CharsetUtil.CHARSET_GBK), ChemicalOderTwo.class);
            Console.log("文件2读取数据条数"+oderTworesult.size());

            //遍历临时文件二 保存到map
            for (ChemicalOderTwo chemicalOderTwo : oderTworesult) {
                twoMap.put(chemicalOderTwo.getID(), chemicalOderTwo);
            }
            //创建订单实体类list集合，
            List<HazardousChemicalOrder> hazardousChemicalOrderList = new ArrayList<HazardousChemicalOrder>();
            //遍历临时文件一
            for (ChemicalOderOne chemicalOderOne : oderOneresult) {
                HazardousChemicalOrder hazardousChemicalOrder = new HazardousChemicalOrder();
                //判断是否之前抽取过
//                if (redisUtil.get(chemicalOderOne.getId()) != null) {
//                    continue;
//                }
                //copy文件一的值到实体类
                BeanUtils.copyProperties(chemicalOderOne, hazardousChemicalOrder);
                hazardousChemicalOrder.setWarehousingTime(new Date());
                //如果文件二有值也copy到实体类
                if (twoMap.get(chemicalOderOne.getId()) != null) {
                    BeanUtils.copyProperties(twoMap.get(chemicalOderOne.getId()), hazardousChemicalOrder);
                }
                //实体类添加到集合
                hazardousChemicalOrderList.add(hazardousChemicalOrder);
                loglist.add(hazardousChemicalOrder.getId());
                //本次抽取数据放入缓存，设置失效时间为3天
//                redisUtil.set(chemicalOderOne.getId(), chemicalOderOne.getId(), 259200);
            }
            boolean result = false;
            Console.log("数据条数-hazardousChemicalOrderList:"+hazardousChemicalOrderList.size());
            if (hazardousChemicalOrderList.size() > 0) {
                //保存或者更新数据
                result = hazardousChemicalOrderService.saveOrUpdateBatch(hazardousChemicalOrderList, hazardousChemicalOrderList.size());
                if (result) {
                    Console.log("请求成功 数据更新" + hazardousChemicalOrderList.size() + " 条");
                    orderLog.setContent(Joiner.on(",").join(loglist));
                    orderLog.setDataCount(hazardousChemicalOrderList.size());
                    orderLog.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("请求失败");
                    orderLog.setContent("数据保存失败");
                    orderLog.setDataCount(0);
                    orderLog.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                orderLog.setContent("无数据更新");
                orderLog.setDataCount(0);
                orderLog.setCode(ResultEnum.SUCCESS.getCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
            orderLog.setContent("程序异常:" + e.getMessage());
            orderLog.setDataCount(0);
            orderLog.setCode(ResultEnum.FAIL.getCode());

        }finally {
            orderLog.setCreateTime(new Date());
            orderLog.setEndTime(new Date());
            //保存日志
            iSysLogService.save(orderLog);
        }
    }


    /**
     * 导入电子订单接口
     */
    @RequestMapping("/setHazardousChemicalOrder")
    @Transactional
    public void setHazardousChemicalOrder() {
        TimeInterval timer = DateUtil.timer();
        SysLog orderLog = new SysLog();
        orderLog.setInterfaceName("导入电子订单接口");
        orderLog.setInterfaceNameUrl("/hazardousChemicalOrder/setHazardousChemicalOrder");
        orderLog.setType("外部接入数据程序监测内容");
        orderLog.setStartTime(new Date());
        try {
//            String SetOrderFILE_PATH = iSysConfigService.getValueforName("SetHazardousChemicalOrder_FILE_PATH");
//            String SetOrderFILE_PATH_TWO = iSysConfigService.getValueforName("SetHazardousChemicalOrder_FILE_PATH_TWO");

            String SetOrderFILE_PATH = "E:\\xmz_work\\工作\\北大\\2交通委执法总队项目\\01综合查询接口\\1.化危电子运单\\0000\\危险货物运输电子运单信息 (4).csv";
            String SetOrderFILE_PATH_TWO = "E:\\xmz_work\\工作\\北大\\2交通委执法总队项目\\01综合查询接口\\1.化危电子运单\\0000\\危险货物运输电子运单信息 补充.csv";

            //创建订单实体类list集合，
            List<List<HazardousChemicalOrder>> lists = new ArrayList<List<HazardousChemicalOrder>>();
            List<HazardousChemicalOrder> hazardousChemicalOrderList = new ArrayList<HazardousChemicalOrder>();
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取导入文件
            final List<ImportHazardousChemicalOrder> oderOneresult = reader.read(ResourceUtil.getReader(SetOrderFILE_PATH, CharsetUtil.CHARSET_GBK), ImportHazardousChemicalOrder.class);
            Console.log("——导入电子订单接口——读取CSV完成——" + timer.interval() + "毫秒_____" + timer.intervalMinute());//花费分钟数

            //读取导入文件2
            final List<ChemicalOderTwo> oderTworesult = reader.read(ResourceUtil.getReader(SetOrderFILE_PATH_TWO, CharsetUtil.CHARSET_GBK), ChemicalOderTwo.class);
            Console.log("——导入电子订单接口——读取CSV2完成——" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
            Map<String,String> oderTworesultMap = new HashMap<>();
            for (ChemicalOderTwo chemicalOderTwo: oderTworesult) {
                oderTworesultMap.put(chemicalOderTwo.getID(),chemicalOderTwo.getGoodsInfoJson());
            }

            Map<String,String> ImportHazardousChemicalOrderIds = new HashMap<>();

            //遍历导入文件
            int count = 0;
            for (ImportHazardousChemicalOrder order : oderOneresult) {
                count++;
                if (StrUtil.isNotEmpty(ImportHazardousChemicalOrderIds.get(order.getId()))){
                    continue;
                }

                HazardousChemicalOrder hazardousChemicalOrder = new HazardousChemicalOrder();
                //copy导入文件值到 实体类
                BeanUtils.copyProperties(order, hazardousChemicalOrder);
                hazardousChemicalOrder.setGoodsInfoJson(oderTworesultMap.get(hazardousChemicalOrder.getId()));
                hazardousChemicalOrderList.add(hazardousChemicalOrder);
                if (hazardousChemicalOrderList.size() == 10000) {
                    lists.add(hazardousChemicalOrderList);
                    hazardousChemicalOrderList =new ArrayList<>();
                    Console.log("——导入电子订单接口——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                } else if (count == oderOneresult.size()) {
                    lists.add(hazardousChemicalOrderList);
                    Console.log("——导入电子订单接口——遍历CSV文件数量，复制对象：" + count + "____" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                }
                ImportHazardousChemicalOrderIds.put(order.getId(),order.getId());
            }

            if (count > 0) {
                Console.log("——导入电子订单接口——准备入库数据量" + count);

                //保存或更新到数据库
                Boolean result = true;
                for (List<HazardousChemicalOrder> list : lists) {
                    if (result) {
                        result = hazardousChemicalOrderService.saveOrUpdateBatch(list, list.size());
                        Console.log("——导入电子订单接口——已导入数据" + list.size() + "   耗时" + timer.interval() + "毫秒_____" + timer.intervalMinute());//花费分钟数
                    }
                }

                if (result) {
                    Console.log("——导入电子订单接口——导入成功" + timer.interval() + "毫秒_____" + timer.intervalMinute());//花费分钟数
                    orderLog.setContent("导入成功");
                    orderLog.setCode(ResultEnum.SUCCESS.getCode());
                    orderLog.setDataCount(count);
                } else {
                    Console.log("导入失败" + timer.interval() + "毫秒_____" + timer.intervalMinute());//花费分钟数
                    orderLog.setContent("导入失败");
                    orderLog.setCode(ResultEnum.FAIL.getCode());
                    orderLog.setDataCount(0);
                }
            } else {
                Console.log("无数据" + timer.interval() + "秒_____" + timer.intervalMinute());//花费分钟数
                orderLog.setContent("无数据");
                orderLog.setCode(ResultEnum.SUCCESS.getCode());
                orderLog.setDataCount(0);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Console.log("导入失败" + timer.intervalMinute());//花费分钟数
            orderLog.setContent("程序异常:" + e.getMessage());
            orderLog.setDataCount(0);
            orderLog.setCode(ResultEnum.FAIL.getCode());
        }finally {
            orderLog.setCreateTime(new Date());
            orderLog.setEndTime(new Date());
            //保存日志
            iSysLogService.save(orderLog);
        }

    }



}
