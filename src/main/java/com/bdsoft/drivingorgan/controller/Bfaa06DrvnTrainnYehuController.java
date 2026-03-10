package com.bdsoft.drivingorgan.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.drivingorgan.entity.Bfaa06DrvnTrainnYehu;
import com.bdsoft.drivingorgan.model.Bfaa06DrvnTrainnYehuModel;
import com.bdsoft.drivingorgan.service.IBfaa06DrvnTrainnYehuService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.ResultEnum;
import com.google.common.base.Joiner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * <p>
 *  驾培机构信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@RestController
@RequestMapping("/bfaa06DrvnTrainnYehu")
public class Bfaa06DrvnTrainnYehuController {


    @Autowired //注入service层
    private IBfaa06DrvnTrainnYehuService iBfaa06DrvnTrainnYehuService;

    @Autowired //注入日志seervice
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………驾培机构信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrainnYehu");
        Console.log("驾培机构信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //获取驾培机构信息接口
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage() {
        SysLog log = new SysLog();
        log.setInterfaceName("获取驾培机构信息");
        log.setInterfaceNameUrl("/bfaa06DrvnTrainnYehu/getCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            String GetYehuURL = iSysConfigService.getValueforName("GetTrainnYehu_one");
            String GetYehuURL_PATH = iSysConfigService.getValueforName("GetTrainnYehu_FILE_ONE_PATH");

            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("获取驾培机构信息口one_URL：" + GetYehuURL);
            //删除临时文件
            FileUtil.del(GetYehuURL_PATH);
//            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetYehuURL, FileUtil.file(GetYehuURL_PATH));
            Console.log("获取驾培机构信息Download size: " + reslutOneSize);//104654
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("文件存放位置" + GetYehuURL_PATH);
            if(!FileUtil.exist(GetYehuURL_PATH)){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("csv临时文件不存在"+GetYehuURL_PATH);
                log.setDataCount(0);
                return;
            }
            final List<Bfaa06DrvnTrainnYehuModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetYehuURL_PATH, CharsetUtil.CHARSET_GBK), Bfaa06DrvnTrainnYehuModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            //创建实体类list集合，
            List<Bfaa06DrvnTrainnYehu> trainnYehuList = new ArrayList<Bfaa06DrvnTrainnYehu>();
            Map<String,Object> idmap = new HashMap<>();
            //遍历临时文件一
            for (Bfaa06DrvnTrainnYehuModel trainnYehcOne : TrainnYehcresult) {
                if(idmap.get(trainnYehcOne.getId())!=null){
                    continue;
                }
                idmap.put(trainnYehcOne.getId(),"");
                Bfaa06DrvnTrainnYehu bfaa06DrvnTrainnYehu = new Bfaa06DrvnTrainnYehu();

                //copy文件的值到实体类
                BeanUtils.copyProperties(trainnYehcOne, bfaa06DrvnTrainnYehu);
                //date时间单独处理转换
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getCreateDate())){
                    bfaa06DrvnTrainnYehu.setCreateDate(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getUpdateDate())){
                    bfaa06DrvnTrainnYehu.setUpdateDate(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getUpdateDate()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getCreateTime())){
                    bfaa06DrvnTrainnYehu.setCreateTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getUpdateTime())){
                    bfaa06DrvnTrainnYehu.setUpdateTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getLogoffTime())){
                    bfaa06DrvnTrainnYehu.setLogoffTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getLogoffTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getLicenseBeginTime())){
                    bfaa06DrvnTrainnYehu.setLicenseBeginTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getLicenseBeginTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getLicenseEndTime())){
                    bfaa06DrvnTrainnYehu.setLicenseEndTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getLicenseEndTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getProLicenseBeginTime())){
                    bfaa06DrvnTrainnYehu.setProLicenseBeginTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getProLicenseBeginTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnYehcOne.getProLicenseEndTime())){
                    bfaa06DrvnTrainnYehu.setProLicenseEndTime(CommonUtils.OnlinecarHailingDate(trainnYehcOne.getProLicenseEndTime()));
                }
                //实体类添加到集合
                trainnYehuList.add(bfaa06DrvnTrainnYehu);
                loglist.add(bfaa06DrvnTrainnYehu.getId());
            }
            boolean result = false;
            Console.log("准备入库数据条数-bfaa03DrvnTrainnCoachList:" + trainnYehuList.size());
            if (trainnYehuList.size() > 0) {
                //保存或者更新数据
                result = iBfaa06DrvnTrainnYehuService.saveOrUpdateBatch(trainnYehuList, trainnYehuList.size());
                if (result) {
                    Console.log("请求成功 数据更新" + trainnYehuList.size() + " 条");
                    log.setContent(Joiner.on(",").join(loglist));
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setDataCount(trainnYehuList.size());
                } else {
                    Console.log("请求失败");
                    log.setContent("数据保存失败");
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
