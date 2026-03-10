package com.bdsoft.hbase.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 描述
 *行业轨迹信息查询 定位查询实体类
 * @author lyc
 * @version 1.0
 * @date 2022/04/14 16:31:02
 */
@Data
public class Coord {
    //车牌号
    private String cph;
    //车辆型号
    private String clxh;
    //所属公司
    private String ssgs;
    //车身颜色
    private String csys;
    //状态
    private String zt;
    //车速
    private String cs;
    //方位
    private String fw;
    //最后回传时间
    private String zhhcsj;
    //坐标
    private List<Map<String,String>> coordList;

}
