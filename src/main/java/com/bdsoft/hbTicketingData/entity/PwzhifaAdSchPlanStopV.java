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
@TableName("PWZHIFA_AD_SCH_PLAN_STOP_V")
public class PwzhifaAdSchPlanStopV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long routeId;

    private Long planId;

    private Long schId;

    private Integer schType;

    private Integer addFlag;

    private Date beginDate;

    private Date beginTime;

    private Integer beginStop;

    private Integer endStop;

    private Integer saleFlag;

    private Integer specialFlag;

    private Integer mile;

    private BigDecimal runInterval;

    private Integer busType;

    private Integer seatType;

    private BigDecimal price;

    private BigDecimal halfPrice;

    private String busLicense;

    private String passId;

    private Long carrierId;

    private Date sellableDate;

    private Integer stopFlag;

    private BigDecimal upperLimitPrice;

    private Integer schStop;

    private Integer departureStop;

    private Integer discardNum;

    private Integer sellStyle;

    private Integer busRegFlag;

    private Integer lateFlag;

    private Long stopProvId;


}
