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
@TableName("PWZHIFA_AD_SCHEDULE_V")
public class PwzhifaAdScheduleV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long schId;

    private Long routeId;

    private Integer beginStop;

    private Integer endStop;

    private String endAddress;

    private Integer sellStyle;

    private Integer schType;

    private Integer priceType;

    private BigDecimal runInterval;

    private String beginDate;

    private String endDate;

    private Integer foreverFlag;

    private String passId;

    private Date drvTime;

    private String waitSpace;

    private Integer runType;

    private Integer runDays;

    private String runWeeks;

    private Integer stopFlag;

    private Integer stowageFlag;

    private Integer stowageStation;

    private Integer stowageInterval;

    private String stowagePassId;

    private String stowageWaitSpace;

    private Integer groupSort;

    private String runDate;

    private Date sAtime;

    private Date sMtime;

    private String runBeginDate;


}
