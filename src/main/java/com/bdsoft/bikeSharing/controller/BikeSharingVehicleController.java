package com.bdsoft.bikeSharing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bikeSharing.entity.BikeSharingParkingArea;
import com.bdsoft.bikeSharing.entity.BikeSharingVehicle;
import com.bdsoft.bikeSharing.model.BikeSharingParkingAreaModel;
import com.bdsoft.bikeSharing.model.BikeSharingVehicleModel;
import com.bdsoft.bikeSharing.service.IBikeSharingParkingAreaService;
import com.bdsoft.bikeSharing.service.IBikeSharingVehicleService;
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
 * 共享自行车车辆基本信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@RestController
@RequestMapping("/bikeSharingVehicle")
public class BikeSharingVehicleController {

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IBikeSharingVehicleService iBikeSharingVehicleService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………共享自行车车辆基本信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getBikeSharingVehicle");
        Console.log("共享自行车车辆基本信息获取接口链接=="+url);
        HttpUtil.get(url);
    }
    @RequestMapping("/setBikeSharingVehicle")
    public void setBikeSharingVehicle(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取共享自行车车辆基本信息");
        log.setInterfaceNameUrl("/bikeSharingVehicle/setBikeSharingVehicle");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //共享自行车车辆基本信息数据接口地址
            String GetBikeSharingVehicle_URL = iSysConfigService.getValueforName("GetBikeSharingVehicle_URL");
            //共享自行车车辆基本信息csv文件本地临时路径
            String GetBikeSharingVehicle_FILE_PATH = iSysConfigService.getValueforName("GetBikeSharingVehicle_FILE_PATH");
//          删除临时文件
            FileUtil.del(GetBikeSharingVehicle_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetBikeSharingVehicle_URL, FileUtil.file(GetBikeSharingVehicle_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("共享自行车停放区信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetBikeSharingVehicle_FILE_PATH);
            final List<BikeSharingVehicleModel> bikeSharingVehicleModelRrsult = reader.read(ResourceUtil.getReader(GetBikeSharingVehicle_FILE_PATH, CharsetUtil.CHARSET_UTF_8), BikeSharingVehicleModel.class);
            Console.log("文件读取数据条数" + bikeSharingVehicleModelRrsult.size());
            //创建实体类list集合，
            List<BikeSharingVehicle> bikeSharingVehicleList = new ArrayList<BikeSharingVehicle>();
            //遍历临时文件
            for (BikeSharingVehicleModel model : bikeSharingVehicleModelRrsult) {

                BikeSharingVehicle bikeSharingVehicle = new BikeSharingVehicle();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, bikeSharingVehicle);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    bikeSharingVehicle.setUpdateDate(DateUtil.format(CommonUtils.TimeDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                bikeSharingVehicle.setUuid(IdUtil.simpleUUID());
                //实体类添加到集合
                bikeSharingVehicleList.add(bikeSharingVehicle);
            }
            boolean result = false;
            Console.log("获取共享自行车车辆基本信息条数-longdistanceCarList:" + bikeSharingVehicleList.size());
            if (bikeSharingVehicleList.size() > 0) {
                //bikeSharingParkingAreaList
                result = iBikeSharingVehicleService.saveOrUpdateBatch(bikeSharingVehicleList, bikeSharingVehicleList.size());
                if (result) {
                    Console.log("获取共享自行车车辆基本信息请求成功 数据更新" + bikeSharingVehicleList.size() + " 条");
                    log.setDataCount(bikeSharingVehicleList.size());
                    log.setContent("共享自行车车辆基本信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("共享自行车车辆基本信息请求失败");
                    log.setContent("共享自行车车辆基本信息保存失败");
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
