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
@TableName("PWZHIFA_AD_SCH_PLAN_V")
public class PwzhifaAdSchPlanV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long planId;

    private Long schId;

    private Long routeId;

    private Integer beginStop;

    private Integer endStop;

    private String endAddress;

    private Date beginDate;

    private Date beginTime;

    private Integer secondFlag;

    private Long parentPlanId;

    private Long mergePlanId;

    private String passId;

    private Integer sellStyle;

    private Date busRegTime;

    private String busRegUser;

    private Date printBillTime;

    private BigDecimal runInterval;

    private String waitSpace;

    private String priceGroup;

    private Date checkTime;

    private Integer busType;

    private Integer priceType;

    private Long carrierId;

    private Integer schType;

    private Integer schIdRefer;

    private Integer addFlag;

    private Integer stopFlag;

    private String stopReason;

    private String stopDesc;

    private Integer lateFlag;

    private String lateReason;

    private Integer mile;

    private String busLicense;

    private String realBusLicense;

    private Integer busOutside;

    private Integer seatRange;

    private Integer seatType;

    private Integer seatNum;

    private Integer leftNum;

    private Integer disableNum;

    private Integer reserveNum;

    private Integer saledNum;

    private Integer childNum;

    private Integer lockNum;

    private String seatInfo;

    private Integer releaseFlag;

    private Date sAtime;

    private Date sMtime;

    private Date sellableDate;

    private Integer backNum;

    private Integer busRegFlag;

    private Integer secondSaledNum;

    private Integer checkFlag;

    private Integer checkNum;

    private Integer printBillFlag;

    private String endStopPrice;

    private Long priceId;

    private Long stopProvId;

    private Integer discardNum;

    private Integer closeFlag;

    private String closeReason;

    private String closeDesc;

    private Integer luggageNum;

    private BigDecimal luggageCost;

    private BigDecimal luggageManualCost;

    private BigDecimal luggageInsuranceCost;

    private Date luggageRecordTime;

    private Integer luggageRecordUser;

    private Integer busRegSource;

    private Integer createFlag;

    private String billBusLicense;


}
