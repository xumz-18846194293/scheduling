package com.bdsoft.commissionTransport.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 化危订单设计
 * </p>
 *
 * @author xmz
 * @since 2022-01-20
 */
@Getter
@Setter
@ToString
public class ImportHazardousChemicalOrder implements Serializable {

    private static final long serialVersionUID = 1L;
    @Alias("ID")
    private String id;

    @Alias("A")
    private String carriageLicenceNo;

    @Alias("B")
    private String carriageUnitPhone;

    @Alias("C")
    private String mainVehicleLicence;

    @Alias("D")
    private String mainVehicleLicenceColor;

    @Alias("E")
    private String mainVehicleRoadLicence;

    @Alias("F")
    private String trailerLicence;

    @Alias("G")
    private String trailerRoadLicence;

    @Alias("H")
    private String mainVehicleTankNo;

    @Alias("I")
    private String mainVehicleTankCubage;

    @Alias("J")
    private String driverName;

    @Alias("K")
    private String driverCertificate;

    @Alias("L")
    private String driverPhone;

    @Alias("M")
    private String escortName;

    @Alias("N")
    private String escortCertificate;

    @Alias("O")
    private String escortPhone;

    @Alias("Q")
    private String goodsTotalWeight;

    @Alias("R")
    private String remark;

    @Alias("S")
    private String schedulingName;

    @Alias("T")
    private String schedulingDate;

    @Alias("U")
    private String waybillStatus;

    @Alias("V")
    private String waybillUpdateTime;

    @Alias("W")
    private String deleteStatus;

    @Alias("X")
    private String createTime;

    @Alias("Y")
    private String updateTime;

    @Alias("BB")
    private String waybillNo;

    @Alias("CC")
    private String consignorName;

    @Alias("DD")
    private String consignorPhone;

    @Alias("EE")
    private String shipperName;

    @Alias("FF")
    private String shipperPhone;

    @Alias("GG")
    private String consigneeName;

    @Alias("HH")
    private String consigneePhone;

    @Alias("II")
    private String startShipmentDate;

    @Alias("JJ")
    private String shipperRegion;

    @Alias("KK")
    private String shipperRegionName;

    @Alias("LL")
    private String consigneeRegion;

    @Alias("MM")
    private String consigneeRegionName;

    @Alias("NN")
    private String isCityDelivery;

    @Alias("OO")
    private String carriageUnitName;

    @Alias("UPDATE_DATE")
    private String updateDate;

    @Alias("CREATE_DATE")
    private String createDate;


}
