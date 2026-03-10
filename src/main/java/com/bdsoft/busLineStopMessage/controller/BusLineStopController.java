package com.bdsoft.busLineStopMessage.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.busLineStopMessage.entity.BusLineStopMessage;
import com.bdsoft.busLineStopMessage.model.BusLineStopThread;
import com.bdsoft.busLineStopMessage.service.BusStopService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @program: scheduling
 * @description: 公交线路站点数据接入
 * @author: gyq
 * @create: 2022-03-23 16:32
 **/
@RestController
@RequestMapping("/busLinStop")
public class BusLineStopController {

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private BusStopService busStopService;



    public void timedTask() {
        Console.log("………………公交线路站点定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getBusLocalUrl");
        Console.log("公交线路站点信息接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    @RequestMapping("/getBusLinStopMessage")
    public void getBusLineStopMessage() throws InterruptedException {
        SysLog log = new SysLog();
        log.setInterfaceName("公交线路站点信息接口");
        log.setInterfaceNameUrl("/busLinStop/getBusLinStopMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //获取下载路径
            String getBusLineStopMessageUrl = iSysConfigService.getValueforName("getBusLineStopMessageUrl");
            //获取临时文件存放路经
            String getBusLineStopNumber_FILE_PATH = iSysConfigService.getValueforName("getBusLineStopNumber_FILE_PATH");

    //        删除临时文件
            FileUtil.del(getBusLineStopNumber_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getBusLineStopMessageUrl, FileUtil.file(getBusLineStopNumber_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("公交线路站点信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + getBusLineStopNumber_FILE_PATH);
            final List<BusLineStopThread> transitVehicleLinetresult = reader.read(ResourceUtil.getReader(getBusLineStopNumber_FILE_PATH, CharsetUtil.CHARSET_GBK), BusLineStopThread.class);
            Console.log("文件读取数据条数" + transitVehicleLinetresult.size());
            //创建实体类list集合，
            List<BusLineStopMessage> busLineStopMessageList = new ArrayList<BusLineStopMessage>();
            //遍历临时文件
            for (BusLineStopThread model : transitVehicleLinetresult) {

                BusLineStopMessage busLineStopMessage = new BusLineStopMessage();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, busLineStopMessage);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    busLineStopMessage.setUpdateDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                //实体类添加到集合
                busLineStopMessageList.add(busLineStopMessage);
            }

            boolean result = false;
            Console.log("获取公交线路站点信息条数-longdistanceCarList:" + busLineStopMessageList.size());
            if (busLineStopMessageList.size() > 0) {
                //保存或者更新数据
                result = busStopService.saveOrUpdateBatch(busLineStopMessageList, busLineStopMessageList.size());
                if (result) {
                    Console.log("获取公交线路站点信息请求成功 数据更新" + busLineStopMessageList.size() + " 条");
                    log.setDataCount(busLineStopMessageList.size());
                    log.setContent("公交线路站点信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("公交线路站点信息请求失败");
                    log.setContent("公交线路站点信息保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }
        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }

    }

    @RequestMapping("/importBusLineStopMessage")
    public void importBusLineStopMessage(){
        SysLog log = new SysLog();
        log.setInterfaceName("导入公交线路站点信息接口");
        log.setInterfaceNameUrl("/busLinStop/importBusLineStopMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //导入文件路径
            String ImportBusLineStopMessage_FILE_PATH = iSysConfigService.getValueforName("ImportBusLineStopMessage_FILE_PATH");

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + ImportBusLineStopMessage_FILE_PATH);
            final List<BusLineStopThread> transitVehicleLinetresult = reader.read(ResourceUtil.getReader(ImportBusLineStopMessage_FILE_PATH, CharsetUtil.CHARSET_UTF_8), BusLineStopThread.class);
            Console.log("文件读取数据条数" + transitVehicleLinetresult.size());
            //创建实体类list集合，
            List<BusLineStopMessage> busLineStopMessageList = new ArrayList<BusLineStopMessage>();
            //遍历临时文件
            for (BusLineStopThread model : transitVehicleLinetresult) {

                BusLineStopMessage busLineStopMessage = new BusLineStopMessage();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, busLineStopMessage);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    busLineStopMessage.setUpdateDate(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                //实体类添加到集合
                busLineStopMessageList.add(busLineStopMessage);
            }

            boolean result = false;
            Console.log("获取公交线路站点信息条数-longdistanceCarList:" + busLineStopMessageList.size());
            if (busLineStopMessageList.size() > 0) {
                //保存或者更新数据
                result = busStopService.saveOrUpdateBatch(busLineStopMessageList, busLineStopMessageList.size());
                if (result) {
                    Console.log("获取公交线路站点信息请求成功 数据更新" + busLineStopMessageList.size() + " 条");
                    log.setDataCount(busLineStopMessageList.size());
                    log.setContent("公交线路站点信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("公交线路站点信息请求失败");
                    log.setContent("公交线路站点信息保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
            }
        }catch (Exception e){
            e.printStackTrace();
            log.setContent("程序异常:" + e.getMessage());
            log.setDataCount(0);
            log.setCode(ResultEnum.FAIL.getCode());
        }finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }

    }
}
