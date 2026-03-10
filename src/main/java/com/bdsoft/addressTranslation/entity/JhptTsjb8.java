package com.bdsoft.addressTranslation.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 投诉举报8月份数据
 * </p>
 *
 * @author 徐明志
 * @since 2023-10-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class JhptTsjb8 implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("djcllsh")
    private String djcllsh;

    /**
     * 事件发生时间
     */
    @TableField("SJFSSJ")
    private String sjfssj;

    /**
     * 行业类别
     */
    @TableField("HYLB")
    private String hylb;

    /**
     * 上车地点
     */
    @TableField("SCDD")
    private String scdd;

    /**
     * 下车地点
     */
    @TableField("XCDD")
    private String xcdd;

    /**
     * 所属区域
     */
    @TableField("SSQY")
    private String ssqy;

    /**
     * 经度
     */
    @TableField("JD")
    private String jd;

    /**
     * 纬度
     */
    @TableField("WD")
    private String wd;

    @TableField("addr")
    private String addr;

}
