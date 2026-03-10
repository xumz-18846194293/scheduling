package com.bdsoft.foreignPortPassengerCar.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 外埠进京客车基础信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("FOREIGN_PORT_PASSENGER_CAR")
public class ForeignPortPassengerCar implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * UUID
     */
    @TableId("UUID")
    private String uuid;
    /**
     * 道路运输证号
     */
    @TableField("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 客位数
     */
    @TableField("APPROVED_SEATS")
    private String approvedSeats;

    /**
     * 联系方式
     */
    @TableField("MANAGER_PHONE")
    private String managerPhone;

    /**
     * 企业名称
     */
    @TableField("COM_NAME")
    private String comName;

    /**
     * 企业法人代表
     */
    @TableField("LEGAL")
    private String legal;

    /**
     * 总质量
     */
    @TableField("TOTAL_WEIGHT")
    private String totalWeight;

    /**
     * 企业所属地区
     */
    @TableField("ADDRESS")
    private String address;

    /**
     * 车牌号
     */
    @TableField("PLATE_NO")
    private String plateNo;

    /**
     * 车牌颜色
     */
    @TableField("PLATE_COLOR")
    private String plateColor;

    /**
     * 企业经营许可证号
     */
    @TableField("LICENCE")
    private String licence;


}
