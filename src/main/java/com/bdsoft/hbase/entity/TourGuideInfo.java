package com.bdsoft.hbase.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 旅游车
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName TourGuideInfo.java
 * @createTime 2023年06月09日 16:21:00
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_TOUR_GUIDE_INFO_LV")
public class TourGuideInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * uuid
     */
    @TableId("ID")
    private String id;

    /**
     * 车牌号
     */
    @TableField("CLHM")
    private String clhm;
}
