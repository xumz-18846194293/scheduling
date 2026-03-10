package com.bdsoft.onlineCarHailing.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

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
public class OnlineCarRecordFilingInformationModel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 身份证号
     */
    private String driverIdCode;

    /**
     * 姓名
     */
    private String driverName;

    /**
     * 驾驶证照片正面（base64字符串，jpg/jpeg/png格式）
     */
    private String driverLicenseFront;

    /**
     * 驾驶证照片副页（纸质驾驶证需上传，电子驾驶证不上传；base64字符串，jpg/jpeg/png格式）
     */
    private String driverLicenseAttach;

    /**
     * 准驾车型（多个车型用逗号分隔）
     */
    private String quasiDriving;

    /**
     * 联系电话（11位手机号）
     */
    private String phone;

    /**
     * 车牌号（7位普通车牌/8位新能源车牌，大写字母，无空格）
     */
    private String vehicleLicense;

    /**
     * 车辆所有人（与12123一致）
     */
    private String owner;

    /**
     * 燃料类型（汽油/纯电动/混动）
     */
    private String fuelType;

    /**
     * 车身颜色（如：黑色/白色/红色/蓝色等）
     */
    private String vehicleColor;

    /**
     * 车辆识别代码（车架号，唯一）
     */
    private String vin;

    /**
     * 发动机号
     */
    private String engineNumber;

    /**
     * 初次注册登记日期（YYYY-MM-DD）
     */
    private Date firstRegistrationDate;

    /**
     * 轴距（如：2800mm）
     */
    private String wheelbase;

    /**
     * 电子行驶证（12123下载，base64字符串，jpg/jpeg/png格式）
     */
    private String drivingLicensePhoto;

    /**
     * 三方联审结果
     */
    private Integer thirdPartyReviewResult;

    /**
     * 协会结果
     */
    private Integer associationResult;

    /**
     * 交管人员结果
     */
    private Integer trafficPolicePersonResult;

    /**
     * 交管车辆结果
     */
    private Integer trafficPoliceVehicleResult;

    /**
     * 备案时间
     */
    private String recordFilingTime;

    /**
     * 平台名称
     */
    private String platformName;

    /**
     * 运营状态（如：正常/停运/注销等）
     */
    private String operationStatus;

    /**
     * 测评结果
     */
    private Integer evaluationResult;


}
