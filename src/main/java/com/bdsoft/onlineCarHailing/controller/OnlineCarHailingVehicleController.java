package com.bdsoft.onlineCarHailing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingEnterprise;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingVehicle;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingEnterpriseModel;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingVehicleModel;
import com.bdsoft.onlineCarHailing.service.IOnlineCarHailingVehicleService;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 网约车车辆信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-07
 */
@RestController
@RequestMapping("/onlineCarHailingVehicle")
public class OnlineCarHailingVehicleController {

    @Autowired
    private IOnlineCarHailingVehicleService iOnlineCarHailingVehicleService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;
    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………网约车车辆信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getOnlineCarHailingVehicle");
        Console.log("网约车车辆信息获取接口链接=="+url);
        HttpUtil.get(url);
    }


    /**
     * 导入网约车车辆信息
     */
    @RequestMapping("/setOnlineCarHailingVehicle")
    public void setOnlineCarHailingPeople(){
        TimeInterval timer = DateUtil.timer();

        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车车辆信息");
        log.setInterfaceNameUrl("/onlineCarHailingVehicle/setOnlineCarHailingVehicle");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //网约车车辆信息接口地址
            String GetOnlineCarHailingVehicle_URL = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_URL");
            //网约车车辆信息csv文件本地临时路径
            String GetOnlineCarHailingVehicle_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetOnlineCarHailingVehicle_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetOnlineCarHailingVehicle_URL, FileUtil.file(GetOnlineCarHailingVehicle_FILE_PATH));
            if(reslutOneSize == 0){
                log.setContent("无数据更新");
                log.setDataCount(0);
                log.setCode(ResultEnum.SUCCESS.getCode());
                //保存日志
                iSysLogService.save(log);
                return;
            }
            Console.log("网约车车辆信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingVehicle_FILE_PATH);
            final List<OnlineCarHailingVehicleModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingVehicle_FILE_PATH, CharsetUtil.CHARSET_GBK), OnlineCarHailingVehicleModel.class);
            TrainnYehcresult.get(0).getOwnerName();
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            //创建实体类list集合，
            List<OnlineCarHailingVehicle> onlineCarHailingVehicleList = new ArrayList<OnlineCarHailingVehicle>();
            //遍历临时文件
            for (OnlineCarHailingVehicleModel model : TrainnYehcresult) {

                OnlineCarHailingVehicle onlineCarHailingVehicle = new OnlineCarHailingVehicle();
                    //copy文件的值到实体类
                    BeanUtils.copyProperties(model, onlineCarHailingVehicle);
                if (!StrUtil.isBlankIfStr(model.getFirstTime())){
                    onlineCarHailingVehicle.setFirstTime(CommonUtils.OnlinecarHailingDate(model.getFirstTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getVehDriLicRegTime())){
                    onlineCarHailingVehicle.setVehDriLicRegTime(CommonUtils.OnlinecarHailingDate(model.getVehDriLicRegTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getRegistrationTime())){
                    onlineCarHailingVehicle.setRegistrationTime(CommonUtils.OnlinecarHailingDate(model.getRegistrationTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsStartTime())){
                    onlineCarHailingVehicle.setTsStartTime(CommonUtils.OnlinecarHailingDate(model.getTsStartTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsEndTime())){
                    onlineCarHailingVehicle.setTsEndTime(CommonUtils.OnlinecarHailingDate(model.getTsEndTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTcTime())){
                    onlineCarHailingVehicle.setTcTime(CommonUtils.OnlinecarHailingDate(model.getTcTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getFsTime())){
                    onlineCarHailingVehicle.setFsTime(CommonUtils.OnlinecarHailingDate(model.getFsTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getZjhfSignTime())){
                    onlineCarHailingVehicle.setZjhfSignTime(CommonUtils.OnlinecarHailingDate(model.getZjhfSignTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getAddothertime())){
                    onlineCarHailingVehicle.setAddothertime(CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getEditothertime())){
                    onlineCarHailingVehicle.setEditothertime(CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateTime())){
                    onlineCarHailingVehicle.setCreateTime(CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateTime())){
                    onlineCarHailingVehicle.setUpdateTime(CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateDate())){
                    onlineCarHailingVehicle.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    onlineCarHailingVehicle.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                onlineCarHailingVehicleList.add(onlineCarHailingVehicle);

            }

            boolean result = false;
            Console.log("获取网约车车辆信息数据条数-longdistanceCarList:" + onlineCarHailingVehicleList.size());
            if (onlineCarHailingVehicleList.size() > 0) {
                QueryWrapper queryWrapper = new QueryWrapper();
                iOnlineCarHailingVehicleService.remove(queryWrapper);
                //保存或者更新数据
                result = iOnlineCarHailingVehicleService.saveOrUpdateBatch(onlineCarHailingVehicleList, onlineCarHailingVehicleList.size());
                if (result) {
                    Console.log("获取网约车车辆信息请求成功 数据更新" + onlineCarHailingVehicleList.size() + " 条");
                    log.setDataCount(onlineCarHailingVehicleList.size());
                    log.setContent("网约车车辆信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("网约车车辆信息请求失败");
                    log.setContent("网约车车辆信息保存失败");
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

    /**
     * 导入网约车车辆信息
     */
    @RequestMapping("/inputOnlineCarHailingVehicle")
    public void inputOnlineCarHailingPeople(){
        TimeInterval timer = DateUtil.timer();

        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车车辆信息");
        log.setInterfaceNameUrl("/onlineCarHailingVehicle/setOnlineCarHailingVehicle");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //网约车车辆信息接口地址
//            String GetOnlineCarHailingVehicle_URL = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_URL");
            //网约车车辆信息csv文件本地临时路径
            String GetOnlineCarHailingVehicle_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_FILE_PATH");

////          删除临时文件
//            FileUtil.del(GetOnlineCarHailingVehicle_FILE_PATH);
//            //请求文件下载到临时文件
//            long reslutOneSize = HttpUtil.downloadFile(GetOnlineCarHailingVehicle_URL, FileUtil.file(GetOnlineCarHailingVehicle_FILE_PATH));
//            if(reslutOneSize == 0){
//                return;
//            }
//            Console.log("网约车车辆信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingVehicle_FILE_PATH);
            final List<OnlineCarHailingVehicleModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingVehicle_FILE_PATH, CharsetUtil.CHARSET_UTF_8), OnlineCarHailingVehicleModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            //创建实体类list集合，
            List<OnlineCarHailingVehicle> onlineCarHailingVehicleList = new ArrayList<OnlineCarHailingVehicle>();
            //遍历临时文件
            for (OnlineCarHailingVehicleModel model : TrainnYehcresult) {
                if(ObjectUtil.isEmpty(model) || StrUtil.isEmpty(model.getId())){
                    continue;
                }
                OnlineCarHailingVehicle onlineCarHailingVehicle = new OnlineCarHailingVehicle();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, onlineCarHailingVehicle);
                if (!StrUtil.isBlankIfStr(model.getFirstTime())){
                    onlineCarHailingVehicle.setFirstTime(CommonUtils.OnlinecarHailingDate(model.getFirstTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getVehDriLicRegTime())){
                    onlineCarHailingVehicle.setVehDriLicRegTime(CommonUtils.OnlinecarHailingDate(model.getVehDriLicRegTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getRegistrationTime())){
                    onlineCarHailingVehicle.setRegistrationTime(CommonUtils.OnlinecarHailingDate(model.getRegistrationTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsStartTime())){
                    onlineCarHailingVehicle.setTsStartTime(CommonUtils.OnlinecarHailingDate(model.getTsStartTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsEndTime())){
                    onlineCarHailingVehicle.setTsEndTime(CommonUtils.OnlinecarHailingDate(model.getTsEndTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTcTime())){
                    onlineCarHailingVehicle.setTcTime(CommonUtils.OnlinecarHailingDate(model.getTcTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getFsTime())){
                    onlineCarHailingVehicle.setFsTime(CommonUtils.OnlinecarHailingDate(model.getFsTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getZjhfSignTime())){
                    onlineCarHailingVehicle.setZjhfSignTime(CommonUtils.OnlinecarHailingDate(model.getZjhfSignTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getAddothertime())){
                    onlineCarHailingVehicle.setAddothertime(CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getEditothertime())){
                    onlineCarHailingVehicle.setEditothertime(CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateTime())){
                    onlineCarHailingVehicle.setCreateTime(CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateTime())){
                    onlineCarHailingVehicle.setUpdateTime(CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateDate())){
                    onlineCarHailingVehicle.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    onlineCarHailingVehicle.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                onlineCarHailingVehicleList.add(onlineCarHailingVehicle);

            }

            boolean result = false;
            Console.log("获取网约车车辆信息数据条数-longdistanceCarList:" + onlineCarHailingVehicleList.size());
            if (onlineCarHailingVehicleList.size() > 0) {
                QueryWrapper queryWrapper = new QueryWrapper();
                iOnlineCarHailingVehicleService.remove(queryWrapper);
                //保存或者更新数据
                result = iOnlineCarHailingVehicleService.saveOrUpdateBatch(onlineCarHailingVehicleList);
                if (result) {
                    Console.log("获取网约车车辆信息请求成功 数据更新" + onlineCarHailingVehicleList.size() + " 条");
                    log.setDataCount(onlineCarHailingVehicleList.size());
                    log.setContent("网约车车辆信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("网约车车辆信息请求失败");
                    log.setContent("网约车车辆信息保存失败");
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
    /**
     * 导入网约车车辆信息
     */
    @RequestMapping("/inputOnlineCarHailingVehicleTwo")
    public void inputOnlineCarHailingVehicleTwo(){
        TimeInterval timer = DateUtil.timer();

        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车车辆信息");
        log.setInterfaceNameUrl("/onlineCarHailingVehicle/setOnlineCarHailingVehicle");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //网约车车辆信息接口地址
//            String GetOnlineCarHailingVehicle_URL = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_URL");
            //网约车车辆信息csv文件本地临时路径
            String GetOnlineCarHailingVehicle_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingVehicle_FILE_PATH");

////          删除临时文件
//            FileUtil.del(GetOnlineCarHailingVehicle_FILE_PATH);
//            //请求文件下载到临时文件
//            long reslutOneSize = HttpUtil.downloadFile(GetOnlineCarHailingVehicle_URL, FileUtil.file(GetOnlineCarHailingVehicle_FILE_PATH));
//            if(reslutOneSize == 0){
//                return;
//            }
//            Console.log("网约车车辆信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingVehicle_FILE_PATH);
            final List<OnlineCarHailingVehicleModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingVehicle_FILE_PATH, CharsetUtil.CHARSET_GBK), OnlineCarHailingVehicleModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            //创建实体类list集合，
            List<OnlineCarHailingVehicle> onlineCarHailingVehicleList = new ArrayList<OnlineCarHailingVehicle>();
            //遍历临时文件
            for (OnlineCarHailingVehicleModel model : TrainnYehcresult) {

                OnlineCarHailingVehicle onlineCarHailingVehicle = new OnlineCarHailingVehicle();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, onlineCarHailingVehicle);
                if (!StrUtil.isBlankIfStr(model.getFirstTime())){
                    onlineCarHailingVehicle.setFirstTime(CommonUtils.OnlinecarHailingDate(model.getFirstTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getVehDriLicRegTime())){
                    onlineCarHailingVehicle.setVehDriLicRegTime(CommonUtils.OnlinecarHailingDate(model.getVehDriLicRegTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getRegistrationTime())){
                    onlineCarHailingVehicle.setRegistrationTime(CommonUtils.OnlinecarHailingDate(model.getRegistrationTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsStartTime())){
                    onlineCarHailingVehicle.setTsStartTime(CommonUtils.OnlinecarHailingDate(model.getTsStartTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTsEndTime())){
                    onlineCarHailingVehicle.setTsEndTime(CommonUtils.OnlinecarHailingDate(model.getTsEndTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getTcTime())){
                    onlineCarHailingVehicle.setTcTime(CommonUtils.OnlinecarHailingDate(model.getTcTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getFsTime())){
                    onlineCarHailingVehicle.setFsTime(CommonUtils.OnlinecarHailingDate(model.getFsTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getZjhfSignTime())){
                    onlineCarHailingVehicle.setZjhfSignTime(CommonUtils.OnlinecarHailingDate(model.getZjhfSignTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getAddothertime())){
                    onlineCarHailingVehicle.setAddothertime(CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getEditothertime())){
                    onlineCarHailingVehicle.setEditothertime(CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateTime())){
                    onlineCarHailingVehicle.setCreateTime(CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateTime())){
                    onlineCarHailingVehicle.setUpdateTime(CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getCreateDate())){
                    onlineCarHailingVehicle.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    onlineCarHailingVehicle.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                onlineCarHailingVehicleList.add(onlineCarHailingVehicle);

            }

            boolean result = false;
            Console.log("获取网约车车辆信息数据条数-longdistanceCarList:" + onlineCarHailingVehicleList.size());
            if (onlineCarHailingVehicleList.size() > 0) {
                //保存或者更新数据
                result = iOnlineCarHailingVehicleService.saveOrUpdateBatch(onlineCarHailingVehicleList, onlineCarHailingVehicleList.size());
                if (result) {
                    Console.log("获取网约车车辆信息请求成功 数据更新" + onlineCarHailingVehicleList.size() + " 条");
                    log.setDataCount(onlineCarHailingVehicleList.size());
                    log.setContent("网约车车辆信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("网约车车辆信息请求失败");
                    log.setContent("网约车车辆信息保存失败");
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
