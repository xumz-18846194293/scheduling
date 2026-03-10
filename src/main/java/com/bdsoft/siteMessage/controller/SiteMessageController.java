package com.bdsoft.siteMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.siteMessage.entity.SiteMessage;
import com.bdsoft.siteMessage.model.SiteMessageModel;
import com.bdsoft.siteMessage.service.ISiteMessageService;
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
 *  前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@RestController
@RequestMapping("/siteMessage")
public class SiteMessageController {
    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private ISiteMessageService iSiteMessageService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………站点信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getSiteMessage");
        Console.log("站点信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    @RequestMapping("/setSiteMessage")
    public void setSiteMessage(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取站点信息");
        log.setInterfaceNameUrl("/siteMessage/setSiteMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //站点信息接口地址
            String GetSiteMessage_URL = iSysConfigService.getValueforName("GetSiteMessage_URL");
            //站点信息csv文件本地临时路径
            String GetSiteMessage_FILE_PATH = iSysConfigService.getValueforName("GetSiteMessage_FILE_PATH");

//            删除临时文件
//            FileUtil.del(GetSiteMessage_FILE_PATH);
//            //请求文件下载到临时文件
//            long reslutOneSize = HttpUtil.downloadFile(GetSiteMessage_URL, FileUtil.file(GetSiteMessage_FILE_PATH));
//            if(reslutOneSize == 0){
//                log.setCode(ResultEnum.SUCCESS.getCode());
//                log.setContent("文件数据条数为0");
//                log.setDataCount(0);
//                return;
//            }
//            Console.log("站点信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetSiteMessage_FILE_PATH);
            final List<SiteMessageModel> SiteMessageResult = reader.read(ResourceUtil.getReader(GetSiteMessage_FILE_PATH, CharsetUtil.CHARSET_UTF_8), SiteMessageModel.class);
            Console.log("文件读取数据条数" + SiteMessageResult.size());

            //创建实体类list集合，
            List<SiteMessage> siteMessageList = new ArrayList<SiteMessage>();
            //遍历临时文件
            for (SiteMessageModel model : SiteMessageResult) {
                SiteMessage siteMessage = new SiteMessage();
                //copy文件的值到实体类
                BeanUtils.copyProperties(model, siteMessage);
                //date时间单独处理转换
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())) {
                    siteMessage.setUpdateDate( CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                //实体类添加到集合
                siteMessageList.add(siteMessage);
            }
            boolean result = false;
            Console.log("获取站点信息数据条数-longdistanceCarList:" + siteMessageList.size());
            if (siteMessageList.size() > 0) {
                //保存或者更新数据
                result = iSiteMessageService.saveOrUpdateBatch(siteMessageList, siteMessageList.size());
                if (result) {
                    Console.log("获取站点信息请求成功 数据更新" + siteMessageList.size() + " 条");
                    log.setDataCount(siteMessageList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("站点信息保存成功");
                } else {
                    Console.log("站点信息请求失败");
                    log.setContent("站点信息保存失败");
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
