package com.bdsoft.httpapi.model;

import lombok.Data;

/**
 * 网约车GPS范围查询参数接受对象.
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName WycGpsParamModel.java
 * @createTime 2022年06月30日 15:25:00
 */
@Data
public class WycGpsParamModel {

    /**
     * 经度
     */
    private Double lon;

    /**
     * 纬度
     */
    private Double lat;

    /**
     * 搜索半径（单位：米）
     */
    private Integer radius;
}
