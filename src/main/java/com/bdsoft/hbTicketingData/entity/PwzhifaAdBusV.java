package com.bdsoft.hbTicketingData.entity;

import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("PWZHIFA_AD_BUS_V")
public class PwzhifaAdBusV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long busId;

    private String busLicense;

    private Long carrierId;

    private Long stationId;

    private Long busType;

    private Long allSeats;

    private Long sellSeats;

    private String route;

    private Long seatRange;

    private Long seatType;

    private Long region;


}
