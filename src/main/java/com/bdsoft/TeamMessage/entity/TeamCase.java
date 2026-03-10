package com.bdsoft.TeamMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 团队详细信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TEAM_CASE")
public class TeamCase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 团队编号
     */
    @TableId("ID")
    private String id;

    /**
     * 旅行社许可证号
     */
    @TableField("LXS_LICENCE")
    private String lxsLicence;

    /**
     * 团号
     */
    @TableField("GROUPNO")
    private String groupno;

    /**
     * 旅行社名称
     */
    @TableField("LXS_NAME")
    private String lxsName;

    /**
     * 接车地点
     */
    @TableField("JT_ADDR")
    private String jtAddr;

    /**
     * 客源地
     */
    @TableField("JT_CITY")
    private String jtCity;

    /**
     * 游客人数
     */
    @TableField("RS_SUM")
    private String rsSum;

    /**
     * 游客成人数
     */
    @TableField("RS_CR")
    private String rsCr;

    /**
     * 游客儿童人数
     */
    @TableField("RS_XH")
    private String rsXh;

    /**
     * 行程线路编号
     */
    @TableField("XL_CODE")
    private String xlCode;

    /**
     * 行程线路名称
     */
    @TableField("XL_NAME")
    private String xlName;

    /**
     * 状态 0 未提交  1已提交 2 发短信  3取消
     */
    @TableField("STATE")
    private String state;

    /**
     * 汽车公司确认状态 0 未确认  1 已通过确认 2 汽车公司拒绝
     */
    @TableField("SH_STATE")
    private String shState;

    /**
     * 行程简介
     */
    @TableField("MEMO")
    private String memo;

    /**
     * 审核备注
     */
    @TableField("SH_MEMO")
    private String shMemo;

    /**
     * 接团时间
     */
    @TableField("JT_DATE")
    private String jtDate;

    @TableField("QX_STATE")
    private String qxState;

    @TableField("XG_DEMO")
    private String xgDemo;

    /**
     * 组团社名称
     */
    @TableField("ZTS_NAME")
    private String ztsName;

    /**
     * 团队类型  国内团 入境团
     */
    @TableField("JT_LX")
    private String jtLx;

    @TableField("LURU_DATE")
    private String luruDate;

    /**
     * 行程列表
     */
    @TableField("XC_LIST")
    private String xcList;

    /**
     * 导游司机列表
     */
    @TableField("DYSJ_LIST")
    private String dysjList;

    /**
     * 游客列表
     */
    @TableField("YK_LIST")
    private String ykList;

    @TableField("CZ_LIST")
    private String czList;


}
