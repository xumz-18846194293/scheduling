package com.bdsoft.hbase.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.SysCount;
import com.bdsoft.hbase.enums.ReturnDataError;
import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.service.ISysCountService;
import com.bdsoft.hbase.util.mapUtil;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.service.IForeignCarGpsService;
import com.bdsoft.passengerAndDangerousCarGPS.service.QueryGPSService;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.util.*;
import org.apache.hadoop.hbase.CompareOperator;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.filter.*;
import org.apache.hadoop.hbase.util.Bytes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import static com.bdsoft.hbase.constant.DataTypeConstant.ONLINE_CAR_HAILING_GPS;
import static com.bdsoft.hbase.constant.DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS;

/**
 * 查询轨迹与定位方法
 */
@RestController
@RequestMapping("/querGps")
public class QueryGPSController {

    @Resource
    private HBaseService hbaseService;

    /**
     * 注入系统配置service
     */
    @Autowired
    ISysConfigService iSysConfigService;

    @Autowired
    RedisUtil redisUtil;

    /**
     * 外埠进京车辆GPS服务类
     */
    @Autowired
    private IForeignCarGpsService iForeignCarGpsService;

    @Value("${gpsReceive.ipport}")
    private String ipport;

    @Value("${gpsReceive.wycOrderUrl}")
    private String wycOrderUrl;

    /**
     * HBase入库计数统计服务类
     */
    @Autowired
    private ISysCountService sysCountService;

    @Autowired      //手动配置了RedisConfig之后，在spring上下文就存在了RedisTemplate<String,Object>类型的Bean
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private QueryGPSService queryGPSService;

    /**
     * 对内查询轨迹与定位方法
     * @return
     */
    @RequestMapping("/getTrackLocation")
    public ResultData getTrackLocation(TrackVo trackVo) {
        //返回实体类
        ResultData resultData = new ResultData();
        System.out.println("Gps查询TrackVo = "+ JSONUtil.parse(trackVo).toString());
        try {
            Console.log("Gps查询TrackVo = "+ JSONUtil.parse(trackVo).toString());
            if(trackVo == null || StrUtil.isEmpty(trackVo.getType()) || StrUtil.isEmpty(trackVo.getIndustryType())
                    || StrUtil.isEmpty(trackVo.getVehicleLicense())){
                resultData.setCode(500);
                resultData.setMessage("参数有误");
                return resultData;
            }
            if ("track".equals(trackVo.getType())) {
                resultData = queryGPSService.queryTrack(trackVo);
            } else if ("coord".equals(trackVo.getType())) {
                resultData = queryGPSService.queryCoord(trackVo);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultData.setCode(500);
            resultData.setMessage("系统内部异常");
        }
        return resultData;
    }
    /**
     * 对内查询轨迹与定位方法
     * @return
     */
    @RequestMapping("/getTrackLocationtwo")
    public ResultData getTrackLocationtwo(TrackVo trackVo){
        //返回实体类
        ResultData resultData = new ResultData();

        String tableName = "";//表名
        String field = "";//字段名
        String industryType = trackVo.getIndustryType();//车辆类型
        String cph = trackVo.getVehicleLicense();
        Track track = new Track();//轨迹返回
        Coord coord = new Coord();//定位返回
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合
        long starTimelong = 0L;//轨迹开始时间
        long endTImelong = 0L;//轨迹结束时间
        try {
            //判断必传字段
            if(trackVo == null || StrUtil.isEmpty(trackVo.getType()) || StrUtil.isEmpty(trackVo.getIndustryType()) || StrUtil.isEmpty(trackVo.getVehicleLicense())){
                resultData.setCode(500);
                resultData.setMessage("参数有误");
                return resultData;
            }
            if("track".equals(trackVo.getType())){
                if(StrUtil.isEmpty(trackVo.getStartDate()) || StrUtil.isEmpty(trackVo.getEndDate())){
                    resultData.setCode(500);
                    resultData.setMessage("开始或结束时间不可为空");
                    return resultData;
                }
                if(endTImelong - starTimelong > (60*60*1000)){
                    resultData.setCode(500);
                    resultData.setMessage("时间区间不可大于一小时");
                    return resultData;
                }

                starTimelong =  DateUtil.parse(trackVo.getStartDate()).getTime();//开始时间
                endTImelong = DateUtil.parse(trackVo.getEndDate()).getTime();//结束时间

            }
            String vehicleLicense = "";
            //过滤中文
            Date date = DateUtil.parse(trackVo.getStartDate());
            if (trackVo.getType().equals("track")){
                if(date.after(DateUtil.parse("2022-12-14"))){
                    vehicleLicense = trackVo.getVehicleLicense();
                }else{
                    vehicleLicense = FilterStrUtil.filterChinese(trackVo.getVehicleLicense());
                }
            }else {
                vehicleLicense = trackVo.getVehicleLicense();
            }

//            String vehicleLicense = FilterStrUtil.filterChinese(trackVo.getVehicleLicense());
//            String vehicleLicense = trackVo.getVehicleLicense();
            trackVo.setVehicleLicense(vehicleLicense);

            //判断行业类型 添加 表名和 车牌字段
            if("hwc".equals(industryType) || "lyc".equals(industryType) || "sjkyc".equals(industryType)){
                tableName = PASSENGER_DANGEROUS_CAR_GPS;
            }else if("wyc".equals(industryType)){
                tableName = ONLINE_CAR_HAILING_GPS;
            }else if("xyc".equals(industryType) || "hyc".equals(industryType)){
                if("track".equals(trackVo.getType())){
                    //调用巡游车查询
                    jwdList = getXYCGJ(trackVo);
                    track.setCoordList(jwdList);
                    resultData.setData(track);
                    resultData.setMessage("查询成功");
                }else if("coord".equals(trackVo.getType())){
                    jwdList = getXYCDW(trackVo);
                    coord.setCoordList(jwdList);
                    resultData.setData(coord);
                    resultData.setMessage("查询成功");
                }
                resultData.setCode(200);
                return resultData;
            }else if("wbjjkc".equals(industryType)||"wbjjhc".equals(industryType)){
                trackVo.setVehicleLicense(cph);
                if("track".equals(trackVo.getType())){
                    //调用巡游车查询
                    track = iForeignCarGpsService.getIForeignCarTrackGPS(trackVo);
                    resultData.setData(track);
                    resultData.setMessage("查询成功");
                }else if("coord".equals(trackVo.getType())){
                    coord = iForeignCarGpsService.getIForeignCarCoordGPS(trackVo);
                    resultData.setData(coord);
                    resultData.setMessage("查询成功");
                }
                resultData.setCode(200);
                return resultData;
            }
            //如果是定位查询Redis
            if("coord".equals(trackVo.getType())){
                System.out.println("车牌号==============="+cph);
                String gpsJson =  String.valueOf(redisUtil.get(cph));
                if(StrUtil.isBlankIfStr(gpsJson)){
                    resultData.setMessage("无数据");
                    resultData.setCode(200);
                    return resultData;
                }
                if("wyc".equals(industryType)){
                    OnlineCarHailingGPS onlineCarHailingGPS = JSONUtil.toBean(gpsJson,OnlineCarHailingGPS.class);
                    if(onlineCarHailingGPS!=null){
                        coord.setCph(cph);//车牌号
                        coord.setZt(onlineCarHailingGPS.getVehStatus());//状态
                        coord.setCs(onlineCarHailingGPS.getSpeed());//车速
                        coord.setFw(onlineCarHailingGPS.getAzimuth());
                        coord.setZhhcsj( onlineCarHailingGPS.getGpsTime());
                        //定位经纬度 装载
                        Map<String, String> jwdmap = new HashMap<>();
                        jwdmap.put("Lon",onlineCarHailingGPS.getLon());
                        jwdmap.put("Lat",onlineCarHailingGPS.getLat());
                        jwdmap.put("gpsTime",onlineCarHailingGPS.getGpsTime());
                        jwdList.add(jwdmap);
                    }
                    coord.setCoordList(jwdList);
                }else{
                    PassDangCarGps passDangCarGps = JSONUtil.toBean(gpsJson,PassDangCarGps.class);
                    if(passDangCarGps!=null){
                        coord.setCph(cph);//车牌号
                        coord.setZt("");//状态
                        coord.setCs(passDangCarGps.getInstantaneousVelocity());//车速
                        coord.setFw(passDangCarGps.getAzimuth());
                        coord.setZhhcsj( passDangCarGps.getGpsTime());
                        //定位经纬度 装载
                        Map<String, String> jwdmap = new HashMap<>();
                        jwdmap.put("Lon",passDangCarGps.getLongitude());
                        jwdmap.put("Lat",passDangCarGps.getLatitude());
                        jwdmap.put("gpsTime",passDangCarGps.getGpsTime());
                        jwdList.add(jwdmap);
                    }
                    coord.setCoordList(jwdList);
                }
                resultData.setData(coord);
                resultData.setMessage("查询成功");
                resultData.setCode(200);
                return resultData;
            }else{
                //如果是轨迹 则添加时间区间条件
                if("track".equals(trackVo.getType())){
                    //创建HBASE查询器
                    Scan scan = new Scan();
                    String starRowKey = trackVo.getVehicleLicense()+"_"+ starTimelong;
                    String endRowKey = trackVo.getVehicleLicense()+"_"+endTImelong;

                    scan.setStartRow(starRowKey.getBytes());//开始的key
                    scan.setStopRow(endRowKey.getBytes());//结束的key
                    //查询HBASE
                    Map<String, Map<String, String>> resultScannerBig = hbaseService.queryData(tableName,  scan);
                    Console.log("轨迹查询——车牌号:"+trackVo.getVehicleLicense()+"  starRowKey:"+starRowKey+" endRowKey:"+endRowKey+"  结果集长度"+resultScannerBig.size());
                    //处理同一时间重复数据
                    Map<String, Map<String, String>> resultScanner = new HashMap<>();
                    for(String key:resultScannerBig.keySet()){
                        Map<String, String> dataResult =  resultScannerBig.get(key);
                        if(StrUtil.isBlank(dataResult.get("gpsTime"))){
                            continue;
                        }
                        resultScanner.put(dataResult.get("gpsTime"),dataResult);
                    }

                    if(resultScanner == null || resultScanner.size()==0){
                        resultData.setMessage("无数据");
                        resultData.setCode(200);
                        return resultData;
                    }
                    Map<String, String> datamap = null;
                    for(String key:resultScanner.keySet()){
                        datamap =  resultScanner.get(key);
                        //HBASE查询数据结果
                        //定位经纬度 装载
                        Map<String, String> jwdmap = new HashMap<>();
                        if ("wyc".equals(industryType)){
                            String type="";
                            if (datamap.get("enCode").equals("1")){
                                type="GCJ-02";
                            }else if (datamap.get("enCode").equals("2")){
                                type="WGS-84";
                            }else if (datamap.get("enCode").equals("3")){
                                type="BD-09";
                            }
//                            //判断坐标是否在中国境内
//                            if(StrUtil.isNotEmpty(datamap.get("lon")) && StrUtil.isNotEmpty(datamap.get("lat")) &&
//                                    !mapUtil.isInChina(type,Double.valueOf(datamap.get("lon")),Double.valueOf(datamap.get("lat")))){
//                                continue;
//                            }
                            jwdmap = CommonUtils.GPSformatConversion(type, datamap.get("lon"), datamap.get("lat"));
                        }else {
                            jwdmap = CommonUtils.GPSformatConversion("WGS-84", datamap.get("longitude"), datamap.get("latitude"));
                            //判断坐标是否在中国境内
//                            if(StrUtil.isNotEmpty(datamap.get("lon")) && StrUtil.isNotEmpty(datamap.get("lat")) &&
//                                    !mapUtil.isInChina("GCJ-02",Double.valueOf(datamap.get("lon")),Double.valueOf(datamap.get("lat")))){
//                                continue;
//                            }
                        }
                        //方位
                        jwdmap.put("FX", positionSwitchUtils.positionSwitch(industryType, datamap.get("azimuth")));
                        //车牌号
                        jwdmap.put("CPH", cph);
                        //GPS 时间
                        jwdmap.put("SJ", datamap.get("gpsTime"));
                        //速度
                        jwdmap.put("SD", "wyc".equals(industryType)?datamap.get("speed"):datamap.get("instantaneousVelocity"));
                        jwdList.add(jwdmap);
                        Collections.sort(jwdList, new Comparator<Map>() {

                            @Override
                            public int compare(Map o1, Map o2) {
                                return (o1.get("SJ").toString().compareTo(o2.get("SJ").toString()));
                            }

                        });
                        track.setCph(trackVo.getVehicleLicense());
                        //轨迹查询返回
                        track.setCoordList(jwdList);
                        resultData.setData(track);
                    }
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
            resultData.setCode(500);
            resultData.setMessage("系统错误");
        }
        resultData.setCode(200);
        return resultData;
    }

    /**
     * 对外查询轨迹与定位方法
     * @return
     */
    @RequestMapping("/getTrackPositioning")
    public ResultData getTrackPositioning(TrackVo trackVo){
        Console.log("进入对外查询轨迹与定位方法");
        //返回实体类
        ResultData resultData = new ResultData();
        Map<String,Object> coordMap = new HashMap<>();//定位返回
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合
        String cph = trackVo.getVehicleLicense();
        String tableName = "";//表名
        String field = "";//字段名
        String industryType = trackVo.getIndustryType();//车辆类型
        try {
            //判断必传字段
            if(trackVo == null || StrUtil.isEmpty(trackVo.getType()) ||
                    StrUtil.isEmpty(trackVo.getIndustryType()) || StrUtil.isEmpty(trackVo.getVehicleLicense())){
                Console.log("参数有误程序终止!!!!!!!!!");
                resultData.setCode(500);
                resultData.setMessage("参数有误");
                return resultData;
            }
            Console.log("--------------对外查询接口验证必穿参数完成!!!!!!!!!");

            String vehicleLicense = "";
            //过滤中文
            Date date = DateUtil.parse(trackVo.getStartDate());
            if (trackVo.getType().equals("track")){
                if(date.after(DateUtil.parse("2022-12-14"))){
                    vehicleLicense = trackVo.getVehicleLicense();
                }else {
                    vehicleLicense = FilterStrUtil.filterChinese(trackVo.getVehicleLicense());
                }
            }else {
                vehicleLicense = FilterStrUtil.filterChinese(trackVo.getVehicleLicense());
            }
            Console.log("--------------对外查询接口验证是否需要过滤中文完成!!!!!!!!!");

            //过滤中文
            trackVo.setVehicleLicense(vehicleLicense);
            //判断是否是轨迹 如果是轨迹 判断开始时间结束时间 是否为空
            if("track".equals(trackVo.getType())){
                if(StrUtil.isEmpty(trackVo.getStartDate()) || StrUtil.isEmpty(trackVo.getEndDate())){
                    Console.log("查询轨迹缺少开始和结束时间程序终止!!!!");
                    resultData.setCode(500);
                    resultData.setMessage("参数有误");
                    return resultData;
                }
            }
            Console.log("--------------对外查询接口验证轨迹是否传开始结束时间完成!!!!!!!!!");
            //判断行业类型 添加 表名和 车牌字段
            if("hwc".equals(industryType) || "lyc".equals(industryType) || "sjkyc".equals(industryType)){
                Console.log("--------------对外查询接口判断行业区分表名!!!!!!!!!行业类型="+industryType);
                tableName = PASSENGER_DANGEROUS_CAR_GPS;
                Console.log("--------------对外查询接口判断行业区分表名!!!!!!!!!表名为="+tableName);
                field = "numberPlates";
            }else if("wyc".equals(industryType)){
                Console.log("--------------对外查询接口判断行业区分表名!!!!!!!!!行业类型="+industryType);
                tableName = ONLINE_CAR_HAILING_GPS;
                Console.log("--------------对外查询接口判断行业区分表名!!!!!!!!!表名为="+tableName);
                field = "vehicleLicense";
            }else if("xyc".equals(industryType) || "hyc".equals(industryType)){
                Console.log("--------------对外查询接口判断行业区分表名!!!!!!!!!行业类型="+industryType);
                if("track".equals(trackVo.getType())){
                    //调用巡游车查询getXYCGJ
                    jwdList = getXYCGJ(trackVo);
                }else if("coord".equals(trackVo.getType())){
                    jwdList = getXYCDW(trackVo);
                }
                coordMap.put("cph",trackVo.getVehicleLicense());
                coordMap.put("coordList",jwdList);

                resultData.setData(coordMap);
                resultData.setCode(200);
                return resultData;
            }

            //创建HBASE查询器
            Scan scan = new Scan();
            //创建条件查询
            FilterList filterList = new FilterList(FilterList.Operator.MUST_PASS_ALL);
            SingleColumnValueFilter filter = null;

            //添加查询条件
            filter = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes(field),
                    CompareFilter.CompareOp.EQUAL, Bytes.toBytes(trackVo.getVehicleLicense()));
            filterList.addFilter(filter);
            Console.log("--------------对外查询接口创建HBASE查询器添加过滤条件完成-------------------");
            //如果是定位查询Redis
            if("coord".equals(trackVo.getType())){
                String gpsJson = String.valueOf(redisUtil.get(cph));
                Console.log("--------------对外查询接口如果是定位查询成功 数据为="+gpsJson);
                if(StrUtil.isBlankIfStr(gpsJson)){
                    Console.log("--------------对外查询接口如果是定位查询失败 数据为="+gpsJson);
                    resultData.setMessage("无数据");
                    resultData.setCode(200);
                    return resultData;
                }
                if("wyc".equals(industryType)){
                    OnlineCarHailingGPS onlineCarHailingGPS = JSONUtil.toBean(gpsJson,OnlineCarHailingGPS.class);
                    Console.log("网约车定位实体数据================="+onlineCarHailingGPS);
                    if(onlineCarHailingGPS!=null){
                        //定位经纬度 装载
                        Map<String, String> jwdmap = new HashMap<>();
                        jwdmap.put("Lon",onlineCarHailingGPS.getLon());
                        jwdmap.put("Lat",onlineCarHailingGPS.getLat());
                        jwdmap.put("gpsTime",onlineCarHailingGPS.getGpsTime());
                        jwdmap.put("sscs",onlineCarHailingGPS.getSpeed());
                        jwdmap.put("fwj",onlineCarHailingGPS.getAzimuth());
                        jwdList.add(jwdmap);
                        coordMap.put("cph",trackVo.getVehicleLicense());
                        coordMap.put("coordList",jwdList);
                    }
                }else{
                    PassDangCarGps passDangCarGps = JSONUtil.toBean(gpsJson,PassDangCarGps.class);
                    Console.log("其他行业定位实体数据================="+passDangCarGps);
                    if(passDangCarGps!=null){
                        //定位经纬度 装载
                        Map<String, String> jwdmap = new HashMap<>();
                        jwdmap.put("Lon",passDangCarGps.getLongitude());
                        jwdmap.put("Lat",passDangCarGps.getLatitude());
                        jwdmap.put("gpsTime",passDangCarGps.getGpsTime());
                        jwdmap.put("sscs",passDangCarGps.getInstantaneousVelocity());
                        jwdmap.put("fwk",passDangCarGps.getAzimuth());
                        jwdList.add(jwdmap);
                        coordMap.put("cph",trackVo.getVehicleLicense());
                        coordMap.put("coordList",jwdList);
                    }
                }
                resultData.setData(coordMap);
                resultData.setMessage("查询成功");
                resultData.setCode(200);
                Console.log("==============定位查询完成 返回值为=========="+resultData);
                return resultData;
            }

            //如果是轨迹 则添加时间区间条件
            if("track".equals(trackVo.getType())){
                long starTimelong =  DateUtil.parse(trackVo.getStartDate()).getTime();//开始时间
                long endTImelong = DateUtil.parse(trackVo.getEndDate()).getTime();//结束时间
//                scan.setTimeRange(starTimelong,endTImelong);
                String starRowKey = trackVo.getVehicleLicense()+"_"+ starTimelong;
                String endRowKey = trackVo.getVehicleLicense()+"_"+endTImelong;
                scan.setStartRow(starRowKey.getBytes());//开始的key
                scan.setStopRow(endRowKey.getBytes());//结束的key
                Console.log("车牌号:"+trackVo.getVehicleLicense()+"  starTimelong:"+starTimelong+" endTImelong:"+endTImelong+"");
            }
            Console.log("==============如果是轨迹 添加时间区间条件===========" );

                    //查询HBASE
            Map<String, Map<String, String>> resultScanner = hbaseService.queryData(tableName,  scan);
            Console.log("=======对外查询轨迹数据为==============="+resultScanner);
            if(resultScanner == null){
                Console.log("=======对外查询轨迹数据为==============="+resultScanner);
                resultData.setMessage("无数据");
                return resultData;
            }
            Map<String, String> datamap = null;
            for(String key:resultScanner.keySet()){
                datamap =  resultScanner.get(key);
                //HBASE查询数据结果
                //定位经纬度 装载
                Map<String, String> jwdmap = new HashMap<>();
                jwdmap.put("Lon","wyc".equals(industryType)?datamap.get("lon"):datamap.get("longitude"));
                jwdmap.put("Lat","wyc".equals(industryType)?datamap.get("lat"):datamap.get("latitude"));
                jwdmap.put("gpsTime",datamap.get("gpsTime"));
                jwdmap.put("sscs","wyc".equals(industryType)?datamap.get("speed"):datamap.get("instantaneousVelocity"));
                jwdmap.put("fwj",datamap.get("azimuth"));
                jwdList.add(jwdmap);
                Console.log("---------经纬度集合-----------=="+jwdList);
            }
            coordMap.put("cph",trackVo.getVehicleLicense());
            coordMap.put("coordList",jwdList);
        }catch (Exception e) {
            e.printStackTrace();
            resultData.setCode(500);
            resultData.setMessage("系统错误");
        }
        resultData.setData(coordMap);
        resultData.setCode(200);
        return resultData;
    }

    /**
     * 查询巡游车轨迹方法
     * @return
     */
    @RequestMapping("/getXYCGJ")
    public List<Map<String,String>> getXYCGJ(TrackVo trackVo) throws Exception{
        List<Map<String,String>> jwdList = queryGPSService.getXYCGJ(trackVo);
        return jwdList;
    }

    /**
     * 查询巡游车定位方法
     * @return
     */
    @RequestMapping("/getXYCDW")
    public  List<Map<String,String>> getXYCDW(TrackVo trackVo) throws Exception{
        List<Map<String,String>> jwdList = queryGPSService.getXYCDW(trackVo);
        return jwdList;
    }


    /**
     * 查询网约车订单信息
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param orderNo   订单编号
     * @param driverName    驾驶人信息
     * @param vehicleLicense    车牌号
     * @param driverIdCode  网约车驾驶员证号
     * @param passengerTel  乘客电话
     * @param offTimeStart  乘客上下车时间
     * @param offTimeEnd
     * @param page          开始页码
     * @param pageSize      每页显示多少
     * @return
     */
    @RequestMapping("/getWyeOrders")
    public ResultDataLong getWyeOrders(String startTime,String endTime,String orderNo,
                                   String driverName,String vehicleLicense,String driverIdCode, String passengerTel,
                                   String offTimeStart,String offTimeEnd,int page,int pageSize){

        Console.log("=======查询网约车订单信息: startTime:"+startTime+" endTime:"+endTime +" orderNo:"+orderNo
                +" driverName:"+driverName+" vehicleLicense:"+vehicleLicense+" driverIdCode:"+driverIdCode+" passengerTel:"+passengerTel
                +" offTimeStart:"+offTimeStart+" offTimeEnd:"+offTimeEnd+ " page:"+page+" pageSize:"+pageSize);
        ResultDataLong resultData = new ResultDataLong();
//        startTime = offTimeStart;
//        endTime = offTimeEnd;
//        if (StrUtil.isEmpty(offTimeStart) || StrUtil.isEmpty(offTimeStart)) {
//            resultData.setMessage(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getMsg());
//            resultData.setCode(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getCode());
//            return resultData;
//        }
        JSONObject json = new JSONObject();
        json.set("startTime",startTime);
        json.set("endTime",endTime);
        json.set("orderNo",orderNo);
        json.set("driverName",driverName);
        json.set("vehicleLicense",vehicleLicense);
        json.set("driverIdCode",driverIdCode);
        json.set("passengerTel",passengerTel);
        json.set("offTimeStart",offTimeStart);
        json.set("offTimeEnd",offTimeEnd);
        json.set("page",page);
        json.set("pageSize",pageSize);
        String resultjson = HttpRequest.post(ipport+wycOrderUrl).form(json).timeout(50000).execute().body();
        if(StrUtil.isBlank(resultjson)){
            resultData.setCode(500);
            resultData.setMessage("查询网约车订单数据失败");
            return resultData;
        }
        JSONObject resultObj = JSONUtil.parseObj(resultjson);
        if(String.valueOf(resultObj.get("code")).equals("500")){
            resultData.setCode(500);
            resultData.setMessage("查询网约车订单数据失败");
            return resultData;
        }
        if(String.valueOf(resultObj.get("code")).equals("201")){
            resultData.setCode(201);
            resultData.setMessage("网约车订单无数据");
            return resultData;
        }
        JSONArray jsonArray = JSONUtil.parseArray(resultObj.get("data"));
        resultData.setData(jsonArray);
        return resultData;


//
//
//        //创建HBASE查询器
//        Scan scan = new Scan();
//        //计数标识，如果是除却基本时间范围还有其他查询条件，则采用HBase的统计计数，否则采用计数表统计计数
//        boolean flag = false;
//        long size = 0L;
//        try {
//
//
//            startTime = offTimeStart;
//            endTime = offTimeEnd;
//
//            if (StrUtil.isEmpty(offTimeStart) || StrUtil.isEmpty(offTimeStart)) {
//                resultData.setMessage(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getMsg());
//                resultData.setCode(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getCode());
//                return resultData;
//            }
//            long starTimelong =  DateUtil.parse(startTime).getTime();//开始时间
//            long endTImelong = DateUtil.parse(endTime).getTime();//结束时间
//            //不能超过一天
//            if(starTimelong - endTImelong > 86400000){
//                resultData.setMessage(ReturnDataError.CREATE_TIME_OVER_ERROR.getMsg());
//                resultData.setCode(ReturnDataError.CREATE_TIME_OVER_ERROR.getCode());
//                return resultData;
//            }
//
//            StringBuffer strTime=new StringBuffer("");
//            StringBuffer finishTime=new StringBuffer("");
//
//           if(DateUtil.parse("2022-03-22 17:00:00").getTime() - DateUtil.parse(startTime).getTime()>0 &&
//                   DateUtil.parse("2022-03-15 00:00:00").getTime() - DateUtil.parse(startTime).getTime() < 0 &&
//                   DateUtil.parse("2022-03-22 17:00:00").getTime() - DateUtil.parse(endTime).getTime()>0 &&
//                   DateUtil.parse("2022-03-15 00:00:00").getTime() - DateUtil.parse(endTime).getTime() < 0){
//               strTime.append(startTime);
//               finishTime.append(endTime);
//           }else{
//               strTime.append(startTime.replaceAll("-","")
//                       .replaceAll(":","").replaceAll(" ",""));
//               finishTime.append(endTime.replaceAll("-","")
//                       .replaceAll(":","").replaceAll(" ",""));
//           }
//            System.out.println("查询网约车订单信息开始RowKey："+strTime.toString());
//            System.out.println("查询网约车订单信息结束RowKey："+finishTime.toString());
//
//            scan.setStartRow(strTime.toString().getBytes());
//            scan.setStopRow(finishTime.toString().getBytes());
//
//
//            FilterList filterList = new FilterList();
//            scan.setFilter(filterList);
//            //驾驶员
//            if (StrUtil.isNotEmpty(driverName)) {
//                SingleColumnValueFilter filter1 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("driverName"),
//                        CompareOperator.EQUAL, new SubstringComparator(driverName));
//                filter1.setFilterIfMissing(true);
//                filterList.addFilter(filter1);
//                flag = true;
//            }
//            //车牌号
//            if(StrUtil.isNotEmpty(vehicleLicense)) {
//                SingleColumnValueFilter filter2 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("vehicleLicense"),
//                        CompareOperator.EQUAL, new SubstringComparator(vehicleLicense));
//                filter2.setFilterIfMissing(true);
//                filterList.addFilter(filter2);
//                flag = true;
//            }
//            //网约车驾驶员证号
//            if(StrUtil.isNotEmpty(driverIdCode)){
//                SingleColumnValueFilter filter3 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("driverIdCode"),
//                        CompareOperator.EQUAL, new SubstringComparator(driverIdCode));
//                filter3.setFilterIfMissing(true);
//                filterList.addFilter(filter3);
//                flag = true;
//            }
//            //订单号
//            if(StrUtil.isNotEmpty(orderNo)){
//                SingleColumnValueFilter filter4 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("orderNo"),
//                        CompareOperator.EQUAL, new SubstringComparator(orderNo));
//                filter4.setFilterIfMissing(true);
//                filterList.addFilter(filter4);
//                flag = true;
//            }
//            //乘客电话
//            if(StrUtil.isNotEmpty(passengerTel)){
//                SingleColumnValueFilter filter5 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("passengerTel"),
//                        CompareOperator.EQUAL, new SubstringComparator(passengerTel));
//                filter5.setFilterIfMissing(true);
//                filterList.addFilter(filter5);
//                flag = true;
//            }
//            //乘客上下车时间
//            /*if(StrUtil.isNotEmpty(offTimeStart) || StrUtil.isNotEmpty(offTimeEnd)){
//                List<Long> list = new ArrayList<>();
//                if(StrUtil.isNotEmpty(offTimeStart)) {
//                    list.add(DateUtil.parse(offTimeStart).getTime());
//                }
//                if(StrUtil.isNotEmpty(offTimeEnd)) {
//                    list.add(DateUtil.parse(offTimeEnd).getTime());
//                }
//                TimestampsFilter timestampsFilter = new TimestampsFilter(list);
//                filterList.addFilter(timestampsFilter);
//                flag = true;
//            }*/
//            if(flag){
////                Scan scan2 = new Scan();
////                scan2.setFilter(filterList);
////                size = hbaseService.countOrdersInHBase(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,  scan2);
//            } else {
//                size = getCountOrder(starTimelong, endTImelong);
//            }
//            PageFilter pageFilter = new PageFilter(pageSize *page);
//            filterList.addFilter(pageFilter);
//            System.out.println(DateUtil.date().toString());
//            //查询HBASE
//            Map<String, Map<String, String>> resultScanner = hbaseService.queryData(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,  scan);
//            System.out.println(DateUtil.date().toString());
//            Console.log("=======查询网约车订单信息结果: "+resultScanner.toString());
//            List<SingleOperation> datas = new ArrayList<>();
//            SingleOperation singleOperation = null;
//            //客户端分页
//            int i = 0;
//            // 计算起始页和结束页
//
//            Integer firstPage = (page-1) *pageSize;
//            Integer endPage = firstPage + pageSize;
//            for(String key:resultScanner.keySet()){
//                if (!resultScanner.isEmpty() && i >= firstPage && i < endPage) {
//                    singleOperation =  BeanUtil.fillBeanWithMap(resultScanner.get(key), new SingleOperation(), false);
//                    datas.add(singleOperation);
//                }
//                if (datas.size() == pageSize) {
//                    break;
//                }
//                i++;
//            }
//            if(!flag) {
//                resultData.setSize(size);
//            }
//            resultData.setData(datas);
//            resultData.setCode(200);
//            resultData.setMessage("查询网约车订单数据成功");
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//
//        return resultData;
    }

    private long getCountOrder(long startTimeLong, long endTimeLong){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        LambdaQueryWrapper<SysCount> wrapper = Wrappers.lambdaQuery();
        Date startTime = new Date(startTimeLong);
        Date endTime = new Date(endTimeLong);
        wrapper.ge(SysCount::getStatDate, startTime);
        wrapper.le(SysCount::getStatDate, endTime);
        List<SysCount> sysCountList = sysCountService.list(wrapper);
        if(sysCountList.size() == 0) {
            return 0L;
        } else {
            AtomicLong size = new AtomicLong(0L);
            sysCountList.stream().forEach(sysCount -> size.addAndGet(sysCount.getCount()));
            return size.get();
        }
    }



    @RequestMapping("/getWyeOrdersTest")
    public ResultData getWyeOrdersTest(String startTime,String endTime,String orderNo,
                                       int page,int pageSize){

        Console.log("=======查询网约车订单信息: startTime:"+startTime+" endTime:"+endTime +" orderNo:"+orderNo +" page:"+page+" pageSize:"+pageSize);
        ResultData resultData = new ResultData();
        //创建HBASE查询器
        Scan scan = new Scan();
        try {
            if (StrUtil.isEmpty(startTime) || StrUtil.isEmpty(endTime)) {
                resultData.setMessage(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getMsg());
                resultData.setCode(ReturnDataError.CREATE_TIME_EMPTY_ERROR.getCode());
                return resultData;
            }
            long starTimelong =  DateUtil.parse(startTime).getTime();//开始时间
            long endTImelong = DateUtil.parse(endTime).getTime();//结束时间
            //不能超过一天
            if(starTimelong - endTImelong > 86400000){
                resultData.setMessage(ReturnDataError.CREATE_TIME_OVER_ERROR.getMsg());
                resultData.setCode(ReturnDataError.CREATE_TIME_OVER_ERROR.getCode());
                return resultData;
            }
            StringBuffer strTime=new StringBuffer("");
            strTime.append(startTime.replaceAll("-","")
                    .replaceAll(":","").replaceAll(" ",""));
            StringBuffer finishTime=new StringBuffer("");
            finishTime.append(endTime.replaceAll("-","")
                    .replaceAll(":","").replaceAll(" ",""));

            System.out.println("开始RowKey："+strTime.toString());
            System.out.println("结束RowKey："+finishTime.toString());

            scan.setStartRow(strTime.toString().getBytes());
            scan.setStopRow(finishTime.toString().getBytes());
            FilterList filterList = new FilterList();
            scan.setFilter(filterList);


            //订单号
            if(StrUtil.isNotEmpty(orderNo)){
                SingleColumnValueFilter filter4 = new SingleColumnValueFilter(Bytes.toBytes("data"), Bytes.toBytes("orderNo"),
                        CompareOperator.EQUAL, new SubstringComparator(orderNo));
                filter4.setFilterIfMissing(true);
                filterList.addFilter(filter4);
            }


            PageFilter pageFilter = new PageFilter(pageSize *page);
            filterList.addFilter(pageFilter);
            System.out.println(DateUtil.date().toString());
            //查询HBASE
            Map<String, Map<String, String>> resultScanner = hbaseService.queryData(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,  scan);
            System.out.println(DateUtil.date().toString());
            Console.log("=======查询网约车订单信息结果: "+resultScanner.size());
            Console.log("=======查询网约车订单信息: "+resultScanner.toString());

            List<SingleOperation> datas = new ArrayList<>();
            SingleOperation singleOperation = null;
            //客户端分页
            int i = 0;
            // 计算起始页和结束页
            Integer firstPage = (page-1) *pageSize;
            Integer endPage = firstPage + pageSize;
            for(String key:resultScanner.keySet()){
                if (!resultScanner.isEmpty() && i >= firstPage && i < endPage) {
                    singleOperation =  BeanUtil.fillBeanWithMap(resultScanner.get(key), new SingleOperation(), false);
                    datas.add(singleOperation);
                    System.out.println(singleOperation.toString());
                }
                if (datas.size() == pageSize) {
                    break;
                }
                i++;
            }
            System.out.println(DateUtil.date().toString());
            resultData.setCode(datas.size());
            resultData.setData(datas);
        }catch (Exception e){
            e.printStackTrace();
        }

        return resultData;
    }

    public static void main(String[] args) {
        List<Map<String,String>> jwdList= new ArrayList<>();//经纬度集合

        String jsonStr="[{\n" +
                "\t\"LON84\": \"116.71555\",\n" +
                "\t\"AZIMUTHS\": \"132\",\n" +
                "\t\"LON02\": \"116.721614\",\n" +
                "\t\"LAT84\": \"40.101746\",\n" +
                "\t\"LAT02\": \"40.10296\",\n" +
                "\t\"SPEED\": \"490.0\",\n" +
                "\t\"GPS_TIME\": \"20221222074903\",\n" +
                "\t\"VEHICLE_STATUS\": \"0\",\n" +
                "\t\"PLATE_NUMBER\": \"BD08694\"\n" +
                "}, {\n" +
                "\t\"LON84\": \"116.710785\",\n" +
                "\t\"AZIMUTHS\": \"119\",\n" +
                "\t\"LON02\": \"116.716839\",\n" +
                "\t\"LAT84\": \"40.10053\",\n" +
                "\t\"LAT02\": \"40.101738\",\n" +
                "\t\"SPEED\": \"570.0\",\n" +
                "\t\"GPS_TIME\": \"20221222074932\",\n" +
                "\t\"VEHICLE_STATUS\": \"0\",\n" +
                "\t\"PLATE_NUMBER\": \"BD08694\"\n" +
                "}, {\n" +
                "\t\"LON84\": \"116.7074\",\n" +
                "\t\"AZIMUTHS\": \"111\",\n" +
                "\t\"LON02\": \"116.713446\",\n" +
                "\t\"LAT84\": \"40.0984\",\n" +
                "\t\"LAT02\": \"40.099603\",\n" +
                "\t\"SPEED\": \"260.0\",\n" +
                "\t\"GPS_TIME\": \"20221222075000\",\n" +
                "\t\"VEHICLE_STATUS\": \"0\",\n" +
                "\t\"PLATE_NUMBER\": \"BD08694\"\n" +
                "}]";
        if(StrUtil.isEmpty(jsonStr)  || jsonStr.length() == 4){

            return ;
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
            jwdmap.put("FX",positionSwitchUtils.positionSwitch("xyc",dict.getStr("AZIMUTHS")));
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
        System.out.println(jwdList);
        return ;
    }

}
