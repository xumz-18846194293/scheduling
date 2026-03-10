package com.bdsoft.passengerAndDangerousCarGPS.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.GpsData;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.mq.service.MessageProducer;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.passengerAndDangerousCarGPS.entity.AaaRepeatGps;
import com.bdsoft.passengerAndDangerousCarGPS.entity.ForeignCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.service.CarGPSService;
import com.bdsoft.passengerAndDangerousCarGPS.service.IAaaRepeatGpsService;
import com.bdsoft.passengerAndDangerousCarGPS.service.IForeignCarGpsService;
import com.bdsoft.system.controller.SystemController;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

import static com.bdsoft.socket.UDPProcess.udpcount;
import static com.bdsoft.util.CommonUtils.GpsDataAssignmentLKYW;
import static com.bdsoft.util.CommonUtils.GpsDataAssignmentWYC;
import static com.bdsoft.util.CommonUtils.parseObject_TOSTRING;
import static com.bdsoft.util.MyThreadUtil.MyexecutorService;

/**
 *  两客一危GPS数据 服务实现类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
@Service
public class CarGPSServiceImpl implements CarGPSService{

    @Autowired //注入日志service
    public ISysLogService iSysLogService;

    @Resource
    private HBaseService hbaseService;

    @Resource
    private MessageProducer messageProducer;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private IForeignCarGpsService iForeignCarGpsService;

    @Autowired
    private IAaaRepeatGpsService iAaaRepeatGpsService;

    @Override
    public void analysisCarGps(String datastr) {
        List<PassDangCarGps> passDangCarGpsList = new ArrayList<PassDangCarGps>();

        List<String> datalist = Arrays.asList(datastr.split("\\n"));
        for (String objdata: datalist) {
            PassDangCarGps passDangCarGps = this.setSdCdcxsjCljcxxb(objdata);
            if(passDangCarGps == null ){
                continue;
            }
            //设置gps数据主键id 为：车牌号_时间戳_随机数
            passDangCarGps.setUuid(CommonUtils.getHbaseUuid(passDangCarGps.getNumberPlates(),passDangCarGps.getGpsTime()));
            //gps数据放入Redis中为了gps定位查询 设置过期时间为1小时
            redisUtil.set(passDangCarGps.getNumberPlates(),JSONUtil.toJsonStr(passDangCarGps));
            passDangCarGpsList.add(passDangCarGps);
        }

        try {
            this.sendingMQGPS(passDangCarGpsList);
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            //保存两客一危gps数据到数据库与HBASE
            this.saveCarGPS(passDangCarGpsList);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /* * @Title: saveCarGPS
     * @Description: 保存两客一危的数据
     * @param: [sdCdcxsjCljcxxbList]
     * @return: void
     * @author: 徐明志
     * @throws
     */
    @Override
    public void saveCarGPS(List<PassDangCarGps> passDangCarGpsList) {
        try {
            PassDangCarGps removeGps = null;
            for (PassDangCarGps passDangCarGps:passDangCarGpsList) {
                Map<Object,Object> redisMap = redisUtil.hmget("Repeat_"+passDangCarGps.getNumberPlates());
                if(redisMap!=null && redisMap.get("gpsTime")!=null && redisMap.get("longitude")!=null && redisMap.get("latitude")!=null){
                    if(redisMap.get("gpsTime").equals(passDangCarGps.getGpsTime()) &&
                        redisMap.get("longitude").equals(passDangCarGps.getLongitude()) &&
                            redisMap.get("latitude").equals(passDangCarGps.getLatitude()) ){
                        AaaRepeatGps aaaRepeatGps = BeanUtil.toBean(passDangCarGps, AaaRepeatGps.class);
                        removeGps = passDangCarGps;

                        iAaaRepeatGpsService.saveOrUpdate(aaaRepeatGps);
                    }
                }
                Map<String,Object> map = new HashMap<String,Object>();
                map.put("gpsTime",passDangCarGps.getGpsTime());
                map.put("longitude",passDangCarGps.getLongitude());
                map.put("latitude",passDangCarGps.getLatitude());
                redisUtil.hmset("Repeat_"+passDangCarGps.getNumberPlates(),map,5);


                //如果是货运 并且不是京牌则保存到达梦数据库中
                if("HY".equals(passDangCarGps.getDataType())){
                    if(passDangCarGps.getNumberPlates()!=null && passDangCarGps.getNumberPlates().indexOf("京")== -1){
                        passDangCarGps.setUuid(IdUtil.simpleUUID());
                        iForeignCarGpsService.saveOrUpdate(BeanUtil.copyProperties(passDangCarGps,ForeignCarGps.class));
                    }
                }
            }
            passDangCarGpsList.remove(removeGps);
            //存入hbase
            String tableName = "passenger_dangerous_car_gps";
            hbaseService.putListData(tableName,passDangCarGpsList,"data", PassDangCarGps.class,"uuid");
            //计数数据进入HBASE
            redisUtil.setRedisCustomCount(JtwGPSConstant.REDIS_KEY_HBASE_LKYW_CAR_GPS_COUNT_PREFIX,passDangCarGpsList.size());
            for (PassDangCarGps passDangCarGps:passDangCarGpsList) {
                // 两客一危GPS数据计数统计
                if ("WX".equals(passDangCarGps.getIndustryCategoryCode())) {
                    //化学危险品GPS  redis计数
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_HBASE_WX_CAR_GPS_COUNT_PREFIX);
                } else if ("SJ".equals(passDangCarGps.getIndustryCategoryCode())) {
                    //省际GPS  redis计数
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_HBASE_SJ_CAR_GPS_COUNT_PREFIX);
                } else if ("LY".equals(passDangCarGps.getIndustryCategoryCode())) {
                    //旅游GPS  redis计数
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_HBASE_LY_CAR_GPS_COUNT_PREFIX);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /** 
     * @description: 两客一危发送mq消息
     * @param: passDangCarGpsList 
     * @return: void 
     * @author 徐明志
     * @date: 2023/9/1 9:17
     */ 
    @Override
    public void sendingMQGPS(List<PassDangCarGps> passDangCarGpsList) {
        try {
            for (PassDangCarGps passDangCarGps:passDangCarGpsList) {
                GpsData gpsData = GpsDataAssignmentLKYW(passDangCarGps);
                String gpsDataStr = JSONUtil.toJsonStr(gpsData);
                if(StrUtil.isNotEmpty(gpsDataStr)){
                    messageProducer.sendQueue(gpsDataStr);
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_QW);

                    messageProducer.sendTopic(gpsDataStr);
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_PUBLIC);

                    messageProducer.sendGPSIllegalPassengerTransportationQueue(gpsDataStr);
                    redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_MQ_COUNT_SJKYWF);

                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /* * @Title: setSdCdcxsjCljcxxb
     * @Description: 两客一危 PassDangCarGps 实体类赋值
     * @param: [objdata]
     * @return: com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps
     * @author: 徐明志
     * @throws
     */
    @Override
    public PassDangCarGps setSdCdcxsjCljcxxb(String objdata) {
        if(objdata == null){
            return null;
        }
        List<String> propertieList = Arrays.asList(objdata.split(","));
        PassDangCarGps passDangCarGps = new PassDangCarGps();
        passDangCarGps.setUuid(IdUtil.simpleUUID());
        for (int i = 0; i < propertieList.size(); i++) {
            String value = propertieList.get(i).trim();
            switch(i){
                case 0 ://数据类型
                    passDangCarGps.setDataType(value);
                    break;
                case 1 ://车牌号
                    passDangCarGps.setNumberPlates(value);
                    break;
                case 2 ://车牌颜色
                    passDangCarGps.setNumberPlatesColorCode(value);
                    if("1".equals(value)){
                        passDangCarGps.setNumberPlatesColor("蓝色");
                    }else if("2".equals(value)){
                        passDangCarGps.setNumberPlatesColor("黄色");
                    }else if("3".equals(value)){
                        passDangCarGps.setNumberPlatesColor("黑色");
                    }else if("4".equals(value)){
                        passDangCarGps.setNumberPlatesColor("白色");
                    }else if("9".equals(value)){
                        passDangCarGps.setNumberPlatesColor("其他");
                    }
                    break;
                case 3 ://行业类别
                    passDangCarGps.setIndustryCategoryCode(value);
                    if("LY".equals(value)){
                        passDangCarGps.setIndustryCategory("旅游");
                    }else if("SJ".equals(value)){
                        passDangCarGps.setIndustryCategory("省际");
                    }else if("WX".equals(value)){
                        passDangCarGps.setIndustryCategory("危险品运输");
                    }
                    break;
                case 4 ://GPS时间
                    passDangCarGps.setGpsTime(value);
                    break;
                case 5 ://经度
                    passDangCarGps.setLongitude(value);
                    break;
                case 6 ://纬度
                    passDangCarGps.setLatitude(value);
                    break;
                case 7 ://瞬时速度
                    passDangCarGps.setInstantaneousVelocity(value);
                    break;
                case 8 ://计速器速度
                    passDangCarGps.setSpeedometerSpeed(value);
                    break;
                case 9 ://定位状态
                    passDangCarGps.setPositioningStatus(value);
                    break;
                case 10 ://点火状态
                    passDangCarGps.setIgnitionStatus(value);
                    break;
                case 11 ://超速报警
                    passDangCarGps.setSpeedAlarm(value);
                    break;
                case 12 ://紧急报警
                    passDangCarGps.setEmergencyAlarm(value);
                    break;
                case 13 ://疲劳驾驶报警
                    passDangCarGps.setFatigueDrivingAlarm(value);
                    break;
                case 14 ://方位角
                    passDangCarGps.setAzimuth(value);
                    break;
                case 15 ://总里程
                    passDangCarGps.setTotalMileage(value);
                    break;
            }
        }
        return passDangCarGps;
    }
}
