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
import com.bdsoft.busLineStopMessage.entity.TransitVehicleLine;
import com.bdsoft.busLineStopMessage.model.TransitVehicleLineModel;
import com.bdsoft.busLineStopMessage.service.ITransitVehicleLineService;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingVehicle;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingVehicleModel;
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
 * <p>
 * 公交车辆线路关联数据表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-14
 */
@RestController
@RequestMapping("/transitVehicleLine")
public class TransitVehicleLineController {

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private ITransitVehicleLineService iTransitVehicleLineService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………公交车辆线路关联数据信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getTransitVehicleLine");
        Console.log("公交车辆线路关联数据信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入公交车辆线路关联数据信息
     */
    @RequestMapping("/setTransitVehicleLine")
    public void setTransitVehicleLine(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取公交车辆线路关联数据信息");
        log.setInterfaceNameUrl("/transitVehicleLine/setTransitVehicleLine");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //公交车辆线路关联数据信息接口地址
            String GetTransitVehicleLine_URL = iSysConfigService.getValueforName("GetTransitVehicleLine_URL");
            //公交车辆线路关联数据信息csv文件本地临时路径
            String GetTransitVehicleLine_FILE_PATH = iSysConfigService.getValueforName("GetTransitVehicleLine_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetTransitVehicleLine_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetTransitVehicleLine_URL, FileUtil.file(GetTransitVehicleLine_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("公交车辆线路关联数据信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetTransitVehicleLine_FILE_PATH);
            final List<TransitVehicleLineModel> transitVehicleLinetresult = reader.read(ResourceUtil.getReader(GetTransitVehicleLine_FILE_PATH, CharsetUtil.CHARSET_UTF_8), TransitVehicleLineModel.class);
            Console.log("文件读取数据条数" + transitVehicleLinetresult.size());

            //创建实体类list集合，
            List<TransitVehicleLine> transitVehicleLineList = new ArrayList<TransitVehicleLine>();
            //遍历临时文件
            for (TransitVehicleLineModel model : transitVehicleLinetresult) {

                TransitVehicleLine transitVehicleLine = new TransitVehicleLine();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, transitVehicleLine);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    transitVehicleLine.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                transitVehicleLineList.add(transitVehicleLine);
            }

            boolean result = false;
            Console.log("获取公交车辆线路关联数据信息条数-longdistanceCarList:" + transitVehicleLineList.size());
            if (transitVehicleLineList.size() > 0) {
                //保存或者更新数据
                result = iTransitVehicleLineService.saveOrUpdateBatch(transitVehicleLineList, transitVehicleLineList.size());
                if (result) {
                    Console.log("获取公交车辆线路关联数据信息请求成功 数据更新" + transitVehicleLineList.size() + " 条");
                    log.setDataCount(transitVehicleLineList.size());
                    log.setContent("公交车辆线路关联数据信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("公交车辆线路关联数据信息请求失败");
                    log.setContent("公交车辆线路关联数据信息保存失败");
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
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }
    }
}
