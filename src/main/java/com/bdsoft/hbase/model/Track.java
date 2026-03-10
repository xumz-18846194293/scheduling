package com.bdsoft.hbase.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 描述
 *  行业轨迹信息查询 轨迹查询实体类
 * @author lyc
 * @version 1.0
 * @date 2022/04/14 14:47:57
 */
@Data
public class Track {

    //车牌号
    private String cph;
    //车辆型号
    private String clxh;
    //所属公司
    private String ssgs;
    //车身颜色
    private String csys;
    //联系人
    private String lxr;
    //电话
    private String dh;
    //立户号
    private String lhh;

    //订单编号
    private List<String> orderList;
    //坐标
    private List<Map<String,String>> coordList;

}
