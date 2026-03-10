package com.bdsoft.hbase.util;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.util.CoordinateTransform;
import com.bdsoft.util.FilterStrUtil;

import javax.xml.crypto.Data;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 地图坐标工具类
 *
 * @author 徐明志
 * @version 1.0.0
 * @ClassName mapUtil.java
 * @createTime 2022年08月16日 09:14:00
 */
public class mapUtil {

    /**
     * 判断 坐标是否再中国
     * @return
     */
    public static boolean isInChina(String type,double lon,double lat){
        double[] coordinate = null;
        if("GCJ-02".equals(type)){
            coordinate = CoordinateTransform.transformGCJ02ToWGS84(lon,lat);
        }else if("WGS-84".equals(type)){
            coordinate = CoordinateTransform.transformWGS84ToBD09(lon,lat);
        }else if("BD-09".equals(type)){
            coordinate[0] = lon;
            coordinate[1] = lat;
        }

        double longitude = coordinate[1];
        double latitude = coordinate[0];
        if(longitude > 70.206266 && longitude<135.462718 && latitude>55.119318 && latitude<0.235335){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetHour(date, -1);
//        String yyyyMMddHHmmss = DateUtil.format(dateTime, "yyyyMMddHHmm");

//        List<String> list = Arrays.asList("A","B","C","D","A");
//        String result=  list.stream().sorted().collect(Collectors.joining());
////        System.out.println(result);
//
//        System.out.println(list.stream().sorted().collect(Collectors.joining()));
//        System.out.println(list.stream().distinct().collect(Collectors.toList()));
//        System.out.println(list.stream().filter();
//        Integer degreesNumber = Integer.valueOf("87.2");
//        Integer.parseInt("87.2");
//        Integer roundCount =Double.valueOf(String.valueOf("87.2"));
//        Integer roundCount =Double.valueOf(87.2).intValue();
//        System.out.println(roundCount);


//        for (int i = 0;true ; i++) {
//            System.out.println(i);
//        }

    }

}
