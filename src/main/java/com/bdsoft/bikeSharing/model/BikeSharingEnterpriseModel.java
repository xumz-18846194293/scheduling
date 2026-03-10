package com.bdsoft.bikeSharing.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;


/**
 * <p>
 * 市场监管局商户数据model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-15
 */
@Data
public class BikeSharingEnterpriseModel {

    /**
     * 企业编码
     */
    @Alias("JGCO_CODE")
    private String jgcoCode;

    /**
     * 企业名称
     */
    @Alias("JGCO_NAME")
    private String jgcoName;

    /**
     * 统一社会信用代码
     */
    @Alias("JGCO_SHUIH")
    private String jgcoShuih;

    /**
     * 通信地址
     */
    @Alias("JGCO_ADDRESS")
    private String jgcoAddress;

    /**
     * 法人代表姓名
     */
    @Alias("JGCO_FARDBXM")
    private String jgcoFardbxm;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;



}
