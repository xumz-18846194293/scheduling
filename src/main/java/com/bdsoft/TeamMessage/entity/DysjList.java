package com.bdsoft.TeamMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 旅游电子行程单 导游司机表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("DYSJ_LIST")
public class DysjList implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @TableId("ID")
    private String id;

    /**
     * 团队编号
     */
    @TableField("MID")
    private String mid;

    /**
     * 导游姓名
     */
    @TableField("DYXM")
    private String dyxm;

    /**
     * 导游证号
     */
    @TableField("DYZH")
    private String dyzh;

    /**
     * 导游电话
     */
    @TableField("DY_TEL")
    private String dyTel;

    /**
     * 汽车公司名称
     */
    @TableField("CLGS")
    private String clgs;

    @TableField("CLXH")
    private String clxh;

    /**
     * 车辆号码
     */
    @TableField("CLHM")
    private String clhm;

    @TableField("CLBX")
    private String clbx;

    /**
     * 司机姓名
     */
    @TableField("SJXM")
    private String sjxm;

    /**
     * 司机从业资格证号
     */
    @TableField("JSZH")
    private String jszh;

    /**
     * 司机电话
     */
    @TableField("SJ_TEL")
    private String sjTel;

    @TableField("CLGS_STATE")
    private String clgsState;


}
