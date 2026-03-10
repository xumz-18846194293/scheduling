package com.bdsoft.regulatoryAuthority.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.TimeInterval;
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
import com.bdsoft.regulatoryAuthority.entity.ZfzdJxwScjdglqydjzcjbxx;
import com.bdsoft.regulatoryAuthority.model.ZfzdJxwScjdglqydjzcjbxxModel;
import com.bdsoft.regulatoryAuthority.service.IZfzdJxwScjdglqydjzcjbxxService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import com.google.common.collect.Lists;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 * 市场监管局商户数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-15
 */
@RestController
@RequestMapping("/zfzdJxwScjdglqydjzcjbxx")
public class ZfzdJxwScjdglqydjzcjbxxController {
    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private IZfzdJxwScjdglqydjzcjbxxService iZfzdJxwScjdglqydjzcjbxxService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………市场监管局商户数据信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getZfzdJxwScjdglqydjzcjbxx");
        Console.log("市场监管局商户数据信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入市场监管局企业数据信息
     */
    @RequestMapping("/setZfzdJxwScjdglqydjzcjbxx")
    public void setZfzdJxwScjdglqydjzcjbxx(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取市场监管局商户数据信息");
        log.setInterfaceNameUrl("/zfzdJxwScjdglqydjzcjbxx/setZfzdJxwScjdglqydjzcjbxx");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //市场监管局商户数据接口地址
            String GetZfzdJxwScjdglqydjzcjbxx_URL = iSysConfigService.getValueforName("GetZfzdJxwScjdglqydjzcjbxx_URL");
            //市场监管局商户数据信息csv文件本地临时路径
            String GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH = iSysConfigService.getValueforName("GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH");

//          删除临时文件
            FileUtil.del(GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetZfzdJxwScjdglqydjzcjbxx_URL, FileUtil.file(GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("市场监管局商户数据信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH);
            final List<ZfzdJxwScjdglqydjzcjbxxModel> zfzdJxwScjdglqydjzcjbxxResult = reader.read(ResourceUtil.getReader(GetZfzdJxwScjdglqydjzcjbxx_FILE_PATH, CharsetUtil.CHARSET_GBK), ZfzdJxwScjdglqydjzcjbxxModel.class);
            Console.log("文件读取数据条数" + zfzdJxwScjdglqydjzcjbxxResult.size());

            //创建实体类list集合，
            List<ZfzdJxwScjdglqydjzcjbxx> zfzdJxwScjdglqydjzcjbxxList = new ArrayList<ZfzdJxwScjdglqydjzcjbxx>();
            Map<String,ZfzdJxwScjdglqydjzcjbxx> map=new HashMap<>();

            //遍历临时文件
            for (ZfzdJxwScjdglqydjzcjbxxModel model : zfzdJxwScjdglqydjzcjbxxResult) {
                ZfzdJxwScjdglqydjzcjbxx zfzdJxwScjdglqydjzcjbxx = new ZfzdJxwScjdglqydjzcjbxx();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, zfzdJxwScjdglqydjzcjbxx);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getEstDate())){
                    zfzdJxwScjdglqydjzcjbxx.setEstDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getEstDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getApproveDate())){
                    zfzdJxwScjdglqydjzcjbxx.setApproveDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getApproveDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getCancelDate())){
                    zfzdJxwScjdglqydjzcjbxx.setCancelDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getCancelDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getRevokeDate())){
                    zfzdJxwScjdglqydjzcjbxx.setRevokeDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getRevokeDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    zfzdJxwScjdglqydjzcjbxx.setUpdateDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getOpTo())){
                    zfzdJxwScjdglqydjzcjbxx.setOpTo(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getOpTo()),"yyyy-MM-dd"));
                }
                if (!StrUtil.isBlankIfStr(model.getOpFrom())){
                    zfzdJxwScjdglqydjzcjbxx.setOpFrom(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getOpFrom()),"yyyy-MM-dd"));
                }
                //map过滤数据
                map.put(model.getRegBusEntId(),zfzdJxwScjdglqydjzcjbxx);
            }
            for (String key : map.keySet()) {
                ZfzdJxwScjdglqydjzcjbxx zfzdJxwScjdglqydjzcjbxx = map.get(key);
                zfzdJxwScjdglqydjzcjbxxList.add(zfzdJxwScjdglqydjzcjbxx);
            }
            boolean result = false;
            Console.log("获取市场监管局商户数据信息条数-longdistanceCarList:" + zfzdJxwScjdglqydjzcjbxxList.size());
            if (!zfzdJxwScjdglqydjzcjbxxList.isEmpty()) {
                if (zfzdJxwScjdglqydjzcjbxxList.size() > 10000){
                    List<List<ZfzdJxwScjdglqydjzcjbxx>> list = Lists.partition(zfzdJxwScjdglqydjzcjbxxList, 5000);
                    for (List<ZfzdJxwScjdglqydjzcjbxx> list1 : list) {
                        //保存或者更新数据
                        result = iZfzdJxwScjdglqydjzcjbxxService.saveOrUpdateBatch(list1, list1.size());
                        if (!result) {
                            Console.log("市场监管局商户数据信息请求失败");
                            log.setContent("市场监管局商户数据信息分批保存失败");
                            log.setDataCount(0);
                            log.setCode(ResultEnum.FAIL.getCode());
                            throw new Exception("市场监管局商户数据信息分批保存失败");
                        }
                    }
                    Console.log("获取市场监管局商户数据请求成功 数据更新" + zfzdJxwScjdglqydjzcjbxxList.size() + " 条");
                    log.setDataCount(zfzdJxwScjdglqydjzcjbxxList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("市场监管局商户数据信息保存成功");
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

    //获取市场监管局企业数据信息
    @RequestMapping("/ImportZfzdJxwScjdglqydjzcjbxx")
    public void ImportCoachMessage() {
        TimeInterval timer = DateUtil.timer();
        String now = DateUtil.now();
        SysLog log = new SysLog();
        log.setInterfaceName("获取市场监管局企业数据信息");
        log.setInterfaceNameUrl("/cruiseCarOrder/getCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //导入数据csv文件地址
            String ImportZfzdJxwScjdglqydjzcjbxx_File = iSysConfigService.getValueforName("ImportZfzdJxwScjdglqydjzcjbxx_File");

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + ImportZfzdJxwScjdglqydjzcjbxx_File);
            final List<ZfzdJxwScjdglqydjzcjbxxModel> zfzdJxwScjdglqydjzcjbxxResult = reader.read(ResourceUtil.getReader(ImportZfzdJxwScjdglqydjzcjbxx_File, CharsetUtil.CHARSET_UTF_8), ZfzdJxwScjdglqydjzcjbxxModel.class);
            Console.log("文件读取数据条数" + zfzdJxwScjdglqydjzcjbxxResult.size());

            //创建实体类list集合，
            List<ZfzdJxwScjdglqydjzcjbxx> zfzdJxwScjdglqydjzcjbxxList = new ArrayList<ZfzdJxwScjdglqydjzcjbxx>();
            Map<String,ZfzdJxwScjdglqydjzcjbxx> map=new HashMap<>();

            //遍历临时文件
            for (ZfzdJxwScjdglqydjzcjbxxModel model : zfzdJxwScjdglqydjzcjbxxResult) {
                ZfzdJxwScjdglqydjzcjbxx zfzdJxwScjdglqydjzcjbxx = new ZfzdJxwScjdglqydjzcjbxx();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, zfzdJxwScjdglqydjzcjbxx);
                //单独处理时间
                if (!StrUtil.isBlankIfStr(model.getEstDate())){
                    zfzdJxwScjdglqydjzcjbxx.setEstDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getEstDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getApproveDate())){
                    zfzdJxwScjdglqydjzcjbxx.setApproveDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getApproveDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getCancelDate())){
                    zfzdJxwScjdglqydjzcjbxx.setCancelDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getCancelDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getRevokeDate())){
                    zfzdJxwScjdglqydjzcjbxx.setRevokeDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getRevokeDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    zfzdJxwScjdglqydjzcjbxx.setUpdateDate(DateUtil.format(CommonUtils.TimeChangeDate(model.getUpdateDate()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getOpTo())){
                    zfzdJxwScjdglqydjzcjbxx.setOpTo(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getOpTo()),"yyyy-MM-dd HH:mm:ss"));
                }
                if (!StrUtil.isBlankIfStr(model.getOpFrom())){
                    zfzdJxwScjdglqydjzcjbxx.setOpFrom(DateUtil.format(CommonUtils.OnlinecarHailingDate(model.getOpFrom()),"yyyy-MM-dd HH:mm:ss"));
                }
                //map过滤数据
                map.put(model.getRegBusEntId(),zfzdJxwScjdglqydjzcjbxx);
            }
            for (String key : map.keySet()) {
                ZfzdJxwScjdglqydjzcjbxx zfzdJxwScjdglqydjzcjbxx = map.get(key);
                zfzdJxwScjdglqydjzcjbxxList.add(zfzdJxwScjdglqydjzcjbxx);
            }
            boolean result = false;
            Console.log("获取市场监管局商户数据信息条数-longdistanceCarList:" + zfzdJxwScjdglqydjzcjbxxList.size());
            if (zfzdJxwScjdglqydjzcjbxxList.size() > 0) {
                //保存或者更新数据
                result = iZfzdJxwScjdglqydjzcjbxxService.saveOrUpdateBatch(zfzdJxwScjdglqydjzcjbxxList, zfzdJxwScjdglqydjzcjbxxList.size());
                if (result) {
                    Console.log("获取市场监管局商户数据请求成功 数据更新" + zfzdJxwScjdglqydjzcjbxxList.size() + " 条");
                    log.setDataCount(zfzdJxwScjdglqydjzcjbxxList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("市场监管局商户数据信息保存成功");
                } else {
                    Console.log("市场监管局商户数据信息请求失败");
                    log.setContent("市场监管局商户数据信息保存失败");
                    log.setCode(ResultEnum.FAIL.getCode());
                    log.setDataCount(0);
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
            //保存日志
            iSysLogService.save(log);
        }
    }

}
