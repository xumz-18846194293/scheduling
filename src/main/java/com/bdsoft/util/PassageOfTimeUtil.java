package com.bdsoft.util;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.util
 * @Author: lyc
 * @CreateTime: 2023-07-25  11:24
 * @Description: 时间偏移
 * @Version: 1.0
 */

@Component
public class PassageOfTimeUtil {



    public String passageOfTime(int minute){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetMinute(date, minute);
        String Date = DateUtil.format(dateTime, "yyyyMMdd");
        return Date;
    }

    public String passageOfTimeTwo(int minute){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetMinute(date, minute);
        String Date = DateUtil.format(dateTime, "yyyyMMddHHmmss");
        return Date;
    }

    public String passageOfTimeThree(int minute){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetMinute(date, minute);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd HH:mm:ss");
        return Date;
    }

    public String passageOfTimeHor(int hor){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetHour(date, hor);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd HH:mm:ss");
        return Date;
    }

    public String passageOfTimeFour(int minute){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetMinute(date, minute);
        String Date = DateUtil.format(dateTime, "yyyyMMddHHmm");
        return Date;
    }

    public String passageOfTimeFive(){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetDay(date, -1);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd HH:mm:ss");
        return Date;
    }

    public String passageOfTimeSix(){
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetDay(date, -1);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd");
        return Date;
    }

    public String passageOfTimeSeven(int minute){
        Date date = new Date();
        String Date = DateUtil.format(date, "yyyy-MM-dd");
        return Date;
    }

    public static void main(String[] args) {
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetDay(date, -1);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd");
        System.out.println(Date);
    }
}