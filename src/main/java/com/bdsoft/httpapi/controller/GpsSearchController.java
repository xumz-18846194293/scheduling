package com.bdsoft.httpapi.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.httpapi.model.WycGpsParamModel;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.util.RedisGeoUtil;
import com.bdsoft.util.RedisUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName WycGpsSearchController.java
 * @createTime 2022年06月30日 13:46:00
 */
@RestController
@RequestMapping("/gps")
@Slf4j
public class GpsSearchController {

    @Autowired
    RedisGeoUtil redisGeoUtil;

    @Autowired
    RedisUtil redisUtil;

    @Autowired
    private RedisTemplate redisTemplate;

    @GetMapping("/setWycGPSData")
    public String setWycGPSData(){
        GeoOperations geoOperations = redisTemplate.opsForGeo();
        Point point = new Point(116.30232200000000626823748461902141571044921875, 40.054023000000003345121513120830059051513671875);

        RedisGeoCommands.GeoLocation geoLocation = new RedisGeoCommands.GeoLocation("京A00001", point);
        geoOperations.add(RedisGeoUtil.GEO_KEY, geoLocation);
        OnlineCarHailingGPS gps = new OnlineCarHailingGPS();
        gps.setDriverName("郑睿明1");gps.setVehicleLicense("京A00001");gps.setLat("40.054023000000003345121513120830059051513671875");
        gps.setLon("116.30232200000000626823748461902141571044921875");gps.setSpeed("1");
        redisTemplate.opsForValue().set(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + "京A00001", JSONUtil.toJsonStr(gps),
                JtwGPSConstant.REDIS_KEY_GPS_EXPIR_TIME_SECONDS, TimeUnit.SECONDS);

        point = new Point(116.3031280000000626823748461902141571044921875, 40.054023000000003345121513120830059051513671875);
        geoLocation = new RedisGeoCommands.GeoLocation("京A00002", point);
        geoOperations.add(RedisGeoUtil.GEO_KEY, geoLocation);
        gps = new OnlineCarHailingGPS();
        gps.setDriverName("王大陆");gps.setVehicleLicense("京A00002");gps.setLat("40.054023000000003345121513120830059051513671875");
        gps.setLon("116.3031280000000626823748461902141571044921875");gps.setSpeed("2");
        redisTemplate.opsForValue().set(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + "京A00002", JSONUtil.toJsonStr(gps),
                JtwGPSConstant.REDIS_KEY_GPS_EXPIR_TIME_SECONDS, TimeUnit.SECONDS);

        point = new Point(116.30424100000000626823748461902141571044921875, 40.054023000000003345121513120830059051513671875);
        geoLocation = new RedisGeoCommands.GeoLocation("京A00003", point);
        geoOperations.add(RedisGeoUtil.GEO_KEY, geoLocation);
        gps = new OnlineCarHailingGPS();
        gps.setDriverName("刘天胡");gps.setVehicleLicense("京A00003");gps.setLat("40.054023000000003345121513120830059051513671875");
        gps.setLon("116.30424100000000626823748461902141571044921875");gps.setSpeed("3");
        redisTemplate.opsForValue().set(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + "京A00003", JSONUtil.toJsonStr(gps),
                JtwGPSConstant.REDIS_KEY_GPS_EXPIR_TIME_SECONDS, TimeUnit.SECONDS);
        return "SUCCESS";
    }

    @GetMapping("/getWycGPSData")
    public List<Point> getWycGPSData(){
        GeoOperations geoOperations = redisTemplate.opsForGeo();
        return geoOperations.position(RedisGeoUtil.GEO_KEY, "京A47280");
    }

    /**
     * 根据坐标和查询半径查询半径范围内的车辆信息
     * @Author: wzk
     * @Date: 2022-6-30 15:40
     * @Param: [model]
     * @return: com.bdsoft.util.ResultData
     * @throws:
     **/
    @GetMapping("/getWycGPSDataByParam")
    public ResultData getWycGPSDataByParam(WycGpsParamModel model){
        ResultData result = new ResultData(ResultEnum.SUCCESS);
        try {
            if (model.getLon() == null) {
                result.setMessage("缺少经度");
                result.setCode(ResultEnum.FAIL.getCode());
                return result;
            }
            if (model.getLat() == null) {
                result.setMessage("缺少纬度");
                result.setCode(ResultEnum.FAIL.getCode());
                return result;
            }
            if (model.getRadius() == null) {
                result.setMessage("缺少查询半径");
                result.setCode(ResultEnum.FAIL.getCode());
                return result;
            }
            redisTemplate.setValueSerializer(new StringRedisSerializer());
            GeoOperations geoOperations = redisTemplate.opsForGeo();
            // 把需要查询的点位存入redis
            String certId = setGpsDataToRedis(geoOperations, model);
            Map<String, Double> datas = redisGeoUtil.distanceInclude(certId, model.getRadius());
            Map map;
            List<Map> list = new ArrayList<>();
            for(Map.Entry entry : datas.entrySet()){
                map = new HashMap();
                String key = (String) entry.getKey();
                if(!key.contains(JtwGPSConstant.SEARCH_CENTER_CPH)) {
                    Object gpsData = redisUtil.get(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + key);
                    if(gpsData != null) {
                        OnlineCarHailingGPS gps = JSONUtil.toBean(gpsData.toString(), OnlineCarHailingGPS.class);
                        // 车牌号
                        map.put("vehicle_no", key);
                        // 距离查询坐标点距离（米）
                        map.put("distance", entry.getValue());
                        // 车辆经度
                        map.put("lon", gps.getLon());
                        // 车辆纬度
                        map.put("lat", gps.getLat());
                        // 速度
                        map.put("speed", gps.getSpeed());
                        /**
                         * 方位角
                         * （取值：0.0-179.0之间
                         * 0.0代表正北
                         * 每刻度为2度，顺时针）
                         */
                        map.put("azimuth", gps.getAzimuth());
                        list.add(map);
                    }
                }
            }
            result.setData(list);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            result.setMessage(e.getMessage());
            result.setCode(ResultEnum.FAIL.getCode());
            return result;
        }
    }

    /**
     * 把GPS数据存入redis
     * @Author: wzk
     * @Date: 2022-6-30 15:34
     * @Param: [geoOperations, model]
     * @return: certId
     * @throws:
     **/
    private String setGpsDataToRedis(GeoOperations geoOperations, WycGpsParamModel model){
        // 取通用查询点加当前线程地址作为查询点位的key
        String certId = JtwGPSConstant.SEARCH_CENTER_CPH + Thread.currentThread();
        Point point = new Point(model.getLon(), model.getLat());
        RedisGeoCommands.GeoLocation geoLocation = new RedisGeoCommands.GeoLocation(certId, point);
        geoOperations.add(RedisGeoUtil.GEO_KEY, geoLocation);
        redisTemplate.opsForValue().set(JtwGPSConstant.REDIS_KEY_GPS_PREFIX + certId, JSONUtil.toJsonStr(geoOperations),
                JtwGPSConstant.REDIS_KEY_GPS_EXPIR_TIME_SECONDS, TimeUnit.SECONDS);
        return certId;
    }
}
