package com.bdsoft.commissionTransport.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <p>
 * 化危订单设计
 * </p>
 *
 * @author xmz
 * @since 2022-01-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("HAZARDOUS_CHEMICAL_ORDER")
@ToString
public class HazardousChemicalOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 承运人许可证号
     */
    @TableField("CARRIAGE_LICENCE_NO")
    private String carriageLicenceNo;

    /**
     * 承运人联系电话
     */
    @TableField("CARRIAGE_UNIT_PHONE")
    private String carriageUnitPhone;

    /**
     * 主车车牌号码
     */
    @TableField("MAIN_VEHICLE_LICENCE")
    private String mainVehicleLicence;

    /**
     * 主车车牌颜色
     */
    @TableField("MAIN_VEHICLE_LICENCE_COLOR")
    private String mainVehicleLicenceColor;

    /**
     * 主车道路运输证号
     */
    @TableField("MAIN_VEHICLE_ROAD_LICENCE")
    private String mainVehicleRoadLicence;

    /**
     * 挂车车牌号码
     */
    @TableField("TRAILER_LICENCE")
    private String trailerLicence;

    /**
     * 挂车道路运输证号
     */
    @TableField("TRAILER_ROAD_LICENCE")
    private String trailerRoadLicence;

    /**
     * 罐体编号
     */
    @TableField("MAIN_VEHICLE_TANK_NO")
    private String mainVehicleTankNo;

    /**
     * 罐体容积
     */
    @TableField("MAIN_VEHICLE_TANK_CUBAGE")
    private String mainVehicleTankCubage;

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
     * 驾驶员联系电话
     */
    @TableField("DRIVER_PHONE")
    private String driverPhone;

    /**
     * 押运员姓名
     */
    @TableField("ESCORT_NAME")
    private String escortName;

    /**
     * 押运员从业资格证
     */
    @TableField("ESCORT_CERTIFICATE")
    private String escortCertificate;

    /**
     * 押运员联系电话
     */
    @TableField("ESCORT_PHONE")
    private String escortPhone;

    /**
     * 货物信息  JSON字符串
     */
    @TableField("GOODS_INFO_JSON")
    private String goodsInfoJson;

    /**
     * 货物总重
     */
    @TableField("GOODS_TOTAL_WEIGHT")
    private String goodsTotalWeight;

    /**
     * 备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 调度人
     */
    @TableField("SCHEDULING_NAME")
    private String schedulingName;

    /**
     * 调度日期
     */
    @TableField("SCHEDULING_DATE")
    private String schedulingDate;

    /**
     * 运单状态(1已调度、2已确认、3已拒绝、4自检通过、5自检未通过、6已发车、7已到站、8已收车)
     */
    @TableField("WAYBILL_STATUS")
    private String waybillStatus;

    /**
     * 运单状态最后修改时间
     */
    @TableField("WAYBILL_UPDATE_TIME")
    private String waybillUpdateTime;

    /**
     * 删除状态 0、未删除；1已删除
     */
    @TableField("DELETE_STATUS")
    private String deleteStatus;

    /**
     * 数据创建时间
     */
    @TableField("CREATE_TIME")
    private String createTime;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_TIME")
    private String updateTime;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private String createDate;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 运单编号
     */
    @TableField("WAYBILL_NO")
    private String waybillNo;

    /**
     * 托运人名称
     */
    @TableField("CONSIGNOR_NAME")
    private String consignorName;

    @TableField("CONSIGNOR_PHONE")
    private String consignorPhone;

    /**
     * 装货人名称
     */
    @TableField("SHIPPER_NAME")
    private String shipperName;

    @TableField("SHIPPER_PHONE")
    private String shipperPhone;

    /**
     * 收货人名称
     */
    @TableField("CONSIGNEE_NAME")
    private String consigneeName;

    @TableField("CONSIGNEE_PHONE")
    private String consigneePhone;

    /**
     * 起运日期
     */
    @TableField("START_SHIPMENT_DATE")
    private String startShipmentDate;

    /**
     * 起运地所在区县行政区划代码
     */
    @TableField("SHIPPER_REGION")
    private String shipperRegion;

    /**
     * 起运地地址
     */
    @TableField("SHIPPER_REGION_NAME")
    private String shipperRegionName;

    /**
     * 目的地所在区县行政区划代码
     */
    @TableField("CONSIGNEE_REGION")
    private String consigneeRegion;

    /**
     * 目的地地址
     */
    @TableField("CONSIGNEE_REGION_NAME")
    private String consigneeRegionName;

    /**
     * 是否城市配送 1、城市配送 ； 0、其他运输
     */
    @TableField("IS_CITY_DELIVERY")
    private String isCityDelivery;

    /**
     * 承运人单位名称
     */
    @TableField("CARRIAGE_UNIT_NAME")
    private String carriageUnitName;

    /**
     * 入库时间
     */
    @TableField("WAREHOUSING_TIME")
    private Date warehousingTime;


}
