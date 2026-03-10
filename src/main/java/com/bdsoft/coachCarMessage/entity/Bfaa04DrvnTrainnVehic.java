package com.bdsoft.coachCarMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教练车信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BFAA04_DRVN_TRAINN_VEHIC")
public class Bfaa04DrvnTrainnVehic implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 所属企业
     */
    @TableField("YEHU_ID")
    private String yehuId;

    /**
     * 车辆状态
     */
    @TableField("STATUS")
    private String status;

    /**
     * 是否锁定
     */
    @TableField("IS_LOCKED")
    private String isLocked;

    /**
     * 车辆牌号
     */
    @TableField("PLATE_NO")
    private String plateNo;

    /**
     * 厂牌型号
     */
    @TableField("BRAND_MODEL")
    private String brandModel;

    /**
     * 车辆识别代号
     */
    @TableField("VIN")
    private String vin;

    /**
     * 发动机号或电池编号
     */
    @TableField("ENGINE_NO")
    private String engineNo;

    /**
     * 发票号
     */
    @TableField("CAR_INVOICE_NUM")
    private String carInvoiceNum;

    /**
     * 注册登记日期
     */
    @TableField("CAR_REG_TIME")
    private Date carRegTime;

    /**
     * 准教车型
     */
    @TableField("COACHN_VEHICE_TYPE")
    private String coachnVehiceType;

    /**
     * 燃料类型
     */
    @TableField("FUEL_TYPE")
    private String fuelType;

    /**
     * 车载终端设备形式(0:固定式 1:移动式)
     */
    @TableField("GPS_TYPE")
    private String gpsType;

    /**
     * 车载终端品牌型号
     */
    @TableField("GPS_BRAND_MODEL")
    private String gpsBrandModel;

    /**
     * 车辆更新时间
     */
    @TableField("VEHIC_UPDATE_TIME")
    private Date vehicUpdateTime;

    /**
     * 退出时间
     */
    @TableField("QUIT_TIME")
    private Date quitTime;

    /**
     * 退出形式
     */
    @TableField("QUIT_FORM")
    private String quitForm;

    /**
     * 车辆使用性质(0:小车 1:大车)
     */
    @TableField("USAGE_NATURE")
    private String usageNature;

    /**
     * 指标编号
     */
    @TableField("QUOTA_CODE")
    private String quotaCode;

    /**
     * 更新指标编号状态(0:待入库 1:已入库)
     */
    @TableField("UPDATE_QUOTA_STATUS")
    private String updateQuotaStatus;

    /**
     * 操作时间
     */
    @TableField("EDITED_TIME")
    private Date editedTime;

    /**
     * 管理注销时间
     */
    @TableField("CLOSE_BUSSINESS_TIME")
    private Date closeBussinessTime;

    /**
     * 管理注销原因
     */
    @TableField("CANCEL_REG_REASON")
    private String cancelRegReason;

    /**
     * 记录创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 最后更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 号牌类型(教练汽车:jlqc；教练摩托车:jlmtc)
     */
    @TableField("NUMBER_PLATE_TYPE")
    private String numberPlateType;

    @TableField("VERIFYCHECK_OR_UPDATE")
    private String verifycheckOrUpdate;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;


}
