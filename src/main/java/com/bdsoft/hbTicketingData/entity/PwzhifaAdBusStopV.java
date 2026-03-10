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
@TableName("PWZHIFA_AD_BUS_STOP_V")
public class PwzhifaAdBusStopV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long stopId;

    private String stopName;

    private String stopAbbri;

    private Long regionId;

    private Long provinceId;

    private String provinceName;

    private String enName;

    private Long cityId;


}
