package com.bdsoft.emptyDriveNumber.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 空驶订单表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("KS_NUMBER")
public class KsNumber implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 数据主键
     */
    @TableId("ID")
    private String id;

    /**
     * 运单编号
     */
    @TableField("WAYBILL_NO")
    private String waybillNo;

    /**
     * 承运单位
     */
    @TableField("CARRIAGE_UNIT")
    private String carriageUnit;

    /**
     * 承运许可证号
     */
    @TableField("CARRIAGE_LICENCE_NO")
    private String carriageLicenceNo;

    /**
     * 承运单位营业执照注册号
     */
    @TableField("LICENSE")
    private String license;

    /**
     * 始发地详细地址
     */
    @TableField("S_ADDRESS")
    private String sAddress;

    /**
     * 始发地区块代码名称
     */
    @TableField("S_RESPECTIVE_REGION_STR")
    private String sRespectiveRegionStr;

    /**
     * 始发地经纬度
     */
    @TableField("S_LNGLAT")
    private String sLnglat;

    /**
     * 目的地详细地址
     */
    @TableField("R_ADDRESS")
    private String rAddress;

    /**
     * 目的地区块代码名称
     */
    @TableField("R_RESPECTIVE_REGION_STR")
    private String rRespectiveRegionStr;

    /**
     * 目的地经纬度
     */
    @TableField("R_LNGLAT")
    private String rLnglat;

    /**
     * 主车牌号
     */
    @TableField("MAIN_LICENCE")
    private String mainLicence;

    /**
     * 主车牌号颜色
     */
    @TableField("MAIN_LICENCE_COLOR")
    private String mainLicenceColor;

    /**
     * 主车道路运输证号
     */
    @TableField("MAIN_ROAD_LICENCE")
    private String mainRoadLicence;

    /**
     * 挂车车牌号
     */
    @TableField("TRAILER_LICENCE")
    private String trailerLicence;

    /**
     * 挂车车牌号颜色
     */
    @TableField("TRAILER_LICENCE_COLOR")
    private String trailerLicenceColor;

    /**
     * 挂车道路运输证号
     */
    @TableField("TRAILER_ROAD_LICENCE")
    private String trailerRoadLicence;

    /**
     * 驾驶员姓名
     */
    @TableField("DRIVER_NAME")
    private String driverName;

    /**
     * 驾驶员从业资格证
     */
    @TableField("DRIVER_CERTIFICATE")
    private String driverCertificate;

    /**
     * 驾驶员手机号
     */
    @TableField("DRIVER_MOBILE")
    private String driverMobile;

    /**
     * 空驶原因(1维修、2保养、3年检、4接驳、5其它)
     */
    @TableField("EMPTY_CAUSE")
    private String emptyCause;

    /**
     * 运单状态(0未完成、1完成)
     */
    @TableField("WAYBILL_STATE")
    private String waybillState;

    /**
     * 运单创建人名称
     */
    @TableField("CREATOR_NAME")
    private String creatorName;

    /**
     * 运单创建时间
     */
    @TableField("CREATE_TIME")
    private String createTime;

    /**
     * 备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 完成时间
     */
    @TableField("LAST_UPDATE_TIME")
    private String lastUpdateTime;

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
