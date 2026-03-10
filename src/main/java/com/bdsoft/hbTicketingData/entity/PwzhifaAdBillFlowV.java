package com.bdsoft.hbTicketingData.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigInteger;
import java.util.Date;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 *
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PWZHIFA_AD_BILL_FLOW_V")
public class PwzhifaAdBillFlowV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long planId;

    private Long schId;

    private Date beginDate;

    private Integer beginYear;

    private Integer beginMonth;

    private Long regionId;

    private Long provinceId;

    private Integer beginStop;

    private Long carrierId;

    private Long routeId;

    private Integer routeEight;

    private String realBusLicense;

    private Integer busRegFlag;

    private Integer printBillFlag;

    private Integer leftNum;

    private Integer saledNum;

    private Integer checkNum;

    private Integer uncheckNum;

    private Integer backNum;

    private Integer seatNum;

    private BigDecimal stationFee;

    private Integer mile;

    private Integer passengerMile;

    private Integer seatMile;

    private BigDecimal salePrice;

    private BigDecimal busPrice;

    private BigDecimal billPrice;

    private BigDecimal turnoverVolume;

    private BigDecimal realLoadRate;

    private BigDecimal usageRate;

    private Integer secondFlag;

    private Long billCityId;


}
