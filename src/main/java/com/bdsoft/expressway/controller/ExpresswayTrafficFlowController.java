package com.bdsoft.expressway.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.coach.entity.CoachPreviousDay;
import com.bdsoft.coach.model.CoachPreviousDayModel;
import com.bdsoft.expressway.entity.ExpresswayTrafficFlow;
import com.bdsoft.expressway.model.ExpresswayTrafficFlowModel;
import com.bdsoft.expressway.service.IExpresswayTrafficFlowService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.net.FileNameMap;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 高速公路车流量客流数据 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@RestController
@RequestMapping("/expresswayTrafficFlow")
public class ExpresswayTrafficFlowController {

    @Autowired
    private IExpresswayTrafficFlowService iExpresswayTrafficFlowService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………高速公路车流量客流数据信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getExpresswayTrafficFlow");
        Console.log("高速公路车流量客流数据信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    /**
     * 高速公路车流量客流数据信息
     */
    @RequestMapping("/setExpresswayTrafficFlow")
    public void setExpresswayTrafficFlow(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取高速公路车流量客流数据信息");
        log.setInterfaceNameUrl("/expresswayTrafficFlow/setExpresswayTrafficFlow");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途大巴-前一天到岗客流信息接口地址
            String GetExpresswayTrafficFlow_URL = iSysConfigService.getValueforName("GetExpresswayTrafficFlow_URL");
            //长途大巴-前一天到岗客流信息csv文件本地临时路径
            String GetExpresswayTrafficFlow_FILE_PATH = iSysConfigService.getValueforName("GetExpresswayTrafficFlow_FILE_PATH");


            //删除临时文件
            FileUtil.del(GetExpresswayTrafficFlow_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetExpresswayTrafficFlow_URL, FileUtil.file(GetExpresswayTrafficFlow_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("高速公路车流量客流数据信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetExpresswayTrafficFlow_FILE_PATH);
            final List<ExpresswayTrafficFlowModel> expresswayTrafficFlowModels = reader.read(ResourceUtil.getReader(GetExpresswayTrafficFlow_FILE_PATH, CharsetUtil.CHARSET_GBK), ExpresswayTrafficFlowModel.class);
            Console.log("文件读取数据条数" + expresswayTrafficFlowModels.size());

            List<ExpresswayTrafficFlow> expresswayTrafficFlowList = new ArrayList<ExpresswayTrafficFlow>();
            //遍历临时文件
            for (ExpresswayTrafficFlowModel model : expresswayTrafficFlowModels) {
                ExpresswayTrafficFlow expresswayTrafficFlow = new ExpresswayTrafficFlow();
                BeanUtils.copyProperties(model, expresswayTrafficFlow);
                expresswayTrafficFlow.setCreateDate(new Date());
                expresswayTrafficFlowList.add(expresswayTrafficFlow);
            }
            boolean result = false;
            Console.log("高速公路车流量客流数据信息数据条数-expresswayTrafficFlowList:" + expresswayTrafficFlowList.size());
            if (expresswayTrafficFlowList.size() > 0) {
                //保存或者更新数据
                result = iExpresswayTrafficFlowService.saveOrUpdateBatch(expresswayTrafficFlowList, expresswayTrafficFlowList.size());
                if (result) {
                    Console.log("高速公路车流量客流数据信息请求成功 数据更新" + expresswayTrafficFlowList.size() + " 条");
                    log.setDataCount(expresswayTrafficFlowList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                    log.setContent("高速公路车流量客流数据信息保存成功");
                } else {
                    Console.log("高速公路车流量客流数据信息请求失败");
                    log.setContent("高速公路车流量客流数据信息保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
                }
            } else {
                log.setContent("无数据更新");
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setDataCount(0);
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
