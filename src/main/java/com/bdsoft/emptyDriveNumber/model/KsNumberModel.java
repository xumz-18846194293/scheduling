package com.bdsoft.emptyDriveNumber.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 空驶订单表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-09
 */
@Getter
@Setter
@ToString
public class KsNumberModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 运单编号
     */
    @Alias("WAYBILL_NO")
    private String waybillNo;

    /**
     * 承运单位
     */
    @Alias("CARRIAGE_UNIT")
    private String carriageUnit;

    /**
     * 承运许可证号
     */
    @Alias("CARRIAGE_LICENCE_NO")
    private String carriageLicenceNo;

    /**
     * 承运单位营业执照注册号
     */
    @Alias("LICENSE")
    private String license;

    /**
     * 始发地详细地址
     */
    @Alias("S_ADDRESS")
    private String sAddress;

    /**
     * 始发地区块代码名称
     */
    @Alias("S_RESPECTIVE_REGION_STR")
    private String sRespectiveRegionStr;

    /**
     * 始发地经纬度
     */
    @Alias("S_LNGLAT")
    private String sLnglat;

    /**
     * 目的地详细地址
     */
    @Alias("R_ADDRESS")
    private String rAddress;

    /**
     * 目的地区块代码名称
     */
    @Alias("R_RESPECTIVE_REGION_STR")
    private String rRespectiveRegionStr;

    /**
     * 目的地经纬度
     */
    @Alias("R_LNGLAT")
    private String rLnglat;

    /**
     * 主车牌号
     */
    @Alias("MAIN_LICENCE")
    private String mainLicence;

    /**
     * 主车牌号颜色
     */
    @Alias("MAIN_LICENCE_COLOR")
    private String mainLicenceColor;

    /**
     * 主车道路运输证号
     */
    @Alias("MAIN_ROAD_LICENCE")
    private String mainRoadLicence;

    /**
     * 挂车车牌号
     */
    @Alias("TRAILER_LICENCE")
    private String trailerLicence;

    /**
     * 挂车车牌号颜色
     */
    @Alias("TRAILER_LICENCE_COLOR")
    private String trailerLicenceColor;

    /**
     * 挂车道路运输证号
     */
    @Alias("TRAILER_ROAD_LICENCE")
    private String trailerRoadLicence;

    /**
     * 驾驶员姓名
     */
    @Alias("DRIVER_NAME")
    private String driverName;

    /**
     * 驾驶员从业资格证
     */
    @Alias("DRIVER_CERTIFICATE")
    private String driverCertificate;

    /**
     * 驾驶员手机号
     */
    @Alias("DRIVER_MOBILE")
    private String driverMobile;

    /**
     * 空驶原因(1维修、2保养、3年检、4接驳、5其它)
     */
    @Alias("EMPTY_CAUSE")
    private String emptyCause;

    /**
     * 运单状态(0未完成、1完成)
     */
    @Alias("WAYBILL_STATE")
    private String waybillState;

    /**
     * 运单创建人名称
     */
    @Alias("CREATOR_NAME")
    private String creatorName;

    /**
     * 运单创建时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 备注
     */
    @Alias("REMARK")
    private String remark;

    /**
     * 完成时间
     */
    @Alias("LAST_UPDATE_TIME")
    private String lastUpdateTime;

    /**
     * 创建时间
     */
    @Alias("CREATE_DATE")
    private Date createDate;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private Date updateDate;


}
