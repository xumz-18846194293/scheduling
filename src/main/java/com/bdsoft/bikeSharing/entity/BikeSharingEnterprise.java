package com.bdsoft.bikeSharing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 共享单车企业信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BIKE_SHARING_ENTERPRISE")
public class BikeSharingEnterprise implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业编码
     */
    @TableId("JGCO_CODE")
    private String jgcoCode;

    /**
     * 企业名称
     */
    @TableField("JGCO_NAME")
    private String jgcoName;

    /**
     * 统一社会信用代码
     */
    @TableField("JGCO_SHUIH")
    private String jgcoShuih;

    /**
     * 通信地址
     */
    @TableField("JGCO_ADDRESS")
    private String jgcoAddress;

    /**
     * 法人代表姓名
     */
    @TableField("JGCO_FARDBXM")
    private String jgcoFardbxm;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;


}
