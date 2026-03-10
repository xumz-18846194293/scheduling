package com.bdsoft.onlineCarHailing.model;

import cn.hutool.core.annotation.Alias;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 网约车车辆信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-07
 */
@Data
public class OnlineCarHailingVehicleModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 平台ID
     */
    @Alias("BASIC_WYCPLAT_ID")
    private String basicWycplatId;

    /**
     * 序号
     */
    @Alias("SERIAL_NUM")
    private String serialNum;

    /**
     * 车牌号
     */
    @Alias("PLATE_NO")
    private String plateNo;

    /**
     * 运营证编号
     */
    @Alias("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 车辆厂牌
     */
    @Alias("BRAND")
    private String brand;

    /**
     * 车辆型号
     */
    @Alias("VECHILE_MODEL")
    private String vechileModel;

    /**
     * 购车价格（无）
     */
    @Alias("PURCHASE_PRICE")
    private String purchasePrice;

    /**
     * 发动机号
     */
    @Alias("ENGINE_NO")
    private String engineNo;

    /**
     * 车架号
     */
    @Alias("VIN")
    private String vin;

    /**
     * 发动机类型
     */
    @Alias("ENGINE_MODEL")
    private String engineModel;

    /**
     * 喷饰号
     */
    @Alias("PSH")
    private String psh;

    /**
     * 车身颜色
     */
    @Alias("BODY_COLOR")
    private String bodyColor;

    /**
     * 初次运营日期
     */
    @Alias("FIRST_TIME")
    private String firstTime;

    /**
     * 车辆性质变更日期
     */
    @Alias("REGISTRATION_TIME")
    private String registrationTime;

    /**
     * 燃料类型
     */
    @Alias("FUEL_TYPE")
    private String fuelType;

    /**
     * 停驶开始时间
     */
    @Alias("TS_START_TIME")
    private String tsStartTime;

    /**
     * 停驶结束时间
     */
    @Alias("TS_END_TIME")
    private String tsEndTime;

    /**
     * 停驶原因
     */
    @Alias("TS_REASON")
    private String tsReason;

    /**
     * 退出时间
     */
    @Alias("TC_TIME")
    private String tcTime;

    /**
     * 退出原因
     */
    @Alias("TC_REASON")
    private String tcReason;

    /**
     * 是否已锁定（0：未锁定，1：已锁定）
     */
    @Alias("IS_LOCKED")
    private String isLocked;

    /**
     * 车辆状态(12:运营  10:待建档  3:报废   4:卖出  5:停驶   7:其他   9:营转非 ;其中报废,卖出,其他,营转非都表示车辆已经退出运营)
     */
    @Alias("CAR_STATUS")
    private String carStatus;

    /**
     * 购车发票号（无
     */
    @Alias("INVOICE_NO")
    private String invoiceNo;

    /**
     * 入网企业名称（无）
     */
    @Alias("NET_YEHU_NAME")
    private String netYehuName;

    /**
     * 复驶时间
     */
    @Alias("FS_TIME")
    private String fsTime;

    /**
     * 车辆信息备注
     */
    @Alias("REMARK")
    private String remark;

    /**
     * 营运证件补办次数
     */
    @Alias("CERT_BB_COUNT")
    private String certBbCount;

    /**
     * 证件补办原因
     */
    @Alias("CERT_BB_REASON")
    private String certBbReason;

    /**
     * 行驶证编号
     */
    @Alias("XS_CERT_NO")
    private String xsCertNo;

    /**
     * 行驶里程
     */
    @Alias("XS_DISTANCE")
    private String xsDistance;

    /**
     * 车辆运营证换发标记时间
     */
    @Alias("ZJHF_SIGN_TIME")
    private String zjhfSignTime;

    /**
     * 是否已换发过证件（与"标年份"相同，则表示已换发过）
     */
    @Alias("IS_HF_YEAR")
    private String isHfYear;

    /**
     * 所对应喷饰号是否有效(1:有效 0:无效)
     */
    @Alias("PSH_IS_VALID")
    private String pshIsValid;

    /**
     * 额外的增加时间
     */
    @Alias("ADDOTHERTIME")
    private String addothertime;

    /**
     * 额外的编辑时间
     */
    @Alias("EDITOTHERTIME")
    private String editothertime;

    /**
     * 创建时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 更新时间
     */
    @Alias("UPDATE_TIME")
    private String updateTime;

    /**
     * 所属类型  1：个人，2：企业
     */
    @Alias("BELONG_TYPE")
    private String belongType;

    /**
     * 车辆所有者姓名
     */
    @Alias("OWNER_NAME")
    private String ownerName;

    /**
     * 车辆所有人证件类型
     */
    @Alias("ID_TYPE")
    private String idType;

    /**
     * 车辆所有人证件号
     */
    @Alias("ID_CODE")
    private String idCode;

    /**
     * 车辆长度  单位：米
     */
    @Alias("LENGTH")
    private String length;

    /**
     * 车辆宽度  单位：米
     */
    @Alias("WIDTH")
    private String width;

    /**
     * 车辆高度  单位：米
     */
    @Alias("HEIGHT")
    private String height;

    /**
     * 车辆座位数
     */
    @Alias("SEAT_NUM")
    private String seatNum;

    /**
     * 车辆排量 单位：毫升
     */
    @Alias("DISPLACEMENT")
    private String displacement;

    /**
     * 车辆轴距 单位：毫米
     */
    @Alias("WHEEL_BASE")
    private String wheelBase;

    /**
     * GPS类型
     */
    @Alias("GPS_TYPE")
    private String gpsType;

    /**
     * 卫星定位装置型号
     */
    @Alias("GPS_DEVICE_MODEL")
    private String gpsDeviceModel;

    /**
     * 卫星定位服务商名称
     */
    @Alias("GPS_SER_PRO_NAME")
    private String gpsSerProName;

    /**
     * 应急报警装置型号
     */
    @Alias("EMER_ALA_DEV_MODEL")
    private String emerAlaDevModel;

    /**
     * 应急报警装置服务商
     */
    @Alias("EMER_ALA_SER_PRO_NAME")
    private String emerAlaSerProName;

    /**
     * 业户ID
     */
    @Alias("BASIC_YEHU_ID")
    private String basicYehuId;

    /**
     * 车辆对应人
     */
    @Alias("BASIC_WYCSTAFF_CZ_ID")
    private String basicWycstaffCzId;

    /**
     * 所有者证件号码
     */
    @Alias("OWNER_IDEN_NUM")
    private String ownerIdenNum;

    /**
     * 车型
     */
    @Alias("MODEL")
    private String model;

    /**
     * 车辆是否有人
     */
    @Alias("CAR_HAS_PER")
    private String carHasPer;

    /**
     * 电池容量（仅电动车）
     */
    @Alias("BATTERY_CAPACITY")
    private String batteryCapacity;

    /**
     * 续航里程（仅电动车）
     */
    @Alias("ENDURANCE_MILEAGE")
    private String enduranceMileage;

    /**
     * 违法违章记录
     */
    @Alias("ILLEGAL_RECORD")
    private String illegalRecord;

    /**
     * 巡游转网约，记录原巡游车
     */
    @Alias("BASIC_VEHICLECZ_ID")
    private String basicVehicleczId;

    /**
     * 车辆指标类型，0：巡游车，1：网约车
     */
    @Alias("QUOTA_TYPE")
    private String quotaType;

    /**
     * 车辆行驶证登记地址
     */
    @Alias("VEH_DRI_LIC_REG_ADDR")
    private String vehDriLicRegAddr;

    /**
     * 车辆行驶证登记日期
     */
    @Alias("VEH_DRI_LIC_REG_TIME")
    private String vehDriLicRegTime;

    /**
     * 车辆许可证号
     */
    @Alias("LICENCE")
    private String licence;

    /**
     * 尾气排放标准
     */
    @Alias("CAR_EMI_STA")
    private String carEmiSta;

    /**
     * 车辆品牌
     */
    @Alias("CAR_BRAND")
    private String carBrand;

    /**
     * 排量（L）
     */
    @Alias("DISPLACEMENT_L")
    private String displacementL;

    /**
     * 涡轮增压，无或T（空表示无）
     */
    @Alias("TURBO")
    private String turbo;

    @Alias("CREATE_DATE")
    private String createDate;

    @Alias("UPDATE_DATE")
    private String updateDate;

}
