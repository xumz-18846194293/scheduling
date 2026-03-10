package com.bdsoft.bikeSharing.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;


/**
 * <p>
 * 共享自行车车辆基本信息Model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
public class BikeSharingVehicleModel  {


    @Alias("UUID")
    private String uuid;

    /**
     * 企业标识
     */
    @Alias("JGBI_JGCO_ID")
    private String jgbiJgcoId;

    /**
     * 车辆编码
     */
    @Alias("JGBI_CODE")
    private String jgbiCode;

    /**
     * 车辆状态
     */
    @Alias("JGBI_STATUS")
    private String jgbiStatus;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
