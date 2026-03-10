package com.bdsoft.hbTicketingData.entity;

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
@TableName("PWZHIFA_AD_ROUTE_PRICE_V")
public class PwzhifaAdRoutePriceV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long routePriceId;

    private Long routeId;

    private Long beginStop;

    private Long priceType;

    private Long schType;

    private Long busType;

    private Long seatType;

    private String groupId;

    private Date beginDate;

    private Date endDate;


}
