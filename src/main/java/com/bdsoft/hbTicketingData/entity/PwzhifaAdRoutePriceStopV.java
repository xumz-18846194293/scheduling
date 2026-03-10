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
@TableName("PWZHIFA_AD_ROUTE_PRICE_STOP_V")
public class PwzhifaAdRoutePriceStopV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long routePriceId;

    private Long routeId;

    private Long beginStop;

    private Long endStop;

    private Long priceType;

    private Long schType;

    private Long busType;

    private Long seatType;

    private Long mile;

    private BigDecimal stationPrice;

    private BigDecimal basePrice;

    private BigDecimal price;

    private BigDecimal halfPrice;

    private String groupId;

    private Date beginDate;

    private Date endDate;

    private BigDecimal upperLimitPrice;


}
