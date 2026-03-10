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
@TableName("PWZHIFA_AD_ROUTE_V")
public class PwzhifaAdRouteV implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long routeId;

    private Long wayId;

    private Integer roadType;

    private String routeName;

    private Integer beginStop;

    private Integer endStop;

    private String beginStopAbbri;

    private String endStopAbbri;

    private Integer mile;

    private Long roadId;

    private Integer stopFlag;

    private Integer stowageStation;

    private Long carrierId;

    private String runTime;


}
