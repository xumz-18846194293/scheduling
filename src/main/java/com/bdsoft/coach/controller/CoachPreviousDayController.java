package com.bdsoft.coach.controller;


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
import com.bdsoft.coach.service.ICoachPreviousDayService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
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
 * 长途大巴-前一天到岗客流 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@RestController
@RequestMapping("/coachPreviousDay")
public class CoachPreviousDayController {

    @Autowired
    private ICoachPreviousDayService iCoachPreviousDayService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;



    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………长途大巴-前一天到岗客流信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getCoachPreviousDay");
        Console.log("长途大巴-前一天到岗客流信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    /**
     * 导入长途大巴-前一天到岗客流信息
     */
    @RequestMapping("/setCoachPreviousDay")
    public void setCoachPreviousDay(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取长途大巴前一天到岗客流信息");
        log.setInterfaceNameUrl("/coachPreviousDay/setCoachPreviousDay");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            //长途大巴-前一天到岗客流信息接口地址
            String GetCoachPreviousDay_URL = iSysConfigService.getValueforName("GetCoachPreviousDay_URL");
            //长途大巴-前一天到岗客流信息csv文件本地临时路径
            String GetCoachPreviousDay_FILE_PATH = iSysConfigService.getValueforName("GetCoachPreviousDay_FILE_PATH");

            //删除临时文件
            FileUtil.del(GetCoachPreviousDay_FILE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetCoachPreviousDay_URL, FileUtil.file(GetCoachPreviousDay_FILE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("长途大巴-前一天到岗客流信息Download size: " + reslutOneSize);

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();
            //读取csv临时文件
            Console.log("文件存放位置" + GetCoachPreviousDay_FILE_PATH);
            final List<CoachPreviousDayModel> TrainnYehcresult = reader.read(ResourceUtil.getReader(GetCoachPreviousDay_FILE_PATH, CharsetUtil.CHARSET_UTF_8), CoachPreviousDayModel.class);
            Console.log("文件读取数据条数" + TrainnYehcresult.size());

            List<CoachPreviousDay> coachPreviousDayList = new ArrayList<CoachPreviousDay>();
            //遍历临时文件
            for (CoachPreviousDayModel model : TrainnYehcresult) {
                CoachPreviousDay coachPreviousDay = new CoachPreviousDay();
                BeanUtils.copyProperties(model, coachPreviousDay);
                coachPreviousDay.setCreateDate(new Date());
                coachPreviousDayList.add(coachPreviousDay);
            }
            boolean result = false;
            Console.log("获取长途大巴-前一天到岗客流信息数据条数-longdistanceCarList:" + coachPreviousDayList.size());
            if (coachPreviousDayList.size() > 0) {
                //保存或者更新数据
                result = iCoachPreviousDayService.saveOrUpdateBatch(coachPreviousDayList, coachPreviousDayList.size());
                if (result) {
                    Console.log("获取长途大巴-前一天到岗客流信息请求成功 数据更新" + coachPreviousDayList.size() + " 条");
                    log.setDataCount(coachPreviousDayList.size());
                    log.setContent("长途大巴-前一天到岗客流信息保存成功");
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("长途大巴-前一天到岗客流信息请求失败");
                    log.setContent("长途大巴-前一天到岗客流信息保存失败");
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
