package com.bdsoft.coachCarMessage.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.text.csv.CsvReader;
import cn.hutool.core.text.csv.CsvUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.coachCarMessage.entity.Bfaa04DrvnTrainnVehic;
import com.bdsoft.coachCarMessage.model.Bfaa04DrvnTrainnVehicModel;
import com.bdsoft.coachCarMessage.service.IBfaa04DrvnTrainnVehicService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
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
 * 教练车信息 前端控制器
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-07
 */
@RestController
@RequestMapping("/bfaa04DrvnTrainnVehic")
public class Bfaa04DrvnTrainnVehicController {

    @Autowired //注入教练车service
    public IBfaa04DrvnTrainnVehicService iBfaa04DrvnTrainnVehicService;

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Autowired //注入系统配置service
    ISysConfigService iSysConfigService;


    /*
     * 定时任务1
     * */
    public void timedTask() {
        Console.log("……………教练车信息定时任务调用……………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("getTrainnVehic");
        Console.log("教练车信息获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }


    //获取教练员信息接口
    @RequestMapping("/getCoachMessage")
    public void getCoachMessage() {
        SysLog log = new SysLog();
        log.setInterfaceName("获取教练车信息");
        log.setInterfaceNameUrl("/bfaa04DrvnTrainnVehic/getCoachMessage");
        log.setType("外部接入数据程序监测内容");
        log.setStartTime(new Date());
        try {
            String GetVehicURL = iSysConfigService.getValueforName("GetTrainnVehic_one");
            String GetVehicURL_PATH = iSysConfigService.getValueforName("GetTrainnVehic_FILE_ONE_PATH");
            //存放log
            List<String> loglist = new ArrayList<>();
            Console.log("获取教练车信息接口one_URL：" + GetVehicURL);
            //删除临时文件
            FileUtil.del(GetVehicURL_PATH);
            //请求文件下载到临时文件
            long reslutOneSize = HttpUtil.downloadFile(GetVehicURL, FileUtil.file(GetVehicURL_PATH));
            if(reslutOneSize == 0){
                log.setCode(ResultEnum.SUCCESS.getCode());
                log.setContent("文件数据条数为0");
                log.setDataCount(0);
                return;
            }
            Console.log("获取教练车信息Download size: " + reslutOneSize);//104654

            //创建csv文件读取流
            final CsvReader reader = CsvUtil.getReader();

            //读取csv临时文件
            Console.log("文件存放位置" + GetVehicURL_PATH);
            final List<Bfaa04DrvnTrainnVehicModel> TrainnVehicresult = reader.read(ResourceUtil.getReader(GetVehicURL_PATH, CharsetUtil.CHARSET_UTF_8), Bfaa04DrvnTrainnVehicModel.class);
            Console.log("文件读取数据条数" + TrainnVehicresult.size());

            boolean result = false;
            //创建实体类list集合，
            List<Bfaa04DrvnTrainnVehic> trainnVehicList = new ArrayList<Bfaa04DrvnTrainnVehic>();
            //遍历临时文件一
            for (Bfaa04DrvnTrainnVehicModel trainnVehicOne : TrainnVehicresult) {
                Bfaa04DrvnTrainnVehic bfaa04DrvnTrainnVehic = new Bfaa04DrvnTrainnVehic();
//                //判断是否之前抽取过
//                if (redisUtil.get(trainnVehicOne.getId()) != null) {
//                    continue;
//                }
                //判断数据是否非空
                if(!trainnVehicOne.getId().isEmpty() && trainnVehicOne.getId() != null){
                    //copy文件的值到实体类
                    BeanUtils.copyProperties(trainnVehicOne, bfaa04DrvnTrainnVehic);
                    //date时间单独处理转换
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getCreateTime())){
                        bfaa04DrvnTrainnVehic.setCreateTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getCreateTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getEditedTime())){
                        bfaa04DrvnTrainnVehic.setEditedTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getEditedTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getQuitTime())){
                        bfaa04DrvnTrainnVehic.setQuitTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getQuitTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getUpdateTime())){
                        bfaa04DrvnTrainnVehic.setUpdateTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getUpdateTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getCarRegTime())){
                        bfaa04DrvnTrainnVehic.setCarRegTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getCarRegTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getCloseBussinessTime())){
                        bfaa04DrvnTrainnVehic.setCloseBussinessTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getCloseBussinessTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getVehicUpdateTime())){
                        bfaa04DrvnTrainnVehic.setVehicUpdateTime(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getVehicUpdateTime()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getCreateDate())){
                        bfaa04DrvnTrainnVehic.setCreateDate(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getCreateDate()));
                    }
                    if (!StrUtil.isBlankIfStr(trainnVehicOne.getUpdateDate())){
                        bfaa04DrvnTrainnVehic.setUpdateDate(CommonUtils.OnlinecarHailingDate(trainnVehicOne.getUpdateDate()));
                    }

                    //实体类添加到集合
                    trainnVehicList.add(bfaa04DrvnTrainnVehic);
                    loglist.add(bfaa04DrvnTrainnVehic.getId());
                }


            }

            Console.log("数据条数-bfaa03DrvnTrainnCoachList:" + trainnVehicList.size());
            if (trainnVehicList.size() > 0) {
                //保存或者更新数据
                result = iBfaa04DrvnTrainnVehicService.saveOrUpdateBatch(trainnVehicList, trainnVehicList.size());
                if (result) {
                    Console.log("请求成功 数据更新" + trainnVehicList.size() + " 条");
                    log.setContent(Joiner.on(",").join(loglist));
                    log.setDataCount(trainnVehicList.size());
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
