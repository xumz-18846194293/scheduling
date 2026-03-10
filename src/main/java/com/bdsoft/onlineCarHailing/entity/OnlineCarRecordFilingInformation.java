package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车人车备案信息表
 * </p>
 *
 * @author 徐明志
 * @since 2026-01-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ONLINE_CAR_RECORD_FILING_INFORMATION")
public class OnlineCarRecordFilingInformation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID（UUID）
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 身份证号
     */
    @TableField("DRIVER_ID_CODE")
    private String driverIdCode;

    /**
     * 姓名
     */
    @TableField("DRIVER_NAME")
    private String driverName;

    /**
     * 驾驶证照片正面（base64字符串，jpg/jpeg/png格式）
     */
    @TableField("DRIVER_LICENSE_FRONT")
    private String driverLicenseFront;

    /**
     * 驾驶证照片副页（纸质驾驶证需上传，电子驾驶证不上传；base64字符串，jpg/jpeg/png格式）
     */
    @TableField("DRIVER_LICENSE_ATTACH")
    private String driverLicenseAttach;

    /**
     * 准驾车型（多个车型用逗号分隔）
     */
    @TableField("QUASI_DRIVING")
    private String quasiDriving;

    /**
     * 联系电话（11位手机号）
     */
    @TableField("PHONE")
    private String phone;

    /**
     * 车牌号（7位普通车牌/8位新能源车牌，大写字母，无空格）
     */
    @TableField("VEHICLE_LICENSE")
    private String vehicleLicense;

    /**
     * 车辆所有人（与12123一致）
     */
    @TableField("OWNER")
    private String owner;

    /**
     * 燃料类型（汽油/纯电动/混动）
     */
    @TableField("FUEL_TYPE")
    private String fuelType;

    /**
     * 车身颜色（如：黑色/白色/红色/蓝色等）
     */
    @TableField("VEHICLE_COLOR")
    private String vehicleColor;

    /**
     * 车辆识别代码（车架号，唯一）
     */
    @TableField("VIN")
    private String vin;

    /**
     * 发动机号
     */
    @TableField("ENGINE_NUMBER")
    private String engineNumber;

    /**
     * 初次注册登记日期（YYYY-MM-DD）
     */
    @TableField("FIRST_REGISTRATION_DATE")
    private Date firstRegistrationDate;

    /**
     * 轴距（如：2800mm）
     */
    @TableField("WHEELBASE")
    private String wheelbase;

    /**
     * 电子行驶证（12123下载，base64字符串，jpg/jpeg/png格式）
     */
    @TableField("DRIVING_LICENSE_PHOTO")
    private String drivingLicensePhoto;

    /**
     * 三方联审结果
     */
    @TableField("THIRD_PARTY_REVIEW_RESULT")
    private Integer thirdPartyReviewResult;

    /**
     * 协会结果
     */
    @TableField("ASSOCIATION_RESULT")
    private Integer associationResult;

    /**
     * 交管人员结果
     */
    @TableField("TRAFFIC_POLICE_PERSON_RESULT")
    private Integer trafficPolicePersonResult;

    /**
     * 交管车辆结果
     */
    @TableField("TRAFFIC_POLICE_VEHICLE_RESULT")
    private Integer trafficPoliceVehicleResult;

    /**
     * 备案时间
     */
    @TableField("RECORD_FILING_TIME")
    private Date recordFilingTime;

    /**
     * 平台名称
     */
    @TableField("PLATFORM_NAME")
    private String platformName;

    /**
     * 运营状态（如：正常/停运/注销等）
     */
    @TableField("OPERATION_STATUS")
    private String operationStatus;

    /**
     * 测评结果
     */
    @TableField("EVALUATION_RESULT")
    private Integer evaluationResult;

    /**
     * 到期时间
     */
    @TableField("EXPIRATION_TIME")
    private Date expirationTime;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 是否到期（0：未到期，1：已到期）
     */
    @TableField("IS_EXPIRED")
    private Integer isExpired;


}
