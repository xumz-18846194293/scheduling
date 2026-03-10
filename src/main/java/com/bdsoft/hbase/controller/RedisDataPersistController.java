package com.bdsoft.hbase.controller;

import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.ISysCountService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 将redis中每日统计的HBase计数的数据定时入库
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName RedisDataPersistController.java
 * @createTime 2022年07月20日 10:28:00
 */
@RestController
@RequestMapping("/hbase/redisDataPersist")
@Slf4j
public class RedisDataPersistController {

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    private ISysCountService sysCountService;

    @Autowired
    public RedisUtil redisUtil;

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        // 入库hbase的计数数据定时入库
        ThreadUtil.execute(new Runnable() {
            @Override
            public void run() {
                String url = myiSysConfigService.getValueforName("redisIncrStat");
                log.info("…………将redis中每日统计的HBase计数的数据定时入库开始………"+url);
                HttpUtil.get(url);
            }
        });
    }

    /**
     * 把统计的入库hbase的计数数据定时入库
     * @Author: wzk
     * @Date: 2022-7-20 10：31
     * @return: ResultData
     **/
    @GetMapping("/redisIncrStat")
    public ResultData extractNzbb(){
        SysLog log = new SysLog();
        log.setInterfaceName("入库hbase的计数数据定时入库");
        log.setInterfaceNameUrl("/hbase/redisDataPersist/redisIncrStat");
        log.setStartTime(new Date());
        log.setType("内部系统");
        try {
            String today = CommonUtils.getTodayDate();
            //网约车GPS数据redis计数保存
            Integer count = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_GPS_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.ONLINE_CAR_HAILING_GPS, count==null?0:count, today);

            //网约车运单数据redis计数过保存
            Integer count_wycdd = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_SINGLE_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION, count_wycdd==null?0:count_wycdd, today);

            //两客一危GPS(总数)数据redis计数保存
            Integer count_lkyw = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_LKYW_CAR_GPS_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS, count_lkyw==null?0:count_lkyw, today);

            //mq勤务计数
            Integer count_qw = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_QW);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_QW, count_qw==null?0:count_qw, today);

            //mq公用计数
            Integer count_public = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_PUBLIC);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_PUBLIC, count_public==null?0:count_public, today);

            //mq省际客运
            Integer count_sjkywf = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_SJKYWF);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_SJKYWF, count_sjkywf==null?0:count_sjkywf, today);


            //两客一危GPS(危险品WX)数据redis计数保存
            Integer count_wx = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_WX_CAR_GPS_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_WX, count_wx==null?0:count_wx, today);

            //两客一危GPS(省际SJ)数据redis计数保存
            Integer count_sj = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_SJ_CAR_GPS_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_SJ, count_sj==null?0:count_sj, today);

            //两客一危GPS(旅游LY)数据redis计数保存
            Integer count_ly = redisUtil.getRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_LY_CAR_GPS_COUNT_PREFIX);
            sysCountService.setSysCount(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_LY, count_ly==null?0:count_ly, today);

            log.setCode(ResultEnum.SUCCESS.getCode());
            log.setContent("入库hbase的计数数据定时入库成功");
            log.setDataCount(count);
            return new ResultData(ResultEnum.SUCCESS).setMessage("入库hbase的计数数据定时入库成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("入库hbase的计数数据定时入库失败:" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("入库hbase的计数数据定时入库失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

}
