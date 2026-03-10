package com.bdsoft.trafficManagementBureau.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 交管局车违法信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-10
 */
@Data
public class TrafficManagementBureauVehicleModel implements Serializable {


    @Alias("ID")
    private String id;

    /**
     * 决定书编号
     */
    @Alias("DECISION_NO")
    private String decisionNo;

    /**
     * 号牌种类
     */
    @Alias("PLATE_TYPE")
    private String plateType;

    /**
     * 号牌号码
     */
    @Alias("PLATE_NO")
    private String plateNo;

    /**
     * 档案编号
     */
    @Alias("ARCHIVES_NO")
    private String archivesNo;

    /**
     * 驾驶员姓名
     */
    @Alias("DRIVER_NAME")
    private String driverName;

    /**
     * 驾驶员驾驶证号
     */
    @Alias("DRIVER_LICENCE_NO")
    private String driverLicenceNo;

    /**
     * 所属单位名称
     */
    @Alias("BELONGS_UNIT_NAME")
    private String belongsUnitName;

    /**
     * 车辆所属行业
     */
    @Alias("VEHICLES_BELONGS_INDUSTRY")
    private String vehiclesBelongsIndustry;

    /**
     * 单位所属区县
     */
    @Alias("UNIT_BELONGE_AREA")
    private String unitBelongeArea;

    /**
     * 交通方式
     */
    @Alias("TRAFFIC_WAY")
    private String trafficWay;

    /**
     * 违法时间
     */
    @Alias("ILLEGAL_TIME")
    private String illegalTime;

    /**
     * 违法地点
     */
    @Alias("ILLEGAL_LOCATION")
    private String illegalLocation;

    /**
     * 违法行为
     */
    @Alias("ILLEGAL_DESC")
    private String illegalDesc;

    /**
     * 处理状态,0：未缴款或未处理 1：已处理已交款 2：已处理未交款
     */
    @Alias("PROCESSING_STATUS")
    private String processingStatus;

    /**
     * 违法记分数
     */
    @Alias("ILLEGAL_SCORE")
    private String illegalScore;

    /**
     * 数据更新时间
     */
    @Alias("DATA_UPDATE_TIME")
    private String dataUpdateTime;

    /**
     * 数据更新标志
     */
    @Alias("DATA_UPDATE_MARK")
    private String dataUpdateMark;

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
