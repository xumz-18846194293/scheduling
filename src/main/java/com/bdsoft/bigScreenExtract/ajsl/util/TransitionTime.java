package com.bdsoft.bigScreenExtract.ajsl.util;

import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;

import javax.xml.crypto.Data;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Zhao
 * @create 2022-06-01-8:53
 */
public class TransitionTime {

    /**
     * 获取当前日期及统计时间的起始时间
     *
     * @param timeType
     * @param interval
     */
    public static Map getTime(String timeType, Integer interval) {
        //获取当前时间
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date endDate = new Date(System.currentTimeMillis());
        String endTime = formatter.format(endDate);
        //获取起始时间
        Date startDate = stepTime(timeType, endDate, interval);
        String startTime = formatter.format(startDate);
        //封装
        Map time = new LinkedHashMap<>();
        if (timeType == "1") {
            time.put("startTimeHyphen", startTime.substring(0, 10));
            time.put("endTimeHyphen", endTime.substring(0, 10));
            time.put("startTime", startTime.replace("-", "").substring(0, 8));
            time.put("endTime", endTime.replace("-", "").substring(0, 8));
        } else if (timeType == "2") {
            time.put("startTime", startTime.replace("-", "").substring(0, 6));
            time.put("endTime", endTime.replace("-", "").substring(0, 6));
        } else if (timeType == "3") {
            time.put("startTime", startTime.replace("-", "").substring(0, 4));
            time.put("endTime", endTime.replace("-", "").substring(0, 4));
        }
        return time;

    }

    /**
     * 获取起始时间
     *
     * @param timeType
     * @param sourceDate
     * @param interval
     * @return
     */
    public static Date stepTime(String timeType, Date sourceDate, int interval) {
        Date res = null;
        boolean ok = true;
        if (TimeConstant.kqYes) {
            try {
                res =  new SimpleDateFormat("yyyy-MM-dd").parse(TimeConstant.start_date);
                ok = false;
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        if(ok){
            Calendar c = Calendar.getInstance();
            c.setTime(sourceDate);
            switch (timeType) {
                case "1": //日
                    c.add(Calendar.DATE, interval);
                    break;
                case "2": //月份
                    c.add(Calendar.MONTH, interval);
                    break;
                case "3": //年份
                    c.add(Calendar.YEAR, interval);
                    break;
            }
            res = c.getTime();
        }
        return res;
    }
}
