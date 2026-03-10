package com.bdsoft.longDistanceCarFare.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.longDistanceCar.entity.LongdistanceCar;
import com.bdsoft.longDistanceCar.model.LongdistanceCarModel;
import com.bdsoft.longDistanceCar.service.ILongdistanceCarService;
import com.bdsoft.longDistanceCarFare.entity.LongdistanceCarFare;
import com.bdsoft.longDistanceCarFare.model.LongdistanceCarFareModel;
import com.bdsoft.longDistanceCarFare.service.ILongdistanceCarFareService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 * 长途汽车票务数据表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-13
 */
@RestController
@RequestMapping("/longdistanceCarFare")
public class LongdistanceCarFareController {
    @Autowired
    private ILongdistanceCarFareService iLongdistanceCarFareService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………长途汽车票务数据信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getLongdistanceCarFare");
        Console.log("长途汽车票务数据信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }


    @RequestMapping("/setLongdistanceCarFare")
    public void setLongdistanceCarFare(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取长途汽车票务数据");
        log.setInterfaceNameUrl("/longdistanceCarFare/setLongdistanceCarFare");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途汽车票务接口路径
            String getLongdistanceCarFare_Url = iSysConfigService.getValueforName("getLongdistanceCarFare_Url");
            //长途汽车票务csv文件本地临时路径
            String GetLongdistanceCarFare_PATH = iSysConfigService.getValueforName("GetLongdistanceCarFare_PATH");

            Console.log("获取长途汽车票务数据one_URL：" + getLongdistanceCarFare_Url);
            //删除临时文件
            FileUtil.del(GetLongdistanceCarFare_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getLongdistanceCarFare_Url, FileUtil.file(GetLongdistanceCarFare_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("获取长途汽车票务数据文件存放位置" + GetLongdistanceCarFare_PATH);
            final List<LongdistanceCarFareModel> longdistanceCarFareModelList = reader.read(ResourceUtil.getReader(GetLongdistanceCarFare_PATH, CharsetUtil.CHARSET_GBK), LongdistanceCarFareModel.class);
            Console.log("获取长途汽车票务数据文件读取数据条数" + longdistanceCarFareModelList.size());

            //创建实体类list集合，
            List<LongdistanceCarFare> longdistanceCarFareList = new ArrayList<LongdistanceCarFare>();

            Map<String,LongdistanceCarFare> map=new HashMap<>();
            //遍历临时文件一
            for (LongdistanceCarFareModel carFareModel : longdistanceCarFareModelList) {
                LongdistanceCarFare longdistanceCarFare = new LongdistanceCarFare();

                //copy文件的值到实体类
                BeanUtils.copyProperties(carFareModel, longdistanceCarFare);
                map.put(longdistanceCarFare.getTicketid(),longdistanceCarFare);
            }
            for (String key : map.keySet()) {
                longdistanceCarFareList.add(map.get(key));
            }
            System.out.println("过滤后长途汽车票务数据条数:"+longdistanceCarFareList.size());
            boolean result = false;
            Console.log("获取长途汽车票务数据条数-longdistanceCarList:" + longdistanceCarFareList.size());
            if (longdistanceCarFareList.size() > 0) {
                //保存或者更新数据
                result = iLongdistanceCarFareService.saveOrUpdateBatch(longdistanceCarFareList, longdistanceCarFareList.size());
                if (result) {
                    Console.log("获取长途汽车票务数据信息请求成功 数据更新" + longdistanceCarFareList.size() + " 条");
                    log.setDataCount(longdistanceCarFareList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取长途汽车票务数据保存成功");
                } else {
                    Console.log("获取长途汽车票务数据请求失败");
                    log.setContent("获取长途汽车票务数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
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
            iSysLogService.save(log);
        }
    }

    @RequestMapping("/importLongdistanceCarFare")
    public void importLongdistanceCarFare(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取长途汽车票务数据");
        log.setInterfaceNameUrl("/longdistanceCarFare/setLongdistanceCarFare");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {

            //长途汽车票务csv文件本地临时路径
            String GetLongdistanceCarFare_PATH = iSysConfigService.getValueforName("importLongdistanceCarFare_PATH");

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("获取长途汽车票务数据文件存放位置" + GetLongdistanceCarFare_PATH);
            final List<LongdistanceCarFareModel> longdistanceCarFareModelList = reader.read(ResourceUtil.getReader(GetLongdistanceCarFare_PATH, CharsetUtil.CHARSET_GBK), LongdistanceCarFareModel.class);
            Console.log("获取长途汽车票务数据文件读取数据条数" + longdistanceCarFareModelList.size());

            //创建实体类list集合，
            List<LongdistanceCarFare> longdistanceCarFareList = new ArrayList<LongdistanceCarFare>();

            Map<String,LongdistanceCarFare> map=new HashMap<>();
            //遍历临时文件一
            for (LongdistanceCarFareModel carFareModel : longdistanceCarFareModelList) {
                LongdistanceCarFare longdistanceCarFare = new LongdistanceCarFare();

                //copy文件的值到实体类
                BeanUtils.copyProperties(carFareModel, longdistanceCarFare);
                map.put(longdistanceCarFare.getTicketid(),longdistanceCarFare);
            }
            for (String key : map.keySet()) {
                longdistanceCarFareList.add(map.get(key));
            }
            System.out.println("过滤后长途汽车票务数据条数:"+longdistanceCarFareList.size());
            boolean result = false;
            Console.log("获取长途汽车票务数据条数-longdistanceCarList:" + longdistanceCarFareList.size());
            if (longdistanceCarFareList.size() > 0) {
                //保存或者更新数据
                result = iLongdistanceCarFareService.saveOrUpdateBatch(longdistanceCarFareList, longdistanceCarFareList.size());
                if (result) {
                    Console.log("获取长途汽车票务数据信息请求成功 数据更新" + longdistanceCarFareList.size() + " 条");
                    log.setDataCount(longdistanceCarFareList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取长途汽车票务数据保存成功");
                } else {
                    Console.log("获取长途汽车票务数据请求失败");
                    log.setContent("获取长途汽车票务数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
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
            iSysLogService.save(log);
        }
    }
}
