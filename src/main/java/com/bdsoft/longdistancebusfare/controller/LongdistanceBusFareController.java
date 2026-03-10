package com.bdsoft.longdistancebusfare.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.longDistanceCarFare.entity.LongdistanceCarFare;
import com.bdsoft.longDistanceCarFare.model.LongdistanceCarFareModel;
import com.bdsoft.longdistancebus.entity.LongdistanceBus;
import com.bdsoft.longdistancebusfare.entity.LongdistanceBusFare;
import com.bdsoft.longdistancebusfare.model.LongdistanceBusFareModel;
import com.bdsoft.longdistancebusfare.service.ILongdistanceBusFareService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;
import java.util.regex.Pattern;

/**
 * <p>
 * 长途客运排班表 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@RestController
@RequestMapping("/longdistanceBusFare")
public class LongdistanceBusFareController {

    @Resource
    private ILongdistanceBusFareService iLongdistanceBusFareService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………长途客运报班信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getLongDistanceBusFare");
        Console.log("长途客运报班信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }


    @RequestMapping("/setLongdistanceBusFare")
    public void setLongdistanceBusFare(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取长途客运排班数据");
        log.setInterfaceNameUrl("/longdistanceBusFare/setLongdistanceBusFare");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途客运排班接口路径
            String getLongDistanceBusFare_Url = iSysConfigService.getValueforName("getLongDistanceBusFare_Url");
            //长途客运排班csv文件本地临时路径
            String GetLongDistabceBusFare_PATH = iSysConfigService.getValueforName("GetLongDistabceBusFare_PATH");

            Console.log("获取长途客运排班数据one_URL：" + getLongDistanceBusFare_Url);
            //删除临时文件
            FileUtil.del(GetLongDistabceBusFare_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getLongDistanceBusFare_Url, FileUtil.file(GetLongDistabceBusFare_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
             List<LongdistanceBusFareModel> longdistanceBusFareModelList;
            //读取csv临时文件
            Console.log("获取长途客运排班数据文件存放位置" + GetLongDistabceBusFare_PATH);
           longdistanceBusFareModelList = reader.read(ResourceUtil.getReader(GetLongDistabceBusFare_PATH, CharsetUtil.CHARSET_UTF_8), LongdistanceBusFareModel.class);
            Pattern pattern = Pattern.compile("[\\u4e00-\\u9fa5]");
            if (pattern.matcher(longdistanceBusFareModelList.get(0).getBusmanname()).find()==false){
                longdistanceBusFareModelList = reader.read(ResourceUtil.getReader(GetLongDistabceBusFare_PATH, CharsetUtil.CHARSET_GBK), LongdistanceBusFareModel.class);
            }
            Console.log("获取长途客运排班数据文件读取数据条数" + longdistanceBusFareModelList.size());

            //创建实体类list集合，
            List<LongdistanceBusFare> longdistanceBusFareList = new ArrayList<LongdistanceBusFare>();
            //遍历临时文件一
            Map<String,LongdistanceBusFare> map=new HashMap();
            for (LongdistanceBusFareModel busFareModel : longdistanceBusFareModelList) {

                LongdistanceBusFare longdistanceBusFare = new LongdistanceBusFare();

                //copy文件的值到实体类
                BeanUtils.copyProperties(busFareModel, longdistanceBusFare);

                map.put(busFareModel.getId(),longdistanceBusFare);

            }
            //map过滤重复数据
            for (String key : map.keySet()) {
                longdistanceBusFareList.add(map.get(key));
            }
            boolean result = false;
            Console.log("获取长途客运排班数据条数-longdistanceBusFareList:" + longdistanceBusFareList.size());
            if (longdistanceBusFareList.size() > 0) {
                //保存或者更新数据
                result = iLongdistanceBusFareService.saveOrUpdateBatch(longdistanceBusFareList, longdistanceBusFareList.size());
                if (result) {
                    Console.log("获取长途客运排班数据信息请求成功 数据更新" + longdistanceBusFareList.size() + " 条");
                    log.setDataCount(longdistanceBusFareList.size());
                    log.setContent("获取长途客运排班数据保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("获取长途客运排班数据请求失败");
                    log.setContent("获取长途客运排班数据保存失败");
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
            iSysLogService.save(log);
        }
    }
}
