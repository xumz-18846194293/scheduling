package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车车辆保险信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_CLBX")
public class TNcpClbx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * UUID
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 保险公司
     */
    @TableField("INSURANCE_COMPANY")
    private String insuranceCompany;

    /**
     * 保险号
     */
    @TableField("INSURANCE_CODE")
    private String insuranceCode;

    /**
     * 保险金额
     */
    @TableField("INSURANCE_AMOUNT")
    private String insuranceAmount;

    /**
     * 保险生效时间
     */
    @TableField("INSURANCE_VALID_DATE")
    private String insuranceValidDate;

    /**
     * 保险到期时间
     */
    @TableField("INSURANCE_END_DATE")
    private String insuranceEndDate;

    /**
     * 车辆车牌号
     */
    @TableField("VEHICLE_LICENSE")
    private String vehicleLicense;

    /**
     * 网约车车辆运输证号
     */
    @TableField("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 数据来源/平台公司名称首字母
     */
    @TableField("DATA_SOURCE")
    private String dataSource;

    /**
     * 接收时间
     */
    @TableField("RECEIVE_TIME")
    private String receiveTime;

    /**
     * 数据中心入库时间
     */
    @TableField("IN_DATA_TIME")
    private String inDataTime;


}
