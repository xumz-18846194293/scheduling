package com.bdsoft.hbTicketingData.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("PWZHIFA_AD_PRINT_BILL_V")
public class PwzhifaAdPrintBillV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long billId;

    private String billCode;

    private Long planId;

    private Long schId;

    private Long schType;

    private Long routeId;

    private Long beginStop;

    private Long endStop;

    private Date beginDate;

    private Date beginTime;

    private Long secondFlag;

    private Long parentPlanId;

    private Long mergePlanId;

    private String realBusLicense;

    private String billBusLicense;

    private Long seatNum;

    private Long carrierId;

    private Long busType;

    private String passId;

    private String passNo;

    private Long uncheckNum;

    private Long checkNum;

    private BigDecimal ticketPrice;

    private BigDecimal billPrice;

    private BigDecimal staticFee;

    private BigDecimal centerFee;

    private Long childNum;

    private Long billFlag;

    private Date billTime;

    private Date printTime;

    private Long printNum;

    private String sUser;

    private Date sAtime;

    private Date sMtime;

    private BigDecimal luggageCost;

    private BigDecimal luggageManualCost;

    private BigDecimal luggageInsuranceCost;

    private BigDecimal stationFee;

    private Long luggageNum;

    private Long payPreId;

    private Long addFlag;


}
