package com.bdsoft.carBasicsMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.carBasicsMessage.entity.SdCdcxsjCljcxxb;
import com.bdsoft.carBasicsMessage.model.SdCdcxsjClijcxxbModel;
import com.bdsoft.carBasicsMessage.service.ISdCdcxsjCljcxxbService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import com.google.common.base.Joiner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 公交车辆基础信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@RestController
@RequestMapping("/sdCdcxsjCljcxxb")
public class SdCdcxsjCljcxxbController {

    @Autowired //注入公交车辆基础信息service层
    public ISdCdcxsjCljcxxbService iSdCdcxsjCljcxxbService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………公交车辆基础信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getVehicle");
        Console.log("公交车辆基础信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //公交车辆基础信息接口
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage() {
        SysLog YehuLog = new SysLog();
        YehuLog.setInterfaceName("公交车辆基础信息");
        YehuLog.setInterfaceNameUrl("/sdCdcxsjCljcxxb/getCoachMessage");
        YehuLog.setType("外部接入数据程序监测内容");
        YehuLog.setStartTime(new Date());
        String GetVehicleURL_PATH;
        try {
            String GetVehicleURL = iSysConfigService.getValueforName("GetVehicle_one");
            GetVehicleURL_PATH = iSysConfigService.getValueforName("GetVehicle_FILE_ONE_PATH");
            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("公交车辆基础信息one_URL：" + GetVehicleURL);
            //删除临时文件
            FileUtil.del(GetVehicleURL_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetVehicleURL, FileUtil.file(GetVehicleURL_PATH));
            if(reslutOneSize == 0){
                YehuLog.setCode(ResultEnum.SUCCESS.getCode());
                YehuLog.setContent("文件数据条数为0");
                YehuLog.setDataCount(0);
                return;
            }
            Console.log("公交车辆基础信息Download size: " + reslutOneSize);//104654

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("公交车辆基础信息文件存放位置" + GetVehicleURL_PATH);
            final List<SdCdcxsjClijcxxbModel> Vehicleresult = reader.read(ResourceUtil.getReader(GetVehicleURL_PATH, CharsetUtil.CHARSET_GBK), SdCdcxsjClijcxxbModel.class);
            Console.log("公交车辆基础信息文件读取数据条数" + Vehicleresult.size());

            //创建实体类list集合，
            List<SdCdcxsjCljcxxb> VehicleList = new ArrayList<SdCdcxsjCljcxxb>();
            //遍历临时文件一
            for (SdCdcxsjClijcxxbModel vehicleOne : Vehicleresult) {
                SdCdcxsjCljcxxb sdCdcxsjCljcxxb = new SdCdcxsjCljcxxb();


                //copy文件的值到实体类
                BeanUtils.copyProperties(vehicleOne, sdCdcxsjCljcxxb);
                //单独处理
                if (!vehicleOne.getCreatetime().isEmpty() && !"".equals(vehicleOne.getCreatetime())){
                    sdCdcxsjCljcxxb.setCreatetime(DateUtil.parse(vehicleOne.getCreatetime()));
                }
                //实体类添加到集合
                VehicleList.add(sdCdcxsjCljcxxb);
                loglist.add(String.valueOf(sdCdcxsjCljcxxb.getCkclid()));


            }
            boolean result = false;
            Console.log("公交车辆基础信息数据条数-VehicleList:" + VehicleList.size());
            if (VehicleList.size() > 0) {
                //保存或者更新数据
                result = iSdCdcxsjCljcxxbService.saveOrUpdateBatch(VehicleList, VehicleList.size());
                if (result) {
                    Console.log("公交车辆基础信息请求成功 数据更新" + VehicleList.size() + " 条");
                    YehuLog.setContent(Joiner.on(",").join(loglist));
                    YehuLog.setDataCount(VehicleList.size());
                    YehuLog.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("公交车辆基础信息请求失败");
                    YehuLog.setContent("公交车辆基础信息数据保存失败");
                    YehuLog.setDataCount(0);
                    YehuLog.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                YehuLog.setContent("无数据更新");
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
