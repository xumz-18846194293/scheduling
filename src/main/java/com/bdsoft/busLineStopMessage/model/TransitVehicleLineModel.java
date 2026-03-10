package com.bdsoft.busLineStopMessage.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 公交车辆线路关联数据表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-14
 */
@Data
public class TransitVehicleLineModel {


    @Alias("ID")
    private String id;

    /**
     * 仓库线路ID
     */
    @Alias("CKXLID")
    private String ckxlid;

    /**
     * 仓库车辆ID
     */
    @Alias("CKCLID")
    private String ckclid;

    @Alias("UPDATE_DATE")
    private String updateDate;


}
