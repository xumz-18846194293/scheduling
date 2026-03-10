package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;

/**
 * 车辆基础信息表
 */
@Data
@TableName("ARCHIVE_VEH_BASE")
public class ArchiveVehBase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 车牌号
     */
    private String plate;

    /**
     * 行业类别 巡游/网约/货运等
     */
    private String industry;

    /**
     * 关联企业统一信用代码
     */
    @TableField("ENTERPRISE_CODE")
    private String enterpriseCode;

    /**
     * 关联企业名称
     */
    @TableField("ENTERPRISE_NAME")
    private String enterpriseName;

    /**
     * 车牌颜色
     */
    @TableField("PLATE_COLOR")
    private String plateColor;

    /**
     * 车辆颜色
     */
    @TableField("VEH_COLOR")
    private String vehColor;

    /**
     * 车架号
     */
    private String vin;

    /**
     * 车辆类型
     */
    @TableField("VEH_TYPE")
    private String vehType;

    /**
     * 发动机号
     */
    @TableField("ENGINE_CODE")
    private String engineCode;

    /**
     * 车辆状态 运营中/停运/注销等
     */
    @TableField("VEH_STATUS")
    private String vehStatus;

    /**
     * 核载重量，单位吨
     */
    @TableField("CAPACITY_WEIGHT")
    private String capacityWeight;

    /**
     * 核载人数
     */
    @TableField("CAPACITY_PERSONS")
    private String capacityPersons;

    /**
     * 车辆尺寸
     */
    @TableField("VEH_SIZE")
    private String vehSize;

    /**
     * 车辆核定技术等级
     */
    @TableField("TECH_LEVEL")
    private String techLevel;

    /**
     * 年检有效日期
     */
    @TableField("EXPIRATION_DATE")
    private String expirationDate;
}