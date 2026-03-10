package com.bdsoft.regionalPeakIndex.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.regionalPeakIndex.entity.RegionalPeakIndex;
import com.bdsoft.regionalPeakIndex.model.RegionalPeakIndexModel;
import com.bdsoft.regionalPeakIndex.service.IRegionalPeakIndexService;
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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 区域高峰指数 前端控制器
 * </p>
 *
 * @author ouo
 * @since 2022-03-26
 */
@RestController
@RequestMapping("/regionalPeakIndex")
public class  RegionalPeakIndexController {
    
    @Autowired //注入区域高峰指数信息service层
    private IRegionalPeakIndexService iRegionalPeakIndexService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………区域高峰指数信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getRegionalPeakIndex");
        Console.log("区域高峰指数信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //区域高峰指数信息接口
    @RequestMapping("/getRegionalPeakIndex")
    public void getCoachMessage() {
        SysLog log = new SysLog();
        log.setInterfaceName("区域高峰指数信息");
        log.setInterfaceNameUrl("/regionalPeakIndex/regionalPeakIndex");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            String getRegionalPeakIndex_Url = iSysConfigService.getValueforName("getRegionalPeakIndex_Url");
            String getRegionalPeakIndex_PATH = iSysConfigService.getValueforName("getRegionalPeakIndex_PATH");
            //存放log
            List<String> loglist = new ArrayList<>();
            long reslutOneSize = 0;
            Console.log("区域高峰指数信息one_URL：" + getRegionalPeakIndex_Url);
            //删除临时文件
            FileUtil.del(getRegionalPeakIndex_PATH);
            //请求文件下载到临时文件
            reslutOneSize = HttpUtil.downloadFile(getRegionalPeakIndex_Url, FileUtil.file(getRegionalPeakIndex_PATH));
            Console.log("区域高峰指数信息Download size: " + reslutOneSize);//104654
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            final List<RegionalPeakIndexModel> regionalPeakIndexModelList = reader.read(ResourceUtil.getReader(getRegionalPeakIndex_PATH, CharsetUtil.CHARSET_GBK), RegionalPeakIndexModel.class);
            Console.log("区域高峰指数信息文件读取数据条数" + regionalPeakIndexModelList.size());

            Map<String,RegionalPeakIndexModel> map = new HashMap<>();
            for (int i = 0; i < regionalPeakIndexModelList.size(); i++) {
                map.put(regionalPeakIndexModelList.get(i).getId(),regionalPeakIndexModelList.get(i));
            }

            //创建实体类list集合，
            List<RegionalPeakIndex> regionalPeakIndexList = new ArrayList<>();

            for(RegionalPeakIndexModel regionalPeakIndexModel:map.values()){
                RegionalPeakIndex regionalPeakIndex = new RegionalPeakIndex();
                BeanUtils.copyProperties(regionalPeakIndexModel, regionalPeakIndex);
                //实体类添加到集合
                regionalPeakIndexList.add(regionalPeakIndex);
                loglist.add(String.valueOf(regionalPeakIndex.getId()));
            }


            boolean result = false;
            Console.log("区域高峰指数信息数据条数-regionalPeakIndexList:" + regionalPeakIndexList.size());
            List<RegionalPeakIndex> lists = new ArrayList();
            if (regionalPeakIndexList.size() > 0) {
                int count = 0 ;
                int count1 = 0;
                for (int i = 0; i < regionalPeakIndexList.size(); i++) {
                    count ++;
                    count1 ++;
                    lists.add(regionalPeakIndexList.get(i));
                    if (count == 10000){
                        result = iRegionalPeakIndexService.saveOrUpdateBatch(lists, lists.size());
                        if (result) {
                            Console.log("区域高峰指数信息请求成功 数据更新" + count + " 条");
                            log.setContent(Joiner.on(",").join(loglist));
                            log.setDataCount(count);
                            log.setCode(ResultEnum.SUCCESS.getCode());
                        } else {
                            Console.log("区域高峰指数信息请求失败");
                            log.setContent("区域高峰指数信息数据保存失败");
                            log.setDataCount(0);
                            log.setCode(ResultEnum.FAIL.getCode());
                        }
                        lists.clear();
                        count = 0;
                    }else if (count1 == regionalPeakIndexList.size()){
                        result = iRegionalPeakIndexService.saveOrUpdateBatch(lists, lists.size());
                        if (result) {
                            Console.log("区域高峰指数信息请求成功 数据更新" + count + " 条");
                            log.setContent(Joiner.on(",").join(loglist));
                            log.setDataCount(count);
                            log.setCode(ResultEnum.SUCCESS.getCode());
                        } else {
                            Console.log("区域高峰指数信息请求失败");
                            log.setContent("区域高峰指数信息数据保存失败");
                            log.setDataCount(0);
                            log.setCode(ResultEnum.FAIL.getCode());
                        }
                    }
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

    /***
     * 转换类型
     * @param time
     * @return
     */
    public Date transerTime(String time){
        if(!time.isEmpty() && time != null){
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                Date date = sdf1.parse(time);
                return date;
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        return null;
    }

}
