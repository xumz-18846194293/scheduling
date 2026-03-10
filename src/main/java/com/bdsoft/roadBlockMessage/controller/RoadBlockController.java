package com.bdsoft.roadBlockMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingEnterprise;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingEnterpriseModel;
import com.bdsoft.roadBlockMessage.entity.RoadBlock;
import com.bdsoft.roadBlockMessage.model.RoadBlockModel;
import com.bdsoft.roadBlockMessage.service.IRoadBlockService;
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
 * 公路阻断信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@RestController
@RequestMapping("/roadBlock")
public class RoadBlockController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    private IRoadBlockService iRoadBlockService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………公路阻断信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getRoadBlock");
        Console.log("公路阻断信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 公路阻断信息接入接口
     */
    @RequestMapping("/setRoadBlock")
    public void setRoadBlock(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取公路阻断信息");
        log.setInterfaceNameUrl("/roadBlock/setRoadBlock");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //公路阻断信息接口地址
            String GetRoadBlock_URL = iSysConfigService.getValueforName("GetRoadBlock_URL");
            //公路阻断信息csv文件本地临时路径
            String GetRoadBlock_FILE_PATH = iSysConfigService.getValueforName("GetRoadBlock_FILE_PATH");

//            删除临时文件
            FileUtil.del(GetRoadBlock_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetRoadBlock_URL, FileUtil.file(GetRoadBlock_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("公路阻断信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetRoadBlock_FILE_PATH);
            final List<RoadBlockModel> roadBlockResult = reader.read(ResourceUtil.getReader(GetRoadBlock_FILE_PATH, CharsetUtil.CHARSET_UTF_8), RoadBlockModel.class);
            Console.log("文件读取数据条数" + roadBlockResult.size());

            //创建实体类list集合，
            List<RoadBlock> roadBlockList = new ArrayList<RoadBlock>();
            //遍历临时文件
            for (RoadBlockModel model : roadBlockResult) {
                RoadBlock roadBlock = new RoadBlock();
                    //copy文件的值到实体类
                    BeanUtils.copyProperties(model, roadBlock);
                    //date时间单独处理转换
                    if (!StrUtil.isBlankIfStr(model.getBeginTime())) {
                        roadBlock.setBeginTime( CommonUtils.TimeDate(model.getBeginTime()));
                    }
                    if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                        roadBlock.setUpdateDate( CommonUtils.TimeDate(model.getUpdateDate()));
                    }
                    if (!StrUtil.isBlankIfStr(model.getOverTime())){
                        roadBlock.setOverTime( CommonUtils.TimeDate(model.getOverTime()));
                    }
                    //实体类添加到集合
                    roadBlockList.add(roadBlock);
            }
            boolean result = false;
            Console.log("获取公路阻断信息数据条数-longdistanceCarList:" + roadBlockList.size());
            if (roadBlockList.size() > 0) {
                //保存或者更新数据
                result = iRoadBlockService.saveOrUpdateBatch(roadBlockList, roadBlockList.size());
                if (result) {
                    Console.log("获取公路阻断信息请求成功 数据更新" + roadBlockList.size() + " 条");
                    log.setDataCount(roadBlockList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("公路阻断信息保存成功");
                } else {
                    Console.log("公路阻断信息请求失败");
                    log.setContent("公路阻断信息保存失败");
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
