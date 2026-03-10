package com.bdsoft.httpapi.constant;

/**
 * 提供给二包的GPS相关的常量.
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName JtwGPSConstant.java
 * @createTime 2022年06月30日 13:56:00
 */
public class JtwGPSConstant {

    /**
     * 提供给二包查询的网约车GPS数据在redis中的key前缀
     */
    public static final String REDIS_KEY_GPS_PREFIX = "JTW_GEO_";

    /**
     * 提供给二包查询的网约车GPS数据过期时间
     */
    public static final Integer REDIS_KEY_GPS_EXPIR_TIME_SECONDS = 60;

    /**
     * GPS数据入库计数每24小时入库
     */
    public static final Integer REDIS_KEY_HBASE_COUNT_HOURS = 5;

    /**
     * 作为查询点在redis中的key值
     */
    public static final String SEARCH_CENTER_CPH = "京AAAAAA";

    /**
     * Hbase计数统计的redis前缀
     *
     */
    public static final String REDIS_KEY_HBASE_COUNT_PREFIX = "HBASE_COUNT_";

    /**
     * 网约车GPS计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_WYC_GPS_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "WYC_GPS_";

    /**
     * 网约车运单数据计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_WYC_SINGLE_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "WYC_SINGLE_";

    /**
     * (两客一危)GPS计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_LKYW_CAR_GPS_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "WX_GPS_";

    /**
     * (危险品WX)GPS计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_WX_CAR_GPS_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "WX_GPS_";

    /**
     * (省际SJ)GPS计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_SJ_CAR_GPS_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "SJ_GPS_";

    /**
     * (旅游LY)GPS计数redis前缀
     */
    public static final String REDIS_KEY_HBASE_LY_CAR_GPS_COUNT_PREFIX = REDIS_KEY_HBASE_COUNT_PREFIX + "LY_GPS_";

    /**
     * MQ发送计数统计的redis前缀
     *
     */
    public static final String REDIS_KEY_MQ_COUNT_PREFIX = "MQ_COUNT_";

    //勤务mq queue
    public static final String REDIS_KEY_MQ_COUNT_QW = REDIS_KEY_MQ_COUNT_PREFIX+"QW_";

    //公用mq
    public static final String REDIS_KEY_MQ_COUNT_PUBLIC = REDIS_KEY_MQ_COUNT_PREFIX+"PUBLIC_";

    //省际客运的违法识别模型 queue 裴工
    public static final String REDIS_KEY_MQ_COUNT_SJKYWF = REDIS_KEY_MQ_COUNT_PREFIX+"SJKYWF_";
}
