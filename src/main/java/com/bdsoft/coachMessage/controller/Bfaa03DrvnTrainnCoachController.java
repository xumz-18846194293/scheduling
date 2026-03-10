package com.bdsoft.coachMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.coachMessage.entity.Bfaa03DrvnTrainnCoach;
import com.bdsoft.coachMessage.model.Bfaa03DrvnTrainnCoachModel;
import com.bdsoft.coachMessage.service.IBfaa03DrvnTrainnCoachService;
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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 教练员信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-07
 */
@RestController
@RequestMapping("/bfaa03DrvnTrainnCoach")
public class Bfaa03DrvnTrainnCoachController {

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;

    @Autowired // 注入教练员service层
    public IBfaa03DrvnTrainnCoachService iBfaa03DrvnTrainnCoachService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……教练员信息定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url =  myiSysConfigService.getValueforName("getCoachMessage");
        Console.log("教练员信息获取接口链接=="+url);
        String result1 = HttpUtil.get(url);
    }

    //获取教练员信息接口
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage(){
        SysLog log = new SysLog();
        log.setInterfaceName("获取教练员信息接口");
        log.setInterfaceNameUrl("/bfaa03DrvnTrainnCoach/getCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            String GetCoachURL_one = iSysConfigService.getValueforName("getCoachMessageUrl");
            String GetCoachURL_ONE_PATH = iSysConfigService.getValueforName("GetCoachMessage_FILE_PATH");

            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("获取教练员信息接口one_URL：" + GetCoachURL_one);
//            //删除临时文件
            FileUtil.del(GetCoachURL_ONE_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetCoachURL_one, FileUtil.file(GetCoachURL_ONE_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取教练员信息Download size: " + reslutOneSize);//104654
            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("文件存放位置"+GetCoachURL_ONE_PATH);
            final List<Bfaa03DrvnTrainnCoachModel> CoachOneresult = reader.read(ResourceUtil.getReader(GetCoachURL_ONE_PATH, CharsetUtil.CHARSET_GBK),Bfaa03DrvnTrainnCoachModel.class);
            Console.log("文件读取数据条数"+CoachOneresult.size());
            //创建实体类list集合，
            List<Bfaa03DrvnTrainnCoach> bfaa03DrvnTrainnCoachList = new ArrayList<Bfaa03DrvnTrainnCoach>();
            //遍历临时文件一
            for (Bfaa03DrvnTrainnCoachModel trainnCoachOne : CoachOneresult) {
                Bfaa03DrvnTrainnCoach bfaa03DrvnTrainnCoach = new Bfaa03DrvnTrainnCoach();
                //copy文件的值到实体类
                BeanUtils.copyProperties(trainnCoachOne, bfaa03DrvnTrainnCoach);
                //date时间单独处理
                if (!StrUtil.isBlankIfStr(trainnCoachOne.getBirthday())){
                    bfaa03DrvnTrainnCoach.setBirthday(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getBirthday()));
                }
                if (!StrUtil.isBlankIfStr(trainnCoachOne.getDriverLicenseTime())){
                    System.out.println(trainnCoachOne.getId());
                    bfaa03DrvnTrainnCoach.setDriverLicenseTime(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getDriverLicenseTime()));
                }

                if (!StrUtil.isBlankIfStr(trainnCoachOne.getCreateDate())){
                    bfaa03DrvnTrainnCoach.setCreateDate(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getCreateDate()));
                }
                if (!StrUtil.isBlankIfStr(trainnCoachOne.getCreateTime())){
                    bfaa03DrvnTrainnCoach.setCreateTime(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getCreateTime()));
                }
                if (!StrUtil.isBlankIfStr(trainnCoachOne.getUpdateDate())){
                    bfaa03DrvnTrainnCoach.setUpdateDate(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getUpdateDate()));
                }
                if (!StrUtil.isBlankIfStr(trainnCoachOne.getUpdateTime())){
                    bfaa03DrvnTrainnCoach.setUpdateTime(CommonUtils.OnlinecarHailingDate(trainnCoachOne.getUpdateTime()));
                }

                //实体类添加到集合
                bfaa03DrvnTrainnCoachList.add(bfaa03DrvnTrainnCoach);
                loglist.add(bfaa03DrvnTrainnCoach.getId());
            }
            boolean result = false;
            Console.log("数据条数-bfaa03DrvnTrainnCoachList:"+bfaa03DrvnTrainnCoachList.size());
            if (bfaa03DrvnTrainnCoachList.size() > 0) {
                //保存或者更新数据
                result = iBfaa03DrvnTrainnCoachService.saveOrUpdateBatch(bfaa03DrvnTrainnCoachList, bfaa03DrvnTrainnCoachList.size());
                if (result) {
                    Console.log("请求成功 数据更新" + bfaa03DrvnTrainnCoachList.size() + " 条");
                    log.setContent(Joiner.on(",").join(loglist));
                    log.setDataCount(bfaa03DrvnTrainnCoachList.size());
                    log.setCode(ResultEnum.SUCCESS.getCode());
                } else {
                    Console.log("请求失败");
                    log.setContent("数据保存失败");
                    log.setDataCount(0);
                    log.setCode(ResultEnum.FAIL.getCode());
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
