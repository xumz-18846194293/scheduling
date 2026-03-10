package com.bdsoft.trafficManagementBureau.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.coach.entity.CoachPreviousDay;
import com.bdsoft.coach.model.CoachPreviousDayModel;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.trafficManagementBureau.entity.TrafficManagementBureauPeople;
import com.bdsoft.trafficManagementBureau.model.TrafficManagementBureauPeopleModel;
import com.bdsoft.trafficManagementBureau.service.ITrafficManagementBureauPeopleService;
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
 * 交管局人违法信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@RestController
@RequestMapping("/trafficManagementBureauPeople")
public class TrafficManagementBureauPeopleController {

    @Autowired
    private ITrafficManagementBureauPeopleService iTrafficManagementBureauPeopleService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;



    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………交管局人违法信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrafficManagementBureauPeople");
        Console.log("交管局人违法信息定时任务调用==" + url);
        String result1 = HttpUtil.get(url);
    }

    /**
     * 导入长途大巴-前一天到岗客流信息
     */
    @RequestMapping("/setTrafficManagementBureauPeople")
    public void setTrafficManagementBureauPeople(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取交管局人违法信息");
        log.setInterfaceNameUrl("/trafficManagementBureauPeople/setTrafficManagementBureauPeople");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());

        try {
            //交管局人违法信息接口地址
            String GetTrafficManagementBureauPeople_URL = iSysConfigService.getValueforName("GetTrafficManagementBureauPeople_URL");
            //交管局人违法信息csv文件本地临时路径
            String GetTrafficManagementBureauPeople_FILE_PATH = iSysConfigService.getValueforName("GetTrafficManagementBureauPeople_FILE_PATH");

            //删除临时文件
            FileUtil.del(GetTrafficManagementBureauPeople_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetTrafficManagementBureauPeople_URL, FileUtil.file(GetTrafficManagementBureauPeople_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取交管局人违法信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetTrafficManagementBureauPeople_FILE_PATH);
            final List<TrafficManagementBureauPeopleModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetTrafficManagementBureauPeople_FILE_PATH, CharsetUtil.CHARSET_UTF_8), TrafficManagementBureauPeopleModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            List<TrafficManagementBureauPeople> trafficManagementBureauPeopleList = new ArrayList<TrafficManagementBureauPeople>();
            //遍历临时文件
            for (TrafficManagementBureauPeopleModel model : TrainnYehcresult) {
                TrafficManagementBureauPeople trafficManagementBureauPeople = new TrafficManagementBureauPeople();
                BeanUtils.copyProperties(model, trafficManagementBureauPeople);
                trafficManagementBureauPeople.setCreateDate(new Date());

                if (!StrUtil.isBlankIfStr(model.getCreateDate())){
                    trafficManagementBureauPeople.setCreateDate(CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getUpdateDate())){
                    trafficManagementBureauPeople.setUpdateDate(CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                }
                if (!StrUtil.isBlankIfStr(model.getDataUpdateTime())){
                    trafficManagementBureauPeople.setDataUpdateTime(CommonUtils.OnlinecarHailingDate(model.getDataUpdateTime()));
                }
                if (!StrUtil.isBlankIfStr(model.getIllegalTime())){
                    trafficManagementBureauPeople.setIllegalTime(CommonUtils.OnlinecarHailingDate(model.getIllegalTime()));
                }
                trafficManagementBureauPeopleList.add(trafficManagementBureauPeople);
            }
            boolean result = false;
            Console.log("获取交管局人违法信息数据条数-trafficManagementBureauPeopleList:" + trafficManagementBureauPeopleList.size());
            if (trafficManagementBureauPeopleList.size() > 0) {
                //保存或者更新数据
                result = iTrafficManagementBureauPeopleService.saveOrUpdateBatch(trafficManagementBureauPeopleList, trafficManagementBureauPeopleList.size());
                if (result) {
                    Console.log("获取交管局人违法信息请求成功 数据更新" + trafficManagementBureauPeopleList.size() + " 条");
                    log.setDataCount(trafficManagementBureauPeopleList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("获取交管局人违法信息保存成功");
                } else {
                    Console.log("获取交管局人违法信息请求失败");
                    log.setContent("获取交管局人违法信息保存失败");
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
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
        }finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }
    }

}
