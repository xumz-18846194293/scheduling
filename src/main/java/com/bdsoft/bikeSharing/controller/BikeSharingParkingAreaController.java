package com.bdsoft.bikeSharing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.bikeSharing.entity.BikeSharingParkingArea;
import com.bdsoft.bikeSharing.model.BikeSharingParkingAreaModel;
import com.bdsoft.bikeSharing.service.IBikeSharingParkingAreaService;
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
 * 共享自行车停放区信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@RestController
@RequestMapping("/bikeSharingParkingArea")
public class BikeSharingParkingAreaController {

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IBikeSharingParkingAreaService iBikeSharingParkingAreaService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………共享自行车停放区信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getBikeSharingParkingArea");
        Console.log("共享自行车停放区信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入共享自行车停放区信息数据
     */
    @RequestMapping("/SetBikeSharingParkingArea")
    public void SetBikeSharingParkingArea(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取共享自行车停放区信息");
        log.setInterfaceNameUrl("/bikeSharingParkingArea/SetBikeSharingParkingArea");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //共享自行车停放区信息数据接口地址
            String GetBikeSharingParkingArea_URL = iSysConfigService.getValueforName("GetBikeSharingParkingArea_URL");
            //共享自行车停放区信息csv文件本地临时路径
            String GetBikeSharingParkingArea_FILE_PATH = iSysConfigService.getValueforName("GetBikeSharingParkingArea_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetBikeSharingParkingArea_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetBikeSharingParkingArea_URL, FileUtil.file(GetBikeSharingParkingArea_FILE_PATH));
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
            Console.log("文件存放位置" + GetBikeSharingParkingArea_FILE_PATH);
            final List<BikeSharingParkingAreaModel> bikeSharingParkingAreaResult = reader.read(ResourceUtil.getReader(GetBikeSharingParkingArea_FILE_PATH, CharsetUtil.CHARSET_UTF_8), BikeSharingParkingAreaModel.class);
            Console.log("文件读取数据条数" + bikeSharingParkingAreaResult.size());

            //创建实体类list集合，
            List<BikeSharingParkingArea> bikeSharingParkingAreaList = new ArrayList<BikeSharingParkingArea>();
            //遍历临时文件
            for (BikeSharingParkingAreaModel model : bikeSharingParkingAreaResult) {

                BikeSharingParkingArea bikeSharingParkingArea = new BikeSharingParkingArea();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, bikeSharingParkingArea);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    bikeSharingParkingArea.setUpdateDate(DateUtil.format(CommonUtils.TimeDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                //实体类添加到集合
                bikeSharingParkingAreaList.add(bikeSharingParkingArea);
            }
            boolean result = false;
            Console.log("获取共享单车商户数据信息条数-longdistanceCarList:" + bikeSharingParkingAreaList.size());
            if (bikeSharingParkingAreaList.size() > 0) {
                //bikeSharingParkingAreaList
                result = iBikeSharingParkingAreaService.saveOrUpdateBatch(bikeSharingParkingAreaList, bikeSharingParkingAreaList.size());
                if (result) {
                    Console.log("获取共享单车商户数据请求成功 数据更新" + bikeSharingParkingAreaList.size() + " 条");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("共享单车商户数据信息保存成功");
                    log.setDataCount(bikeSharingParkingAreaList.size());
                } else {
                    Console.log("共享单车商户数据信息请求失败");
                    log.setCode(ResultEnum.FAIL.getCode());
                    log.setContent("共享单车商户数据信息保存失败");
                    log.setDataCount(0);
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
