package com.bdsoft.onlineCarHailing.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.onlineCarHailing.entity.OnlineCarHailingEnterprise;
import com.bdsoft.onlineCarHailing.model.OnlineCarHailingEnterpriseModel;
import com.bdsoft.onlineCarHailing.service.IOnlineCarHailingEnterpriseService;
import com.bdsoft.passengerFlow.entity.BusPassengerFlow;
import com.bdsoft.passengerFlow.model.BusPassengerFlowModel;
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
 * 网约车企业信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@RestController
@RequestMapping("/onlineCarHailingEnterprise")
public class OnlineCarHailingEnterpriseController {

    @Autowired
    private IOnlineCarHailingEnterpriseService iOnlineCarHailingEnterpriseService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("………………网约车企业信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getOnlineCarHailingEnterprise");
        Console.log("网约车企业信息获取接口链接=="+url);
        HttpUtil.get(url);
    }

    /**
     * 导入网约车驾驶人信息
     */
    @RequestMapping("/setOnlineCarHailingEnterprise")
    public void setOnlineCarHailingEnterprise(){
        SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = sim.format(new Date());

        SysLog log = new SysLog();
        log.setInterfaceName("获取网约车企业信息");
        log.setInterfaceNameUrl("/onlineCarHailingEnterprise/setOnlineCarHailingEnterprise");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //网约车企业信息接口地址
            String GetOnlineCarHailingEnterprise_URL = iSysConfigService.getValueforName("GetOnlineCarHailingEnterprise_URL");
            //网约车企业信息csv文件本地临时路径
            String GetOnlineCarHailingEnterprise_FILE_PATH = iSysConfigService.getValueforName("GetOnlineCarHailingEnterprise_FILE_PATH");
//            删除临时文件
            FileUtil.del(GetOnlineCarHailingEnterprise_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetOnlineCarHailingEnterprise_URL, FileUtil.file(GetOnlineCarHailingEnterprise_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("网约车企业信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetOnlineCarHailingEnterprise_FILE_PATH);
            final List<OnlineCarHailingEnterpriseModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetOnlineCarHailingEnterprise_FILE_PATH, CharsetUtil.CHARSET_GBK), OnlineCarHailingEnterpriseModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            //创建实体类list集合，
            List<OnlineCarHailingEnterprise> onlineCarHailingEnterpriseList = new ArrayList<OnlineCarHailingEnterprise>();
            //遍历临时文件
            for (OnlineCarHailingEnterpriseModel model : TrainnYehcresult) {
                OnlineCarHailingEnterprise onlineCarHailingEnterprise = new OnlineCarHailingEnterprise();
                if (!model.getId().isEmpty() && model.getId()!=null){
                    //copy文件的值到实体类
                    BeanUtils.copyProperties(model, onlineCarHailingEnterprise);
                    //date时间单独处理转换
                    onlineCarHailingEnterprise.setStartDate( CommonUtils.OnlinecarHailingDate(model.getStartDate()));
                    onlineCarHailingEnterprise.setEndDate( CommonUtils.OnlinecarHailingDate(model.getEndDate()));
                    onlineCarHailingEnterprise.setAddothertime( CommonUtils.OnlinecarHailingDate(model.getAddothertime()));
                    onlineCarHailingEnterprise.setEditothertime( CommonUtils.OnlinecarHailingDate(model.getEditothertime()));
                    onlineCarHailingEnterprise.setCreateTime( CommonUtils.OnlinecarHailingDate(model.getCreateTime()));
                    onlineCarHailingEnterprise.setUpdateTime( CommonUtils.OnlinecarHailingDate(model.getUpdateTime()));
                    onlineCarHailingEnterprise.setCreateDate( CommonUtils.OnlinecarHailingDate(model.getCreateDate()));
                    onlineCarHailingEnterprise.setUpdateDate( CommonUtils.OnlinecarHailingDate(model.getUpdateDate()));
                    onlineCarHailingEnterprise.setWarehousingTime(sim.parse(format));
                    onlineCarHailingEnterprise.setEditTime(CommonUtils.OnlinecarHailingDate(model.getEditTime()));
                    onlineCarHailingEnterprise.setLhDate(CommonUtils.OnlinecarHailingDate(model.getLhDate()));
                    onlineCarHailingEnterprise.setZxTime(CommonUtils.OnlinecarHailingDate(model.getZxTime()));
                    onlineCarHailingEnterprise.setFyTime(CommonUtils.OnlinecarHailingDate(model.getFyTime()));
                    onlineCarHailingEnterprise.setTyTimeStart(CommonUtils.OnlinecarHailingDate(model.getTyTimeStart()));
                    onlineCarHailingEnterprise.setTyTimeEnd(CommonUtils.OnlinecarHailingDate(model.getTyTimeEnd()));
                    //实体类添加到集合
                    onlineCarHailingEnterpriseList.add(onlineCarHailingEnterprise);
                }
            }

            boolean result = false;
            Console.log("获取网约车企业信息数据条数-longdistanceCarList:" + onlineCarHailingEnterpriseList.size());
            if (onlineCarHailingEnterpriseList.size() > 0) {
                //保存或者更新数据
                result = iOnlineCarHailingEnterpriseService.saveOrUpdateBatch(onlineCarHailingEnterpriseList, onlineCarHailingEnterpriseList.size());
                if (result) {
                    Console.log("获取网约车企业信息请求成功 数据更新" + onlineCarHailingEnterpriseList.size() + " 条");
                    log.setDataCount(onlineCarHailingEnterpriseList.size());
                    log.setContent("网约车企业信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("网约车企业信息请求失败");
                    log.setContent("网约车企业信息保存失败");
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
        }
        finally {
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            //保存日志
            iSysLogService.save(log);
        }

    }


}


