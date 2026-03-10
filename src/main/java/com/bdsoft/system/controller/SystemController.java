package com.bdsoft.system.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.cron.CronUtil;
import cn.hutool.cron.Scheduler;
import cn.hutool.json.JSONUtil;
import cn.hutool.setting.Setting;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.GpsData;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.mq.service.MessageProducer;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.system.entity.SysConfig;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import org.apache.hadoop.hbase.client.Scan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;

import javax.annotation.Resource;
import javax.jms.Destination;
import java.util.*;

import static com.bdsoft.util.CommonUtils.GpsDataAssignmentLKYW;
import static com.bdsoft.util.CommonUtils.GpsDataAssignmentWYC;

/**
 * 描述
 *
 * @author 刘雨晨
 * @version 1.0
 * @date 2022/03/09 09:53:36
 */
@RestController
@RequestMapping("/schedulingSystem")
public class SystemController {

    @Autowired
    public RedisUtil redisUtil;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    ISysConfigService iSysConfigService;

    @Resource
    private HBaseService hbaseService;

    @Resource
    private MessageProducer messageProducer;

    /*
     * 定时任务启动CronUtil.restart();
     * */
    @RequestMapping("/setTaskState")
    public ResultData starTask(String state){
        if("1".equals(state)){
            //支持秒级别定时任务
            CronUtil.setCronSetting(CommonUtils.getcronConfig());
            CronUtil.setMatchSecond(true);
            CronUtil.start();
            return new ResultData(ResultEnum.SUCCESS).setMessage("定时任务成功启动");
        }else{
            CronUtil.stop();
            return new ResultData(ResultEnum.SUCCESS).setMessage("定时任务成功停止");
        }
    }
    /**
     * @description: 前端获取redis里的 HBASE 数据量，与mq数据量
     * @author 徐明志
     * @date 2023/9/1 11:37
     * @version 1.0
     */
    @RequestMapping("/getRedisData")
    public ResultData getRedisData(){
        try {
            Map<String,Integer> resultMap = new HashMap<>();
            String today = CommonUtils.getTodayDate();
            //网约车GPS数据redis计数保存
            Integer count = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_GPS_COUNT_PREFIX);
            resultMap.put("redis_wyc",count==null?0:count);

            //网约车运单数据redis计数过保存
            Integer count_wycdd = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_SINGLE_COUNT_PREFIX);
            resultMap.put("redis_wycdd",count_wycdd==null?0:count_wycdd);

            //两客一危GPS(总数)数据redis计数保存
            Integer count_lkyw = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_LKYW_CAR_GPS_COUNT_PREFIX);
            resultMap.put("redis_lkyw",count_lkyw==null?0:count_lkyw);

            //mq勤务计数
            Integer count_qw = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_QW);
            resultMap.put("mq_qw",count_qw==null?0:count_qw);

            //mq公用计数
            Integer count_public = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_PUBLIC);
            resultMap.put("mq_public",count_public==null?0:count_public);

            //mq省际客运
            Integer count_sjkywf = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_SJKYWF);
            resultMap.put("mq_sjkywf",count_sjkywf==null?0:count_sjkywf);


            //两客一危GPS(危险品WX)数据redis计数保存
            Integer count_wx = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WX_CAR_GPS_COUNT_PREFIX);
            resultMap.put("redis_wx",count_wx==null?0:count_wx);

            //两客一危GPS(省际SJ)数据redis计数保存
            Integer count_sj = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_SJ_CAR_GPS_COUNT_PREFIX);
            resultMap.put("redis_sj",count_sj==null?0:count_sj);

            //两客一危GPS(旅游LY)数据redis计数保存
            Integer count_ly = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_LY_CAR_GPS_COUNT_PREFIX);
            resultMap.put("redis_ly",count_ly==null?0:count_ly);
            return new ResultData(resultMap).setMessage("数据获取这个");
        }catch (Exception e){
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("入库hbase的计数数据定时入库失败");
        }
    }
    /*
     * 定时任务重启
     * */
    @RequestMapping("/restartTask")
    public ResultData restartTask(){
        Scheduler scheduler = CronUtil.getScheduler();
        if(scheduler.isStarted()){
            CronUtil.setCronSetting(CommonUtils.getcronConfig());
            CronUtil.restart();
            return new ResultData(ResultEnum.SUCCESS).setMessage("定时任务成功重启");
        }else{
            return new ResultData(ResultEnum.SUCCESS).setMessage("请先启动定时任务");
        }
    }

    /*
     * 获取定时任务状态
     * */
    @RequestMapping("/getTaskState")
    public ResultData getTaskState(){
        Scheduler scheduler = CronUtil.getScheduler();
        String state = "";
        if(scheduler.isStarted()){
            state = "1";
        }else{
            state = "0";
        }
        return new ResultData(state,"定时任务状态获取成功");
    }

    /**
     * 清除Redis缓存
     */
    @RequestMapping("/allRemoveRedis")
    public ResultData setUpRedis(String redisState) {
        SysLog orderLog = new SysLog();
        orderLog.setInterfaceName("清除Redis缓存,情况Redis存储的所有订单id");
        orderLog.setInterfaceNameUrl("/commissionTransport/allRemoveRedis");
        orderLog.setStartTime(new Date());
        orderLog.setParams(redisState);
        orderLog.setType("内部系统");
        String result = "";
        try {
            if (redisState != null && redisState.equals("false")) {
                redisUtil.AllRemove();
                result = "已清除所有Redis缓存";
                orderLog.setContent(result);
                orderLog.setCode(ResultEnum.SUCCESS.getCode());
                Console.log(result);

            } else {
                result = "清除Redis缓存失败，如想清除缓存请传递正确参数 ?redisState=false";
                orderLog.setContent(result);
                orderLog.setCode(ResultEnum.FAIL.getCode());
                Console.log(result);
            }
        } catch (Exception e) {
            e.printStackTrace();
            result = "程序异常:" + e.getMessage();
            orderLog.setContent(result);
            orderLog.setCode(ResultEnum.FAIL.getCode());
        }
        //保存日志
        orderLog.setCreateTime(new Date());
        orderLog.setEndTime(new Date());
        iSysLogService.save(orderLog);
        return new ResultData(ResultEnum.SUCCESS,result);
    }


    /*
     * 获取配置
     * */
    @RequestMapping("/getCongfig")
    public Object getCongfig(){
        List<SysConfig> sysConfigList = iSysConfigService.list();
        return sysConfigList;
    }


    /*
     * 测试gpsMQ
     * */
    @RequestMapping("/testMq")
    public Object testMq(){
        Scan scan = new Scan();
        List<Map<String,String>> jwdList= new ArrayList<>();
        Map<String, Map<String, String>> resultScannerlkyw = hbaseService.queryData("passenger_dangerous_car_gps",  scan);
        int count = 0;
        for (Map value : resultScannerlkyw.values()) {
            count++;
            if(count>100){
                continue;
            }
            PassDangCarGps passDangCarGps =   BeanUtil.toBeanIgnoreCase(value, PassDangCarGps.class, false);

            GpsData gpsData = GpsDataAssignmentLKYW(passDangCarGps);
            gpsData.setUuid(IdUtil.simpleUUID());
            Console.log("查询数据"+JSONUtil.toJsonStr(gpsData));
            messageProducer.sendQueue(JSONUtil.toJsonStr(gpsData));
        }
        Map<String, Map<String, String>> resultScannerwyc = hbaseService.queryData("online_car_hailing_gps",  scan);
        count = 0;
        for (Map value : resultScannerwyc.values()) {
            count++;
            if(count>100){
                continue;
            }
            OnlineCarHailingGPS onlineCarHailingGPS =   BeanUtil.toBeanIgnoreCase(value, OnlineCarHailingGPS.class, false);

            GpsData gpsData = GpsDataAssignmentWYC(onlineCarHailingGPS);
            gpsData.setUuid(IdUtil.simpleUUID());
            Console.log("查询数据"+JSONUtil.toJsonStr(gpsData));
            messageProducer.sendQueue(JSONUtil.toJsonStr(gpsData));
        }
        return "发送成功";
    }

}
