package com.bdsoft.coachCarMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Zhao
 * @create 2022-03-01-18:55
 * 教练车信息
 */
@Getter
@Setter
@ToString
public class Bfaa04DrvnTrainnVehicModel {

    /**
     * 主键ID
     */
    @Alias("ID")
    private String id;

    /**
     * 所属企业
     */
    @Alias("YEHU_ID")
    private String yehuId;

    /**
     * 车辆状态
     */
    @Alias("STATUS")
    private String status;

    /**
     * 是否锁定
     */
    @Alias("IS_LOCKED")
    private String isLocked;

    /**
     * 车辆牌号
     */
    @Alias("PLATE_NO")
    private String plateNo;

    /**
     * 厂牌型号
     */
    @Alias("BRAND_MODEL")
    private String brandModel;

    /**
     * 车辆识别代号
     */
    @Alias("VIN")
    private String vin;

    /**
     * 发动机号或电池编号
     */
    @Alias("ENGINE_NO")
    private String engineNo;

    /**
     * 发票号
     */
    @Alias("CAR_INVOICE_NUM")
    private String carInvoiceNum;

    /**
     * 注册登记日期
     */
    @Alias("CAR_REG_TIME")
    private String carRegTime;

    /**
     * 准教车型
     */
    @Alias("COACHN_VEHICE_TYPE")
    private String coachnVehiceType;

    /**
     * 燃料类型
     */
    @Alias("FUEL_TYPE")
    private String fuelType;

    /**
     * 车载终端设备形式(0:固定式 1:移动式)
     */
    @Alias("GPS_TYPE")
    private String gpsType;

    /**
     * 车载终端品牌型号
     */
    @Alias("GPS_BRAND_MODEL")
    private String gpsBrandModel;

    /**
     * 车辆更新时间
     */
    @Alias("VEHIC_UPDATE_TIME")
    private String vehicUpdateTime;

    /**
     * 退出时间
     */
    @Alias("QUIT_TIME")
    private String quitTime;

    /**
     * 退出形式
     */
    @Alias("QUIT_FORM")
    private String quitForm;

    /**
     * 车辆使用性质(0:小车 1:大车)
     */
    @Alias("USAGE_NATURE")
    private String usageNature;

    /**
     * 指标编号
     */
    @Alias("QUOTA_CODE")
    private String quotaCode;

    /**
     * 更新指标编号状态(0:待入库 1:已入库)
     */
    @Alias("UPDATE_QUOTA_STATUS")
    private String updateQuotaStatus;

    /**
     * 操作时间
     */
    @Alias("EDITED_TIME")
    private String editedTime;

    /**
     * 管理注销时间
     */
    @Alias("CLOSE_BUSSINESS_TIME")
    private String closeBussinessTime;

    /**
     * 管理注销原因
     */
    @Alias("CANCEL_REG_REASON")
    private String cancelRegReason;

    /**
     * 记录创建时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 最后更新时间
     */
    @Alias("UPDATE_TIME")
    private String updateTime;

    /**
     * 号牌类型(教练汽车:jlqc；教练摩托车:jlmtc)
     */
    @Alias("NUMBER_PLATE_TYPE")
    private String numberPlateType;

    @Alias("VERIFYCHECK_OR_UPDATE")
    private String verifycheckOrUpdate;

    /**
     * 创建时间
     */
    @Alias("CREATE_DATE")
    private String createDate;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;
}
