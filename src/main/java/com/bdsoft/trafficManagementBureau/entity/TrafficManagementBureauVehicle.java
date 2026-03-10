package com.bdsoft.trafficManagementBureau.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 交管局车违法信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRAFFIC_MANAGEMENT_BUREAU_VEHICLE")
public class TrafficManagementBureauVehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    /**
     * 决定书编号
     */
    @TableField("DECISION_NO")
    private String decisionNo;

    /**
     * 号牌种类
     */
    @TableField("PLATE_TYPE")
    private String plateType;

    /**
     * 号牌号码
     */
    @TableField("PLATE_NO")
    private String plateNo;

    /**
     * 档案编号
     */
    @TableField("ARCHIVES_NO")
    private String archivesNo;

    /**
     * 驾驶员姓名
     */
    @TableField("DRIVER_NAME")
    private String driverName;

    /**
     * 驾驶员驾驶证号
     */
    @TableField("DRIVER_LICENCE_NO")
    private String driverLicenceNo;

    /**
     * 所属单位名称
     */
    @TableField("BELONGS_UNIT_NAME")
    private String belongsUnitName;

    /**
     * 车辆所属行业
     */
    @TableField("VEHICLES_BELONGS_INDUSTRY")
    private String vehiclesBelongsIndustry;

    /**
     * 单位所属区县
     */
    @TableField("UNIT_BELONGE_AREA")
    private String unitBelongeArea;

    /**
     * 交通方式
     */
    @TableField("TRAFFIC_WAY")
    private String trafficWay;

    /**
     * 违法时间
     */
    @TableField("ILLEGAL_TIME")
    private Date illegalTime;

    /**
     * 违法地点
     */
    @TableField("ILLEGAL_LOCATION")
    private String illegalLocation;

    /**
     * 违法行为
     */
    @TableField("ILLEGAL_DESC")
    private String illegalDesc;

    /**
     * 处理状态,0：未缴款或未处理 1：已处理已交款 2：已处理未交款
     */
    @TableField("PROCESSING_STATUS")
    private String processingStatus;

    /**
     * 违法记分数
     */
    @TableField("ILLEGAL_SCORE")
    private String illegalScore;

    /**
     * 数据更新时间
     */
    @TableField("DATA_UPDATE_TIME")
    private Date dataUpdateTime;

    /**
     * 数据更新标志
     */
    @TableField("DATA_UPDATE_MARK")
    private String dataUpdateMark;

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
