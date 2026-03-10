package com.bdsoft.bigScreenExtract.ajsl.constants;

import java.util.Date;

/**
 * @author Zhao
 * @create 2022-06-01-10:33
 */
public class TimeConstant {
    /**
     * 时间类型为年月日
     */
    public static final String timeType_date = "1";
    /**
     * 时间类型为年月
     */
    public static final String timeType_month = "2";
    /**
     * 时间类型为年
     */
    public static final String timeType_year = "3";
    /**
     * 统计除当年外前n年
     */
    public static final Integer year = -1;
    /**
     * 统计除当月外前n月
     */
    public static final Integer month = -1;
    /**
     * 统计除当日外前n天
     */
    public static final Integer date = 30;

    /**
     * 统计开始日期,例如2022-01-01
     */
    public static final String start_date = "2018-01-01";

    /**
     * 是否开启统计年份月份日期优先：如果需要指定某一年月日开始抽取则true,如果指定倒退多少年月日开始抽取为false
    **/
    public static final boolean kqYes = true;
}
