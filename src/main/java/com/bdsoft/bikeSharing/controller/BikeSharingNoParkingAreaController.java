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
import com.bdsoft.bikeSharing.entity.BikeSharingEnterprise;
import com.bdsoft.bikeSharing.entity.BikeSharingNoParkingArea;
import com.bdsoft.bikeSharing.model.BikeSharingEnterpriseModel;
import com.bdsoft.bikeSharing.model.BikeSharingNoParkingAreaModel;
import com.bdsoft.bikeSharing.service.IBikeSharingNoParkingAreaService;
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
 * 共享单车禁停区信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-03
 */
@RestController
@RequestMapping("/bikeSharingNoParkingArea")
public class BikeSharingNoParkingAreaController {
    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IBikeSharingNoParkingAreaService iBikeSharingNoParkingAreaService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………共享单车禁停区信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getBikeSharingNoParkingArea");
        Console.log("共享单车禁停区信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入共享单车禁停区信息
     */
    @RequestMapping("/setBikeSharingNoParkingArea")
    public void setBikeSharingNoParkingArea(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取共享单车禁停区信息");
        log.setInterfaceNameUrl("/bikeSharingNoParkingArea/setBikeSharingNoParkingArea");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //共享单车禁停区信息接口地址
            String GetBikeSharingNoParkingArea_URL = iSysConfigService.getValueforName("GetBikeSharingNoParkingArea_URL");
            //共享单车禁停区信息csv文件本地临时路径
            String GetBikeSharingNoParkingArea_FILE_PATH = iSysConfigService.getValueforName("GetBikeSharingNoParkingArea_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetBikeSharingNoParkingArea_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetBikeSharingNoParkingArea_URL, FileUtil.file(GetBikeSharingNoParkingArea_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("共享单车禁停区信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetBikeSharingNoParkingArea_FILE_PATH);
            final List<BikeSharingNoParkingAreaModel> bikeSharingEnterpriseResult = reader.read(ResourceUtil.getReader(GetBikeSharingNoParkingArea_FILE_PATH, CharsetUtil.CHARSET_UTF_8), BikeSharingNoParkingAreaModel.class);
            Console.log("文件读取数据条数" + bikeSharingEnterpriseResult.size());

            //创建实体类list集合，
            List<BikeSharingNoParkingArea> bikeSharingNoParkingAreaList = new ArrayList<BikeSharingNoParkingArea>();
            //遍历临时文件
            for (BikeSharingNoParkingAreaModel model : bikeSharingEnterpriseResult) {

                BikeSharingNoParkingArea bikeSharingEnterprise = new BikeSharingNoParkingArea();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, bikeSharingEnterprise);
//                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    bikeSharingEnterprise.setUpdateDate(CommonUtils.TimeDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                bikeSharingNoParkingAreaList.add(bikeSharingEnterprise);
            }
            boolean result = false;
            Console.log("获取共享单车商户数据信息条数-longdistanceCarList:" + bikeSharingNoParkingAreaList.size());
            if (bikeSharingNoParkingAreaList.size() > 0) {
                //保存或者更新数据
                result = iBikeSharingNoParkingAreaService.saveOrUpdateBatch(bikeSharingNoParkingAreaList, bikeSharingNoParkingAreaList.size());
                if (result) {
                    Console.log("获取共享单车商户数据请求成功 数据更新" + bikeSharingNoParkingAreaList.size() + " 条");
                    log.setDataCount(bikeSharingNoParkingAreaList.size());
                    log.setContent("共享单车商户数据信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("共享单车商户数据信息请求失败");
                    log.setContent("共享单车商户数据信息保存失败");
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
