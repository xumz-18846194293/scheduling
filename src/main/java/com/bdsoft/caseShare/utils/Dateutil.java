/**
 * @projectName scheduling
 * @package com.bdsoft.caseShare.utils
 * @className com.bdsoft.caseShare.utils.Dateutil
 */
package com.bdsoft.caseShare.utils;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/**
 * Dateutil
 *
 * @author shiwei
 * @version 1.0
 * @description 时间日期处理
 * @date 2023/3/14 18:06
 */
public class Dateutil {
    public static String YMD_PATTERN = "yyyy-MM-dd";
    public static String YMDH_PATTERN = "yyyy-MM-dd HH";
    public static String YMDHM_PATTERN = "yyyy-MM-dd HH:mm";
    public static String YMDHMS_PATTERN = "yyyy-MM-dd HH:mm:ss";

    /**
     * Date类型转换成LocalDateTime
     *
     * @param date 需要转换的日期
     * @return LocalDateTime
     **/
    public static LocalDateTime dateToDateTime(Date date) {
        if (date != null) {
            Instant instant = date.toInstant();
            ZoneId zone = ZoneId.systemDefault();
            return LocalDateTime.ofInstant(instant, zone);
        } else {
            return null;
        }
    }

    /**
     * 日期字符串转换成Date类型
     *
     * @param dateStr 需要转换的日期 无符号，长度需截取
     * @param pattern 日期格式
     * @return Date
     **/
    public static Date strToDate(String dateStr, String pattern) {
        if (!StrUtil.isEmptyIfStr(dateStr)) {
            dateStr = dateStr.replaceAll(":", "");
            dateStr = dateStr.replaceAll("-", "");
            dateStr = dateStr.replaceAll(" ", "");
            // 处理长度到14
            if (dateStr.length() >= 14) {
                dateStr = dateStr.substring(0, 14);
            } else {
                int a = 14 - dateStr.length();
                String str = "";
                for (int i = 0; i < a; i++) {
                    str += "0";
                }
                dateStr = dateStr + str;
            }
            if (YMD_PATTERN.equals(pattern)) {
                dateStr = dateStr.substring(0, 8) + "000000";
            }
            if (YMDH_PATTERN.equals(pattern)) {
                dateStr = dateStr.substring(0, 10) + "0000";
            }
            if (YMDHM_PATTERN.equals(pattern)) {
                dateStr = dateStr.substring(0, 12) + "00";
            }
            if (YMDHMS_PATTERN.equals(pattern)) {
                dateStr = dateStr.substring(0, 14);
            }
        }
        return DateUtil.parse(dateStr);
    }

    /**
     * 日期字符串转换成Date类型
     *
     * @param date    需要转换的日期
     * @param pattern 日期格式
     * @return Date
     **/
    public static Date dateToFormate(Date date, String pattern) {
        if (StrUtil.isEmptyIfStr(pattern)) {
            pattern = YMDHMS_PATTERN;
        }
        Date res = null;
        String dateStr = null;
        if (date != null) {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            try {
                dateStr = sdf.format(date);
                dateStr = dateStr.replaceAll(":", "").replaceAll("-", "").replaceAll(" ", "");
                res = sdf.parse(dateStr);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return res;
    }

    public static void main(String[] args) {
//        strToDate("20220101", null);
//        strToDate("20230510122445", "yyyy-MM-dd HH:mm:ss");
//        DateTime a = DateUtil.parse("20230510122445");
        getLastMonthEndDay();
    }

    /**
     * 获取当前日期的上个月月底的日期
     * @return
     */
    public static String getLastMonthEndDay(){
        // 创建日期格式化对象
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        // 获取当前日期
        Date currentDate = new Date();
        // 格式化当前日期
        String formattedDate = dateFormat.format(currentDate);
        // 创建Calendar对象
        Calendar calendar = Calendar.getInstance();
        // 设置Calendar对象的时间为当前日期
        calendar.setTime(currentDate);
        // 将月份减1
        calendar.add(Calendar.MONTH, -1);
        // 将日期设置为1号
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        // 获取上个月的最后一天
        int lastDay = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(Calendar.DAY_OF_MONTH, lastDay);
        // 格式化日期为所需的格式
        String formattedLastDay = dateFormat.format(calendar.getTime());
        System.out.println("当前日期：" + formattedDate);
        System.out.println("上个月末：" + formattedLastDay);
        return formattedLastDay;
    }
}
 