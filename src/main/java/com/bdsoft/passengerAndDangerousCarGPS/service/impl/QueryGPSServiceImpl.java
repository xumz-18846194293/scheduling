package com.bdsoft.passengerAndDangerousCarGPS.service.impl;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.util.mapUtil;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.service.IForeignCarGpsService;
import com.bdsoft.passengerAndDangerousCarGPS.service.QueryGPSService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.*;
import org.apache.hadoop.hbase.client.Scan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.bdsoft.hbase.constant.DataTypeConstant.ONLINE_CAR_HAILING_GPS;
import static com.bdsoft.hbase.constant.DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS;

/**
 * @author bdsoft
 * @version 1.0
 * @description: TODO
 * @date 2023/9/4 16:37
 */
@Service
public class QueryGPSServiceImpl implements QueryGPSService {

    /**
     * 注入系统配置service
     */
    @Autowired
    ISysConfigService iSysConfigService;

    /*
     * 外埠进京车辆GPS服务类
     */
    @Autowired
    private IForeignCarGpsService iForeignCarGpsService;

    @Resource
    RedisUtil redisUtil;

    @Resource
    private HBaseService hbaseService;

    @Value("${gpsReceive.ipport}")
    private String ipport;

    @Value("${gpsReceive.gpsUrl}")
    private String gpsUrl;

    @Value("${gpsReceive.wycOrderUrl}")
    private String wycOrderUrl;

    /**
     * @description: 轨迹查询
     * @author 徐明志
     * @date 2023/9/4 16:43
     * @version 1.0
     */
    @Override
    public ResultData queryTrack(TrackVo trackVo) throws Exception {
        //返回实体类
        ResultData resultData = new ResultData();
        /*if (StrUtil.isEmpty(trackVo.getStartDate()) || StrUtil.isEmpty(trackVo.getEndDate())) {
            resultData.setCode(500);
            resultData.setMessage("开始或结束时间不可为空");
            return resultData;
        }*/
        Track track = new Track();//轨迹返回
        List<Map<String, String>> jwdList = new ArrayList<>();//经纬度集合
        long starTimelong = DateUtil.parse(trackVo.getStartDate()).getTime();//开始时间
        long endTImelong = DateUtil.parse(trackVo.getEndDate()).getTime();//结束时间
        String industryType = trackVo.getIndustryType();//车辆类型
        String vehicleLicense = "";//车牌号
        String cph = trackVo.getVehicleLicense();//车牌号
        //过滤中文
        Date date = DateUtil.parse(trackVo.getStartDate());
        if (trackVo.getType().equals("track")) {
            if (date.after(DateUtil.parse("2022-12-14"))) {
                vehicleLicense = trackVo.getVehicleLicense();
            } else {
                vehicleLicense = FilterStrUtil.filterChinese(trackVo.getVehicleLicense());
            }
        } else {
            vehicleLicense = trackVo.getVehicleLicense();
        }

        //判断行业类型 添加 表名和 车牌字段
        if ("xyc".equals(industryType)) {
            //调用巡游车查询
            jwdList = getXYCGJ(trackVo);
            track.setCoordList(jwdList);
            resultData.setData(track);
            resultData.setMessage("查询成功");
            resultData.setCode(200);
            return resultData;
        } else if ("wbjjkc".equals(industryType) || "wbjjhc".equals(industryType)) {
            trackVo.setVehicleLicense(cph);
            //调用巡游车查询
            track = iForeignCarGpsService.getIForeignCarTrackGPS(trackVo);
            resultData.setData(track);
            resultData.setMessage("查询成功");
            resultData.setCode(200);
            return resultData;
        }
        long halfanhour = 30*60*1000;
//        if(endTImelong - starTimelong > halfanhour){
//
//            for (long i = starTimelong; i <= endTImelong; i+=halfanhour) {
//                long endtime = 0L;
//                if(i == starTimelong) {
//                    Console.log("gps查询时间大于半小时GPS分隔查询--开始");
//                }
//                if((starTimelong+halfanhour)<endTImelong){
//                    endtime = starTimelong+halfanhour;
//                }else{
//                    endtime = endTImelong;
//                }
//                List<Map<String, String>> jwdRelustList = queryGPSTrajectory(vehicleLicense,industryType,starTimelong,endtime);
//                if(jwdRelustList!=null && jwdRelustList.size()>0){
//                    jwdList.addAll(jwdRelustList);
//                }
//                starTimelong = starTimelong+halfanhour;
//            }
//            Console.log("gps查询时间大于半小时GPS分隔查询--结束");
//        }else{
//            Console.log("gps查询时间小于半小时GPS查询开始");
//            jwdList = queryGPSTrajectory(vehicleLicense,industryType,starTimelong,endTImelong);
//        }
        jwdList = queryGPSTrajectoryFromMinio(trackVo);

        if(jwdList == null || jwdList.size()==0){
            resultData.setMessage("无数据");
            resultData.setCode(200);
            return resultData;
        }

        //数据过滤
        Iterator<Map<String, String>> iter = jwdList.iterator();
        String gpstime = "";
        String jd = "";
        String wd = "";
        while (iter.hasNext()) {
            Map<String, String> item = iter.next();
            if (item!=null && StrUtil.isNotEmpty(gpstime) && StrUtil.isNotEmpty(jd) && StrUtil.isNotEmpty(wd) &&
                    item.get("SJ").equals(gpstime) && item.get("WGS-84_JD").equals(jd) && item.get("WGS-84_WD").equals(wd)) {
                iter.remove();
            }
            gpstime = item.get("SJ");
            jd = item.get("WGS-84_JD");
            wd = item.get("WGS-84_WD");
        }
//        Console.log("gps查询结束未过滤重复数据jwdList.size=="+jwdList.size()+
//                "jwdList == "+ JSONUtil.toJsonStr(jwdList));


        track.setCph(trackVo.getVehicleLicense());
        track.setCoordList(jwdList);
        //轨迹查询返回
        resultData.setData(track);
        resultData.setMessage("查询成功");
        resultData.setCode(200);
        return resultData;
    }

    private List<Map<String, String>> queryGPSTrajectoryFromMinio(TrackVo trackVo) {
        List<Map<String, String>> jwdList = new ArrayList<>();//经纬度集合
        // 使用HttpClient调用GpsRevice的Minio数据查询接口

        JSONObject json = JSONUtil.parseObj(trackVo, false);
        String resultjson = HttpRequest.post(ipport+gpsUrl).form(json).timeout(6000000).execute().body();
        System.out.println("查询成功查询的类型为="+trackVo.getIndustryType());
        if(StrUtil.isBlank(resultjson)){
            return null;
        }
        JSONObject resultObj = JSONUtil.parseObj(resultjson);
        if(String.valueOf(resultObj.get("code")).equals("500")){
            return null;
        }
        JSONArray jsonArray = JSONUtil.parseArray(resultObj.get("data"));
        jwdList = jsonArray.toList(Map.class).stream().map(map -> {
            Map<String, String> jwdmap = new HashMap<>();
            for(Object key : map.keySet()) {
                jwdmap.put(key.toString(), map.get(key).toString());
            }
            return jwdmap;
        }).collect(Collectors.toList());
        return jwdList;
    }

    private List<Map<String, String>> transferGpsData(List<Map<String, String>> gpsData, String industryType) {
        List<Map<String, String>> jwdList = new ArrayList<>();//经纬度集合
        for(Map<String, String> datamap : gpsData) {
            //定位经纬度 装载
            Map<String, String> jwdmap = new HashMap<>();
            if ("wyc".equals(industryType)) {
                String type = "";
                if (datamap.get("enCode").equals("1")) {
                    type = "GCJ-02";
                } else if (datamap.get("enCode").equals("2")) {
                    type = "WGS-84";
                } else if (datamap.get("enCode").equals("3")) {
                    type = "BD-09";
                }
                jwdmap = CommonUtils.GPSformatConversion(type, datamap.get("lon"), datamap.get("lat"));

                //车牌号
                jwdmap.put("CPH", datamap.get("vehicleLicense"));
            } else {
                jwdmap = CommonUtils.GPSformatConversion("WGS-84", datamap.get("longitude"), datamap.get("latitude"));
                //车牌号
                jwdmap.put("CPH", datamap.get("numberPlates"));
            }
            //方位
            jwdmap.put("FX", positionSwitchUtils.positionSwitch(industryType, datamap.get("azimuth")));
            //GPS 时间
            jwdmap.put("SJ", datamap.get("gpsTime"));
            //速度
            jwdmap.put("SD", "wyc".equals(industryType) ? datamap.get("speed") : datamap.get("instantaneousVelocity"));
            jwdList.add(jwdmap);
            Collections.sort(jwdList, new Comparator<Map>() {
                @Override
                public int compare(Map o1, Map o2) {
                    return (o1.get("SJ").toString().compareTo(o2.get("SJ").toString()));
                }
            });
        }
        return jwdList;
    }

    @Override
    public List<Map<String, String>> queryGPSTrajectory(String vehicleLicense,String industryType,long starTimelong,long endTImelong) throws Exception {
        List<Map<String, String>> jwdList = new ArrayList<>();//经纬度集合
        String tableName = "";
        if ("wyc".equals(industryType)) {
            tableName = ONLINE_CAR_HAILING_GPS;
        }else{
            tableName = PASSENGER_DANGEROUS_CAR_GPS;
        }

        //创建HBASE查询器
        Scan scan = new Scan();
        String starRowKey = vehicleLicense + "_" + starTimelong;
        String endRowKey = vehicleLicense + "_" + endTImelong;
        scan.setStartRow(starRowKey.getBytes());//开始的key
        scan.setStopRow(endRowKey.getBytes());//结束的key
        //查询HBASE
        Map<String, Map<String, String>> resultScannerBig = hbaseService.queryData(tableName, scan);
        Console.log("轨迹查询——车牌号:" + vehicleLicense + "  starRowKey:" + starRowKey + " endRowKey:" + endRowKey + "  结果集:" + JSONUtil.toJsonStr(resultScannerBig));
        //处理同一时间重复数据
        Map<String, Map<String, String>> resultScanner = new HashMap<>();
        for (String key : resultScannerBig.keySet()) {
            Map<String, String> dataResult = resultScannerBig.get(key);
            if (StrUtil.isEmpty(dataResult.get("gpsTime"))) {
                continue;
            }
            resultScanner.put(dataResult.get("gpsTime"), dataResult);
        }
//        Console.log("轨迹查询——resultScanner="+resultScanner.size());
        if (resultScanner == null || resultScanner.size() == 0) {
            return null;
        }
        Map<String, String> datamap = null;
        for (String key : resultScanner.keySet()) {
            datamap = resultScanner.get(key);
            //HBASE查询数据结果
            //定位经纬度 装载
            Map<String, String> jwdmap = new HashMap<>();
            if ("wyc".equals(industryType)) {
                String type = "";
                if (datamap.get("enCode").equals("1")) {
                    type = "GCJ-02";
                } else if (datamap.get("enCode").equals("2")) {
                    type = "WGS-84";
                } else if (datamap.get("enCode").equals("3")) {
                    type = "BD-09";
                }
                //判断坐标是否在中国境内
                /*if(!isChina(industryType,type,datamap)){
                    continue;
                }*/

                jwdmap = CommonUtils.GPSformatConversion(type, datamap.get("lon"), datamap.get("lat"));
            } else {
                jwdmap = CommonUtils.GPSformatConversion("WGS-84", datamap.get("longitude"), datamap.get("latitude"));
                //判断坐标是否在中国境内
                  /*if(!isChina(industryType,type,datamap)){
                    continue;
                }*/
            }
            //方位
            jwdmap.put("FX", positionSwitchUtils.positionSwitch(industryType, datamap.get("azimuth")));
            //车牌号
            jwdmap.put("CPH", vehicleLicense);
            //GPS 时间
            jwdmap.put("SJ", datamap.get("gpsTime"));
            //速度
            jwdmap.put("SD", "wyc".equals(industryType) ? datamap.get("speed") : datamap.get("instantaneousVelocity"));
            jwdList.add(jwdmap);
//            Console.log("轨迹查询——jwdList="+jwdList.size());
            Collections.sort(jwdList, new Comparator<Map>() {
                @Override
                public int compare(Map o1, Map o2) {
                    return (o1.get("SJ").toString().compareTo(o2.get("SJ").toString()));
                }
            });
        }
        Console.log("轨迹查询——jwdList返回经纬度集合"+ JSONUtil.toJsonStr(jwdList));
        return jwdList;
    }

    /**
     * @description: 定位查询
     * @author 徐明志
     * @date 2023/9/4 16:43
     * @version 1.0
     */
    @Override
    public ResultData queryCoord(TrackVo trackVo) throws Exception {
        ResultData resultData = new ResultData();//返回实体类
        Coord coord = new Coord();//定位返回
        String industryType = trackVo.getIndustryType();//车辆类型
        String cph = trackVo.getVehicleLicense();
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合
        String gpsJson = String.valueOf(redisUtil.get(cph));
        if (StrUtil.isBlankIfStr(gpsJson)) {
            resultData.setMessage("无数据");
            resultData.setCode(200);
            return resultData;
        }
        if ("wyc".equals(industryType)) {
            OnlineCarHailingGPS onlineCarHailingGPS = JSONUtil.toBean(gpsJson, OnlineCarHailingGPS.class);
            if (onlineCarHailingGPS != null) {
                coord.setCph(cph);//车牌号
                coord.setZt(onlineCarHailingGPS.getVehStatus());//状态
                coord.setCs(onlineCarHailingGPS.getSpeed());//车速
                coord.setFw(onlineCarHailingGPS.getAzimuth());
                coord.setZhhcsj(onlineCarHailingGPS.getGpsTime());
                //定位经纬度 装载
                Map<String, String> jwdmap = new HashMap<>();
                jwdmap.put("Lon", onlineCarHailingGPS.getLon());
                jwdmap.put("Lat", onlineCarHailingGPS.getLat());
                jwdmap.put("gpsTime", onlineCarHailingGPS.getGpsTime());
                jwdList.add(jwdmap);
            }
            coord.setCoordList(jwdList);
        } if("xyc".equals(industryType)){
            jwdList = getXYCDW(trackVo);
            coord.setCoordList(jwdList);
            resultData.setData(coord);
            resultData.setMessage("查询成功");
            return resultData;
        }if("wbjjkc".equals(industryType)||"wbjjhc".equals(industryType)){
            coord = iForeignCarGpsService.getIForeignCarCoordGPS(trackVo);
            resultData.setData(coord);
            resultData.setMessage("查询成功");
        }else {
            PassDangCarGps passDangCarGps = JSONUtil.toBean(gpsJson, PassDangCarGps.class);
            if (passDangCarGps != null) {
                coord.setCph(cph);//车牌号
                coord.setZt("");//状态
                coord.setCs(passDangCarGps.getInstantaneousVelocity());//车速
                coord.setFw(passDangCarGps.getAzimuth());
                coord.setZhhcsj(passDangCarGps.getGpsTime());
                //定位经纬度 装载
                Map<String, String> jwdmap = new HashMap<>();
                jwdmap.put("Lon", passDangCarGps.getLongitude());
                jwdmap.put("Lat", passDangCarGps.getLatitude());
                jwdmap.put("gpsTime", passDangCarGps.getGpsTime());
                jwdList.add(jwdmap);
            }
            coord.setCoordList(jwdList);
        }
        resultData.setData(coord);
        resultData.setMessage("查询成功");
        resultData.setCode(200);
        return resultData;
    }

     /**
      * @description: 查询巡游车轨迹方法
      * @author 徐明志
      * @date 2023/9/4 16:50
      * @version 1.0
      */
    public List<Map<String,String>> getXYCGJ(TrackVo trackVo) throws Exception{
        SysLog log = new SysLog();
        log.setType("外部接入数据程序监测内容");
        log.setParams("TrackVo"+"(描述:行业轨迹信息 轨迹查询 查询条件)");
        log.setInterfaceName("获取巡游车轨迹");
        log.setInterfaceNameUrl("/querGps/getXYCGJ");
        log.setStartTime(new Date());
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合
        String jsonStr = "";//接口返回参数
        String getXYCGJ_URL = iSysConfigService.getValueforName("getXYCGJ_URL");
        //可以单独传入http参数，这样参数会自动做URL编码，拼接在URL中
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("cph", FilterStrUtil.filterChinese(trackVo.getVehicleLicense()));

        //格式化开始时间
        Date startdate = DateUtil.parse(trackVo.getStartDate(), "yyyy-MM-dd HH:mm");
        String startdateformat = DateUtil.format(startdate, "yyyyMMddHHmm");
        paramMap.put("start", startdateformat);
        //格式化结束时间
        Date enddate = DateUtil.parse(trackVo.getEndDate(), "yyyy-MM-dd HH:mm");
        String enddateformat = DateUtil.format(enddate, "yyyyMMddHHmm");
        paramMap.put("end", enddateformat);
        Console.log("巡游车轨迹查询参数==== " +paramMap.toString());
        //发起请求
        jsonStr = HttpUtil.get(getXYCGJ_URL,paramMap);
//        jsonStr = "[{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807565\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808619\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210007\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566518\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572312\",\"LAT84\":\"39.807567\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808621\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210016\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210026\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210037\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566518\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572312\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210047\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.56652\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572314\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210057\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"}][{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807565\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808619\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210007\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566518\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572312\",\"LAT84\":\"39.807567\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808621\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210016\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210026\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566517\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572311\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210037\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.566518\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572312\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210047\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"},{\"LON84\":\"116.56652\",\"AZIMUTHS\":\"72\",\"LON02\":\"116.572314\",\"LAT84\":\"39.807568\",\"VEHICLE_TYPE\":\"N\",\"LAT02\":\"39.808622\",\"SPEED\":\"0\",\"GPS_TIME\":\"20220527210057\",\"VEHICLE_STATUS\":\"0\",\"PLATE_NUMBER\":\"BW3688\"}]";
        Console.log("对外查询轨迹返回 JSON长度 ==  "+jsonStr.length());
        if(StrUtil.isEmpty(jsonStr)  || jsonStr.length() == 4){
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            log.setContent("对外查询轨迹返回 JSON长度为零");
            return jwdList;
        }
        //解析字符串
        JSONArray array = JSONUtil.parseArray(jsonStr);
        List<Dict> list = JSONUtil.toList(array, Dict.class);
        for (Dict dict : list) {
            Map<String, String> jwdmap = new HashMap<>();
            //WGS-84_JD 经度
            jwdmap.put("WGS-84_JD",dict.getStr("LON84"));
            //WGS-84_JD 纬度
            jwdmap.put("WGS-84_WD",dict.getStr("LAT84"));

            //判断坐标是否在中国境内
//            if(StrUtil.isNotEmpty(dict.getStr("LON84")) && StrUtil.isNotEmpty(dict.getStr("LAT84")) &&
//                    !mapUtil.isInChina("WGS-84",Double.valueOf(dict.getStr("LON84")),Double.valueOf(dict.getStr("LAT84")))){
//                continue;
//            }
            //GCJ-02_JD 经度
            jwdmap.put("GCJ-02_JD",dict.getStr("LON02"));
            //GCJ-02_JD 纬度
            jwdmap.put("GCJ-02_WD",dict.getStr("LAT02"));
            //车牌号
            jwdmap.put("CPH",dict.getStr("PLATE_NUMBER"));
            //时间
            jwdmap.put("SJ",dict.getStr("GPS_TIME"));
            //方向
            jwdmap.put("FX", positionSwitchUtils.positionSwitch(trackVo.getIndustryType(),dict.getStr("AZIMUTHS")));
            //速度
            jwdmap.put("SD",dict.getStr("SPEED"));
            if(dict.getStr("GPS_TIME")!=null){
                Date date = DateUtil.parse(dict.getStr("GPS_TIME"), "yyyyMMddHHmmss");
                String gpsTime = DateUtil.format(date, "yyyy-MM-dd HH:mm:ss");
                jwdmap.put("gpsTime",gpsTime);
            }else{
                jwdmap.put("gpsTime",DateUtil.now());
            }
            jwdList.add(jwdmap);
        }
        log.setCreateTime(new Date());
        log.setEndTime(new Date());
        log.setCode(ResultEnum.SUCCESS.getCode());
        log.setDataCount(jwdList.size());
        log.setContent("巡游车轨迹查询成功");
        return jwdList;
    }

    /**
     * 查询巡游车定位方法
     * @return
     */
    public  List<Map<String,String>> getXYCDW(TrackVo trackVo) throws Exception{
        String now = DateUtil.now();
        Console.log(now);
        long timeMillis = System.currentTimeMillis();
        //当前时间
        Date date = DateUtil.date(timeMillis - 10000);
        String gpsTime = DateUtil.format(date, "yyyy-MM-dd HH:mm:ss");
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合
        String jsonStr = "";
        BigDecimal Lon = null;
        BigDecimal Lat = null;;
        HashMap<String, Object> paramMap = new HashMap<>();
        if (!StrUtil.isBlankIfStr(trackVo.getVehicleLicense())){
            if (trackVo.getVehicleLicense().substring(0, 1).equals("京")){
                trackVo.setVehicleLicense(trackVo.getVehicleLicense().substring(1, trackVo.getVehicleLicense().length()));
            }
        }
        paramMap.put("plateNumber", trackVo.getVehicleLicense());
        paramMap.put("second", "20");
        if (trackVo.getIndustryType().equals("xyc")){
            paramMap.put("vehicleType","XY");
        }else if (trackVo.getIndustryType().equals("hyc")){
            paramMap.put("vehicleType","HY");
        }

        String getXYCDW_URL = iSysConfigService.getValueforName("getXYCDW_URL");
        jsonStr = HttpUtil.get(getXYCDW_URL,paramMap);
//        jsonStr = "{\"geometry\":{\"type\":\"Point\",\"coordinates\":[116.013572585366,39.8193747317073]},\"type\":\"Feature\",\"properties\":{\"plate_number\":\"京BD14535\",\"mag\":\"CZ\",\"angle\":0.0}}";
//       jsonStr="{\"geometry\":{\"coordinates\":[116.30336,39.76307],\"type\":\"Point\"},\"type\":\"Feature\",\"properties\":{\"mag\":\"CZ\",\"companycode\":\"\",\"angle\":45.0,\"plate_number\":\"京BD12781\",\"gpstime\":\"20240115142455\"}}\n";
        Console.log("查询定位返回 JSON长度 ==  "+jsonStr.length());
        Console.log(jsonStr);
        if(StrUtil.isEmpty(jsonStr) || jsonStr.length() == 4){
            return jwdList;
        }
        JSONObject jsonObject = JSONUtil.parseObj(jsonStr);
        JSONObject geometryobj = jsonObject.getJSONObject("geometry");
        JSONArray dwArray = geometryobj.getJSONArray("coordinates");
        Map<String, String> jwdmap = new HashMap<>();
        jwdmap.put("gpsTime",gpsTime);
        for (int i = 0; i < dwArray.size(); i++) {
            if(i==0){
                jwdmap.put("Lon",String.valueOf(dwArray.get(i)));
            }else if(i==1){
                jwdmap.put("Lat",String.valueOf(dwArray.get(i)));
            }
        }
        jwdList.add(jwdmap);
        return jwdList;
    }

    public boolean isChina(String industryType,String type,Map<String, String> datamap){
        boolean result;
        if ("wyc".equals(industryType)) {
            if (StrUtil.isNotEmpty(datamap.get("lon")) && StrUtil.isNotEmpty(datamap.get("lat")) &&
                    !mapUtil.isInChina(type, Double.valueOf(datamap.get("lon")), Double.valueOf(datamap.get("lat")))) {
                result = false;
            }
        } else if("".equals(industryType)){
            if (StrUtil.isNotEmpty(datamap.get("lon")) && StrUtil.isNotEmpty(datamap.get("lat")) &&
                    !mapUtil.isInChina("GCJ-02", Double.valueOf(datamap.get("lon")), Double.valueOf(datamap.get("lat")))) {
                result = false;
            }

        }
        return true;
    }
}
