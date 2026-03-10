package com.bdsoft.hbTicketingData.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 运营企业
 * </p>
 *
 * @author 徐明志
 * @since 2024-04-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PWZHIFA_AD_CARRIER_V")
public class PwzhifaAdCarrierV implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long carrierId;

    /**
     * 公司全称
     */
    private String fullName;

    /**
     * 公司简称
     */
    private String name;

    /**
     * 公司简拼
     */
    private String abbri;

    /**
     * 所属省份
     */
    private Long province;


}
