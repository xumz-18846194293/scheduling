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
 * 网约车车辆信息
 * </p>
 *
 * @author 徐明志
 * @since 2023-04-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ONLINE_CAR_HAILING_VEHICLE")
public class OnlineCarHailingVehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 平台ID
     */
    @TableField("BASIC_WYCPLAT_ID")
    private String basicWycplatId;

    /**
     * 序号
     */
    @TableField("SERIAL_NUM")
    private String serialNum;

    /**
     * 车牌号
     */
    @TableField("PLATE_NO")
    private String plateNo;

    /**
     * 运营证编号
     */
    @TableField("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 车辆厂牌
     */
    @TableField("BRAND")
    private String brand;

    /**
     * 车辆型号
     */
    @TableField("VECHILE_MODEL")
    private String vechileModel;

    /**
     * 购车价格（无）
     */
    @TableField("PURCHASE_PRICE")
    private String purchasePrice;

    /**
     * 发动机号
     */
    @TableField("ENGINE_NO")
    private String engineNo;

    /**
     * 车架号
     */
    @TableField("VIN")
    private String vin;

    /**
     * 发动机类型
     */
    @TableField("ENGINE_MODEL")
    private String engineModel;

    /**
     * 喷饰号
     */
    @TableField("PSH")
    private String psh;

    /**
     * 车身颜色
     */
    @TableField("BODY_COLOR")
    private String bodyColor;

    /**
     * 初次运营日期
     */
    @TableField("FIRST_TIME")
    private Date firstTime;

    /**
     * 车辆性质变更日期
     */
    @TableField("REGISTRATION_TIME")
    private Date registrationTime;

    /**
     * 燃料类型
     */
    @TableField("FUEL_TYPE")
    private String fuelType;

    /**
     * 停驶开始时间
     */
    @TableField("TS_START_TIME")
    private Date tsStartTime;

    /**
     * 停驶结束时间
     */
    @TableField("TS_END_TIME")
    private Date tsEndTime;

    /**
     * 停驶原因
     */
    @TableField("TS_REASON")
    private String tsReason;

    /**
     * 退出时间
     */
    @TableField("TC_TIME")
    private Date tcTime;

    /**
     * 退出原因
     */
    @TableField("TC_REASON")
    private String tcReason;

    /**
     * 是否已锁定（0：未锁定，1：已锁定）
     */
    @TableField("IS_LOCKED")
    private String isLocked;

    /**
     * 车辆状态(12:运营  10:待建档  3:报废   4:卖出  5:停驶   7:其他   9:营转非 ;其中报废,卖出,其他,营转非都表示车辆已经退出运营)
     */
    @TableField("CAR_STATUS")
    private String carStatus;

    /**
     * 购车发票号（无
     */
    @TableField("INVOICE_NO")
    private String invoiceNo;

    /**
     * 入网企业名称（无）
     */
    @TableField("NET_YEHU_NAME")
    private String netYehuName;

    /**
     * 复驶时间
     */
    @TableField("FS_TIME")
    private Date fsTime;

    /**
     * 车辆信息备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 营运证件补办次数
     */
    @TableField("CERT_BB_COUNT")
    private String certBbCount;

    /**
     * 证件补办原因
     */
    @TableField("CERT_BB_REASON")
    private String certBbReason;

    /**
     * 行驶证编号
     */
    @TableField("XS_CERT_NO")
    private String xsCertNo;

    /**
     * 行驶里程
     */
    @TableField("XS_DISTANCE")
    private String xsDistance;

    /**
     * 车辆运营证换发标记时间
     */
    @TableField("ZJHF_SIGN_TIME")
    private Date zjhfSignTime;

    /**
     * 是否已换发过证件（与"标年份"相同，则表示已换发过）
     */
    @TableField("IS_HF_YEAR")
    private String isHfYear;

    /**
     * 所对应喷饰号是否有效(1:有效 0:无效)
     */
    @TableField("PSH_IS_VALID")
    private String pshIsValid;

    /**
     * 额外的增加时间
     */
    @TableField("ADDOTHERTIME")
    private Date addothertime;

    /**
     * 额外的编辑时间
     */
    @TableField("EDITOTHERTIME")
    private Date editothertime;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 所属类型  1：个人，2：企业
     */
    @TableField("BELONG_TYPE")
    private String belongType;

    /**
     * 车辆所有者姓名
     */
    @TableField("OWNER_NAME")
    private String ownerName;

    /**
     * 车辆所有人证件类型
     */
    @TableField("ID_TYPE")
    private String idType;

    /**
     * 车辆所有人证件号
     */
    @TableField("ID_CODE")
    private String idCode;

    /**
     * 车辆长度  单位：米
     */
    @TableField("LENGTH")
    private String length;

    /**
     * 车辆宽度  单位：米
     */
    @TableField("WIDTH")
    private String width;

    /**
     * 车辆高度  单位：米
     */
    @TableField("HEIGHT")
    private String height;

    /**
     * 车辆座位数
     */
    @TableField("SEAT_NUM")
    private String seatNum;

    /**
     * 车辆排量 单位：毫升
     */
    @TableField("DISPLACEMENT")
    private String displacement;

    /**
     * 车辆轴距 单位：毫米
     */
    @TableField("WHEEL_BASE")
    private String wheelBase;

    /**
     * GPS类型
     */
    @TableField("GPS_TYPE")
    private String gpsType;

    /**
     * 卫星定位装置型号
     */
    @TableField("GPS_DEVICE_MODEL")
    private String gpsDeviceModel;

    /**
     * 卫星定位服务商名称
     */
    @TableField("GPS_SER_PRO_NAME")
    private String gpsSerProName;

    /**
     * 应急报警装置型号
     */
    @TableField("EMER_ALA_DEV_MODEL")
    private String emerAlaDevModel;

    /**
     * 应急报警装置服务商
     */
    @TableField("EMER_ALA_SER_PRO_NAME")
    private String emerAlaSerProName;

    /**
     * 业户ID
     */
    @TableField("BASIC_YEHU_ID")
    private String basicYehuId;

    /**
     * 车辆对应人
     */
    @TableField("BASIC_WYCSTAFF_CZ_ID")
    private String basicWycstaffCzId;

    /**
     * 所有者证件号码
     */
    @TableField("OWNER_IDEN_NUM")
    private String ownerIdenNum;

    /**
     * 车型
     */
    @TableField("MODEL")
    private String model;

    /**
     * 车辆是否有人
     */
    @TableField("CAR_HAS_PER")
    private String carHasPer;

    /**
     * 电池容量（仅电动车）
     */
    @TableField("BATTERY_CAPACITY")
    private String batteryCapacity;

    /**
     * 续航里程（仅电动车）
     */
    @TableField("ENDURANCE_MILEAGE")
    private String enduranceMileage;

    /**
     * 违法违章记录
     */
    @TableField("ILLEGAL_RECORD")
    private String illegalRecord;

    /**
     * 巡游转网约，记录原巡游车
     */
    @TableField("BASIC_VEHICLECZ_ID")
    private String basicVehicleczId;

    /**
     * 车辆指标类型，0：巡游车，1：网约车
     */
    @TableField("QUOTA_TYPE")
    private String quotaType;

    /**
     * 车辆行驶证登记地址
     */
    @TableField("VEH_DRI_LIC_REG_ADDR")
    private String vehDriLicRegAddr;

    /**
     * 车辆行驶证登记日期
     */
    @TableField("VEH_DRI_LIC_REG_TIME")
    private Date vehDriLicRegTime;

    /**
     * 车辆许可证号
     */
    @TableField("LICENCE")
    private String licence;

    /**
     * 尾气排放标准
     */
    @TableField("CAR_EMI_STA")
    private String carEmiSta;

    /**
     * 车辆品牌
     */
    @TableField("CAR_BRAND")
    private String carBrand;

    /**
     * 排量（L）
     */
    @TableField("DISPLACEMENT_L")
    private String displacementL;

    /**
     * 涡轮增压，无或T（空表示无）
     */
    @TableField("TURBO")
    private String turbo;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;


}
