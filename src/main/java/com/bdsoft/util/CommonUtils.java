package com.bdsoft.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.cron.CronUtil;
import cn.hutool.cron.task.Task;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.setting.Setting;
import com.bdsoft.SchedulingApplication;
import com.bdsoft.hbase.entity.GpsData;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.system.ApplicationHome;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

import static cn.hutool.core.util.NumberUtil.round;

/**
 * @version V1.0
 * @Title: 工具类
 * @Package com.bdsoft.util
 * @Description: 描述
 * @author: 徐明志
 * @date: 2022/3/10 11:14
 * @Copyright:
 */
public class CommonUtils {
    public static Setting setting;


    /* * @Title: getHbaseUuid
     * @Description: 获取GPS数据uuid
     * @param:vehicleLicense 车牌号
     * @return: java.lang.Object
     * @author: 徐明志
     * @throws
     * B0208171_1641009600000_2a4f8b84c
     */
    public static String getHbaseUuid(String vehicleLicense,String gpsTime){
        StringBuffer idstr = new StringBuffer();
        idstr.setLength(0);
//        idstr.append(FilterStrUtil.filterChinese(vehicleLicense));//过滤汉字
        idstr.append(vehicleLicense);
        idstr.append("_");
        if(StrUtil.isNotEmpty(gpsTime) && DateUtil.parse(gpsTime, "yyyy-MM-dd HH:mm:ss")!=null){
            idstr.append(DateUtil.parse(gpsTime, "yyyy-MM-dd HH:mm:ss").getTime());
        }else{
            idstr.append(DateUtil.current());
        }
        idstr.append("_");
        int c = RandomUtil.randomInt(0, 13);
        idstr.append(IdUtil.simpleUUID().substring(c,c+9));
        return idstr.toString();
    }


    /* * @Title: getCommonYml
     * @Description: hutool 传递配置文件 与key 返回配置文件中的value
     * @param: [PROPERTY_NAME, key]  udpsocket.max-data-size
     * @return: java.lang.Object
     * @author: 徐明志
     * @throws
     */
    public static String getCommonConfig(String key){
        try {
            if(setting == null){
                ApplicationHome applicationHome = new ApplicationHome(CommonUtils.class);
                String docStorePath = applicationHome.getSource().getParentFile().toString();
//                String docStorePath = "";
                System.out.println("项目路径："+docStorePath);
                String configPath =  docStorePath+"/config/config.properties";
                if(FileUtil.exist(configPath)){
                    setting = new Setting(configPath);
                    Console.log("——配置文件是外部："+configPath+"————");
                }else{
                    setting = new Setting("config/config.properties");
                    Console.log("——配置文件是内部：config/config.properties————");
                }
            }
            return setting.get(key);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* * @Title: getcronConfig
     * @Description: 获取定时任务配置文件
     * @author: 徐明志
     * @throws
     */
    public static Setting getcronConfig(){
        Setting cronSetting = null;
        try {
            ApplicationHome applicationHome = new ApplicationHome(CommonUtils.class);
            String docStorePath = applicationHome.getSource().getParentFile().toString();
            System.out.println("项目路径："+docStorePath);
            String configPath =  docStorePath+"/config/cron.setting";
            if(FileUtil.exist(configPath)){
                cronSetting = new Setting(configPath);
                Console.log("——定时任务——配置文件是外部："+configPath+"————");
            }else{
                cronSetting = new Setting("config/cron.setting");
                Console.log("——定时任务——配置文件是内部：config/cron.setting————");
            }
            return cronSetting;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    /* * @Title: parseObject
     * @Description: 对象toString 后的字符串转回对象
     * @param: [requestStr, objclass]
     * @return: com.alibaba.fastjson.JSONObject
     * @author: 徐明志
     * @throws
     */
    public static Object parseObject_TOSTRING(String requestStr, Class objclass) {
        Map map = new HashMap();
        requestStr = requestStr.trim().substring(objclass.getSimpleName().length()+1, requestStr.trim().length() - 1);
        String[] keyVals = requestStr.split(",");

        for (String keyVal : keyVals) {
            String key = keyVal.split("=")[0].trim();
            String val = keyVal.split("=")[1].trim();
            map.put(key, (val.equals("null") || val.equals("nul")) ? "" : val);
        }
        return BeanUtil.toBean(map,objclass);
    }


    /**
     * 将文件转换成byte数组
     * filePath 文件地址
     * @param
     * @return
     */
    public static byte[] File2byte(File tradeFile){
        byte[] buffer = null;
        try
        {
            FileInputStream fis = new FileInputStream(tradeFile);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] b = new byte[1024];
            int n;
            while ((n = fis.read(b)) != -1)
            {
                bos.write(b, 0, n);
            }
            fis.close();
            bos.close();
            buffer = bos.toByteArray();
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }catch (IOException e){
            e.printStackTrace();
        }
        return buffer;
    }

    /**
     * 网约车GPS数据转换
     * @param carGps 网约车GPS实体
     * @return GpsData 共享GPS实体
     */
    public static GpsData GpsDataAssignmentWYC(OnlineCarHailingGPS carGps){
        GpsData gpsData = new GpsData();
        gpsData.setUuid(carGps.getUuid());
        gpsData.setDataType("WYC");
        gpsData.setVehicleLicense(carGps.getVehicleLicense());
        gpsData.setGpsTime(carGps.getGpsTime());
        gpsData.setLongitude(carGps.getLon());
        gpsData.setLatitude(carGps.getLat());
        gpsData.setInstantaneousVelocity(carGps.getSpeed());
        gpsData.setAzimuth(carGps.getAzimuth());
        gpsData.setEnCode(carGps.getEnCode());
        gpsData.setEnCodeName(carGps.getEnCodeName());
        gpsData.setWarnStatus(carGps.getWarnStatus());
        gpsData.setAlarmStatus(carGps.getAlarmStatus());
        gpsData.setAdminCode(carGps.getAdminCode());
        gpsData.setOperateType(carGps.getOperateType());
        gpsData.setOperateTypeName(carGps.getOperateTypeName());
        gpsData.setOrderNo(carGps.getOrderNo());
        gpsData.setAltitude(carGps.getAltitude());
        gpsData.setVehStatus(carGps.getVehStatus());
        gpsData.setPositionType(carGps.getPositionType());
        gpsData.setPositionTypeName(carGps.getPositionTypeName());
        gpsData.setDriverName(carGps.getDriverName());
        gpsData.setDriverIdCode(carGps.getDriverIdCode());

        return gpsData;
    }

    /**
     * 两客一危GPS数据转换
     * @param passGps 两客一危险实体
     * @return GpsData 共享GPS实体
     */
    public static GpsData GpsDataAssignmentLKYW(PassDangCarGps passGps){
        GpsData gpsData = new GpsData();
        gpsData.setUuid(passGps.getUuid());
        gpsData.setDataType(passGps.getIndustryCategoryCode());
        gpsData.setVehicleLicense(passGps.getNumberPlates());
        gpsData.setVehicleLicenseColorCode(passGps.getNumberPlatesColorCode());
        gpsData.setVehicleLicenseColor(passGps.getNumberPlatesColor());
        gpsData.setGpsTime(passGps.getGpsTime());
        gpsData.setLongitude(passGps.getLongitude());
        gpsData.setLatitude(passGps.getLatitude());

        gpsData.setInstantaneousVelocity(passGps.getInstantaneousVelocity());
        gpsData.setSpeedometerSpeed(passGps.getSpeedometerSpeed());
        gpsData.setPositioningStatus(passGps.getPositioningStatus());
        gpsData.setIgnitionStatus(passGps.getIgnitionStatus());
        gpsData.setSpeedAlarm(passGps.getSpeedAlarm());
        gpsData.setEmergencyAlarm(passGps.getEmergencyAlarm());
        gpsData.setFatigueDrivingAlarm(passGps.getFatigueDrivingAlarm());
        gpsData.setAzimuth(passGps.getAzimuth());
        gpsData.setTotalMileage(passGps.getTotalMileage());
        return gpsData;
    }

    /**
     * 网约车驾驶员和企业信息时间转换
     * @param date
     * @return
     */
    public static Date OnlinecarHailingDate(String date){
//        Console.log("时间转换前："+date);
        //    16/6/2016 00:00:00
        if (date.equals("")) {
            return null;
        }
        String b[] = date.split("/");
        if ( b[0].length()==4){
            //16/6/2016

            if (date.split("/").length<2){
                return null;
            }
            //2016
            String c[] = b[2].split(" ");
            if (b[2].split(" ").length<1){
                return null;
            }
            if (b[2].split(" ").length<2){
                date = b[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(c[0].length()==1?"0"+c[0]:c[0]);
            }else {
                date = b[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(c[0].length()==1?"0"+c[0]:c[0])+" "+c[1];
            }
        }else {
            //16/6/2016

            if (date.split("/").length<2){
                return null;
            }
            //2016
            String c[] = b[2].split(" ");
            if (b[2].split(" ").length<1){
                return null;
            }
            if (b[2].split(" ").length<2){
                date = c[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(b[0].length()==1?"0"+b[0]:b[0]);
            }else {
                if(c[0].equals("201")){
                    c[0] = "2021";
                }else if(c[0].equals("202")){
                    c[0] = "2022";
                }else if(c[0].equals("203")){
                    c[0] = "2023";
                }else if(c[0].equals("204")){
                    c[0] = "2024";
                }else if(c[0].equals("205")){
                    c[0] = "2025";
                }
                date = c[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(b[0].length()==1?"0"+b[0]:b[0])+" "+c[1];
            }
        }
//        Console.log("时间转换后："+DateUtil.parse(date));
        return DateUtil.parse(date);
    }


    public static Date TimeDate(String date){
        //2018/9/11 18:09:49
        if (date.equals("")) {
            return null;
        }
        //2022-07-06 23:06:50.0
        String b[] = date.split("/");
        if (date.split("/").length<2){
            return null;
        }
//        18:09:49
        String c[] = b[2].split(" ");
        if (b[2].split(" ").length<1){
            return null;
        }
        date = b[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(c[0].length()==1?"0"+c[0]:c[0])+" "+c[1];
        return DateUtil.parse(date);
    }

    public static Date TimeChangeDate(String date){
        //2018-9-11 18:09:49
        if (date.equals("")) {
            return null;
        }
        //2022-07-06 23:06:50.0
        String b[] = date.split("-");
        if (date.split("-").length<2){
            return null;
        }
//        18:09:49
        String c[] = b[2].split(" ");
        if (b[2].split(" ").length<1){
            return null;
        }
        date = b[0]+"-"+((b[1]).length()==1?"0"+b[1]:b[1])+"-"+(c[0].length()==1?"0"+c[0]:c[0])+" "+c[1];
        return DateUtil.parse(date);
    }

    /**
     *  GPS类型转换 转换成
     * @param type  当前GPS类型
     * WGS-84
     * GCJ-02
     * BD-09
     * @param lon   经度
     * @param lat   维度
     * @return
     */
    public static Map<String,String> GPSformatConversion(String type, String lon, String lat){
        Map<String,String> resutlmap = new HashMap<>();
        double[] WGS_84coord = new double[2];
        double[] GCJ_02coord = new double[2];
        switch (type) {
            case "WGS-84":
                WGS_84coord = new double[]{Double.valueOf(lon),Double.valueOf(lat)};
                GCJ_02coord = CoordinateTransform.transformWGS84ToGCJ02(Double.valueOf(lon),Double.valueOf(lat));
                break;
            case "GCJ-02":
                WGS_84coord = CoordinateTransform.transformGCJ02ToWGS84(Double.valueOf(lon),Double.valueOf(lat));
                GCJ_02coord = new double[]{Double.valueOf(lon),Double.valueOf(lat)};
                break;
            case "BD-09":
                WGS_84coord = CoordinateTransform.transformBD09ToWGS84(Double.valueOf(lon),Double.valueOf(lat));
                GCJ_02coord = CoordinateTransform.transformBD09ToGCJ02(Double.valueOf(lon),Double.valueOf(lat));
                break;
        }
        resutlmap.put("WGS-84_JD", round(WGS_84coord[0],6).toString());
        resutlmap.put("WGS-84_WD",round(WGS_84coord[1],6).toString());
        resutlmap.put("GCJ-02_JD",round(GCJ_02coord[0],6).toString());
        resutlmap.put("GCJ-02_WD",round(GCJ_02coord[1],6).toString());

        return resutlmap;

    }

    /**
     * 获取当天日期
     * @Author: wzk
     * @Date: 2022-7-19 18:27
     * @return: java.lang.String
     **/
    public static String getTodayDate(){
        Calendar cal= Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String today = simpleDateFormat.format(cal.getTime());
        return today;
    }

    /**
     * 获取昨天日期
     * @Author: wzk
     * @Date: 2022-7-19 18:27
     * @return: java.lang.String
     **/
    public static String getYesterDayDate(){
        Calendar cal= Calendar.getInstance();
        cal.add(Calendar.DATE,   -1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String today = simpleDateFormat.format(cal.getTime());
        return today;
    }

    /**
     * 测试数据使用
     * @return
     */
    public static String getHbaseUuidSingle() {
        //创建时间
        long time = DateUtil.current();
        StringBuffer idstr = new StringBuffer();
        idstr.setLength(0);
        idstr.append(DateUtil.now().replaceAll("-","")
                .replaceAll(":","").replaceAll(" ",""));
        idstr.append("_");
        //随机订单号
        idstr.append(time + RandomUtil.randomLong(10000000L));
        return idstr.toString();
    }

    /**
     * 网约车订单rowkey生成
     * @param orderNo
     * @return
     */
    public static String getHbaseUuidSingle(String orderNo,String offTime) {
        //创建时间
        StringBuffer idstr = new StringBuffer();
        idstr.setLength(0);
        idstr.append(offTime.replaceAll("-","")
                .replaceAll(":","").replaceAll(" ",""));
        idstr.append("_");
        //订单号
        idstr.append(orderNo);
        return idstr.toString();
    }

    static String AccessToken = null;


}
