package com.bdsoft.trackStopKeliu.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.trackStopKeliu.entity.TrackStopKeliu;
import com.bdsoft.trackStopKeliu.model.TrackStopKeliuModel;
import com.bdsoft.trackStopKeliu.service.ITrackStopKeliuService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer;
import com.google.common.base.Joiner;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 轨道站点客流 前端控制器
 * </p>
 *
 * @author ouo
 * @since 2022-03-26
 */
@RestController
@RequestMapping("/trackStopKeliu")
public class TrackStopKeliuController {
    
    @Autowired //注入轨道站点客流信息service层
    public ITrackStopKeliuService iTrackStopKeliuService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………轨道站点客流信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrackStopKeliu");
        Console.log("轨道站点客流信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    //轨道站点客流信息接口
    @RequestMapping("/getTrackStopKeliu")
    public void getCoachMessage() {
        SysLog log = new SysLog();
        log.setInterfaceName("轨道站点客流信息");
        log.setInterfaceNameUrl("/trackStopKeliu/getTrackStopKeliu");
        String getTrackStopKeliu_FILE_PATH;
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            String getTrackStopKeliuURL = iSysConfigService.getValueforName("getTrackStopKeliuURL");
            getTrackStopKeliu_FILE_PATH = iSysConfigService.getValueforName("getTrackStopKeliu_FILE_PATH");
            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("轨道站点客流信息one_URL：" + getTrackStopKeliuURL);
            //删除临时文件
            FileUtil.del(getTrackStopKeliu_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(getTrackStopKeliuURL, FileUtil.file(getTrackStopKeliu_FILE_PATH));
            Console.log("轨道站点客流信息Download size: " + reslutOneSize);//104654
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }


            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            final List<TrackStopKeliuModel> trackStopKeliuModelList = reader.read(ResourceUtil.getReader(getTrackStopKeliu_FILE_PATH, CharsetUtil.CHARSET_GBK), TrackStopKeliuModel.class);
            Console.log("轨道站点客流信息文件读取数据条数" + trackStopKeliuModelList.size());

            //创建实体类list集合，
            List<TrackStopKeliu> trackStopKeliuList = new ArrayList<>();
            //遍历临时文件一
            for (TrackStopKeliuModel result: trackStopKeliuModelList) {
                TrackStopKeliu trackStopKeliu = new TrackStopKeliu();


                //copy文件的值到实体类
                BeanUtils.copyProperties(result, trackStopKeliu);
                trackStopKeliu.setId(IdUtil.objectId());
                //实体类添加到集合
                trackStopKeliuList.add(trackStopKeliu);
                loglist.add(String.valueOf(trackStopKeliu.getId()));


            }
            boolean result = false;
            Console.log("轨道站点客流信息数据条数-trackStopKeliuList:" + trackStopKeliuList.size());
            List<TrackStopKeliu> lists = new ArrayList();
            if (trackStopKeliuList.size() > 0) {
                int count = 0 ;
                int count1 = 0;
                for (int i = 0; i < trackStopKeliuList.size(); i++) {
                    count ++;
                    count1 ++;
                    lists.add(trackStopKeliuList.get(i));
                    if (count == 5000){
                        result = iTrackStopKeliuService.saveOrUpdateBatch(lists, lists.size());
                        if (result) {
                            Console.log("轨道站点客流信息请求成功 数据更新" + count + " 条");
                            log.setContent(Joiner.on(",").join(loglist));
                            log.setDataCount(trackStopKeliuList.size());
                            log.setCode(ResultEnum.SUCCESS.getCode());
                        } else {
                            Console.log("轨道站点客流信息请求失败");
                            log.setContent("轨道站点客流信息数据保存失败");
                            log.setDataCount(0);
                            log.setCode(ResultEnum.FAIL.getCode());
                        }
                        lists = new ArrayList<>();
                        count = 0;
                    }else if (count1 == trackStopKeliuList.size()){
                        result = iTrackStopKeliuService.saveOrUpdateBatch(lists, lists.size());
                        if (result) {
                            Console.log("轨道站点客流信息请求成功 数据更新" + count + " 条");
                            log.setContent(Joiner.on(",").join(loglist));
                            log.setDataCount(trackStopKeliuList.size());
                            log.setCode(ResultEnum.SUCCESS.getCode());
                        } else {
                            Console.log("轨道站点客流信息请求失败");
                            log.setContent("轨道站点客流信息数据保存失败");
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
