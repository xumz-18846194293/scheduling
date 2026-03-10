package com.bdsoft.onlineCarHailingGPS.service.impl;

import cn.hutool.core.lang.Console;
import cn.hutool.json.JSONUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.GpsData;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.mq.service.MessageProducer;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.service.OnlineCarHailingGPSService;
import com.bdsoft.system.controller.SystemController;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisGeoUtil;
import com.bdsoft.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.TimeUnit;
import static com.bdsoft.util.CommonUtils.GpsDataAssignmentWYC;

/**
 *  网约车GPS 服务实现类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
@Service
public class OnlineCarHailingGPSServiceImpl implements OnlineCarHailingGPSService {

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Resource
    private HBaseService hbaseService;

    @Resource
    private MessageProducer messageProducer;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private RedisUtil redisUtil;


    /**
     * 把网约车数据存入redis
     * @Author: wzk
     * @Date: 2022-6-30 15:11
     * @Param: [carHailingGPSList]
     * @return: void
     **/
    @Override
    public void setWycGPSDataToRedis(List<OnlineCarHailingGPS> carHailingGPSList){
        try {
            GeoOperations geoOperations = redisTemplate.opsForGeo();
            // 坐标对象
            Point point;
            //GEO对象
            RedisGeoCommands.GeoLocation geoLocation;
            for(int i = 0,length = carHailingGPSList.size(); i < length; i++) {
                point = new Point(Double.parseDouble(carHailingGPSList.get(i).getLon()),
                        Double.parseDouble(carHailingGPSList.get(i).getLat()));
                geoLocation = new RedisGeoCommands.GeoLocation(carHailingGPSList.get(i).getVehicleLicense(), point);
                geoOperations.add(RedisGeoUtil.GEO_KEY, geoLocation);
                // 通过外部集合引用坐标数据进行过期时间设置，过期删除操作见 RedisKeyExpirationListener.onMessage
                redisTemplate.opsForValue().set(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + carHailingGPSList.get(i).getVehicleLicense(), JSONUtil.toJsonStr(carHailingGPSList.get(i)),
                        JtwGPSConstant.REDIS_KEY_GPS_EXPIR_TIME_SECONDS, TimeUnit.SECONDS);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @description: 网约车gps数据发送到消息队列中
     * @author 徐明志
     * @date 2023/9/1 10:55
     * @version 1.0
     */
    @Override
    public void sendingMQGPS(List<OnlineCarHailingGPS> onlineCarHailingGPSList) {
        for (OnlineCarHailingGPS onlineCarHailingGPS:onlineCarHailingGPSList) {
            GpsData gpsData = GpsDataAssignmentWYC(onlineCarHailingGPS);
            messageProducer.sendQueue(JSONUtil.toJsonStr(gpsData));
            redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_QW);
        }
    }

    /* * @Title: saveOnlineCarHailingGPS
     * @Description: 保存网约车GPS信息方法
     * @param: [datastr]
     * @return: void
     * @author: 徐明志
     * @throws
     */
    @Override
    public void saveOnlineCarHailingGPS(List<OnlineCarHailingGPS> carHailingGPSList) {
        try {
            //处理UUID 格式为 时间戳_车牌号_uuid
            for (OnlineCarHailingGPS onlineCarHailingGPS:carHailingGPSList) {
                onlineCarHailingGPS.setUuid(CommonUtils.getHbaseUuid(onlineCarHailingGPS.getVehicleLicense(),onlineCarHailingGPS.getGpsTime()));
                //数据存入Redis 为了查询定位
                redisUtil.set(onlineCarHailingGPS.getVehicleLicense(),JSONUtil.toJsonStr(onlineCarHailingGPS));
                //网约车GPS数据进行计数
                redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_GPS_COUNT_PREFIX);
            }
            //存入HBASE
            String tableName = "online_car_hailing_gps";
            int count =  hbaseService.putListData(tableName,carHailingGPSList,"data",OnlineCarHailingGPS.class,"uuid");

        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
