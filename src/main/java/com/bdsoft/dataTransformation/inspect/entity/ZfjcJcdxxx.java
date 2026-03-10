package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法检查_检查对象信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCDXXX")
public class ZfjcJcdxxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId("ID")
    private String id;

    /**
     * 系统名称
     */
    @TableField("SYS_NAME")
    private String sysName;

    /**
     * 系统code
     */
    @TableField("SYS_CODE")
    private String sysCode;

    /**
     * 个人
     */
    @TableField("GR")
    private String gr;

    /**
     * 姓名
     */
    @TableField("XM")
    private String xm;

    /**
     * 性别
     */
    @TableField("XB")
    private String xb;

    /**
     * 证件号码
     */
    @TableField("ZJHM")
    private String zjhm;

    /**
     * 证件类型
     */
    @TableField("ZJLX")
    private String zjlx;

    /**
     * 住址
     */
    @TableField("ZZ")
    private String zz;

    /**
     * 联系方式
     */
    @TableField("LXFS_1")
    private String lxfs1;

    /**
     * 个体工商户
     */
    @TableField("GTGSH")
    private String gtgsh;

    /**
     * 名称
     */
    @TableField("MC_1")
    private String mc1;

    /**
     * 类型
     */
    @TableField("LX_1")
    private String lx1;

    /**
     * 组成形式
     */
    @TableField("ZCXS")
    private String zcxs;

    /**
     * 统一社会信用代码
     */
    @TableField("TYSHXYDM_1")
    private String tyshxydm1;

    /**
     * 经营者
     */
    @TableField("JYZ")
    private String jyz;

    /**
     * 经营场所
     */
    @TableField("JYCS")
    private String jycs;

    /**
     * 联系方式
     */
    @TableField("LXFS")
    private String lxfs;

    /**
     * 法人
     */
    @TableField("FR")
    private String fr;

    /**
     * 统一社会信用代码
     */
    @TableField("TYSHXYDM_2")
    private String tyshxydm2;

    /**
     * 名称
     */
    @TableField("MC_2")
    private String mc2;

    /**
     * 类型
     */
    @TableField("LX_2")
    private String lx2;

    /**
     * 住所
     */
    @TableField("ZS_1")
    private String zs1;

    /**
     * 法定代表人
     */
    @TableField("FDDBR")
    private String fddbr;

    /**
     * 联系方式
     */
    @TableField("LXFS_2")
    private String lxfs2;

    /**
     * 非法人组织
     */
    @TableField("FFRZZ")
    private String ffrzz;

    /**
     * 统一社会信用代码
     */
    @TableField("TYSHXYDM_3")
    private String tyshxydm3;

    /**
     * 名称
     */
    @TableField("MC_3")
    private String mc3;

    /**
     * 类型
     */
    @TableField("LX_3")
    private String lx3;

    /**
     * 住所
     */
    @TableField("ZS_2")
    private String zs2;

    /**
     * 负责人姓名
     */
    @TableField("FZRXM")
    private String fzrxm;

    /**
     * 联系方式
     */
    @TableField("LXFS_3")
    private String lxfs3;

    /**
     * 行政检查对象属性类型
     */
    @TableField("XZJCDXSXLX")
    private String xzjcdxsxlx;

    /**
     * 案件创建时间
     */
    @TableField("CJSJ")
    private String cjsj;

    /**
     * 案件修改时间
     */
    @TableField("XGSJ")
    private String xgsj;

    /**
     * 创建人员
     */
    @TableField("CJRY")
    private String cjry;

    /**
     * 修改人员
     */
    @TableField("XGRJ")
    private String xgrj;

    /**
     * 数据同步时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 检查案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    /**
     * 公路代码
     */
    @TableField("GL")
    private String gl;

    /**
     * 公路名称
     */
    @TableField("GLMC")
    private String glmc;

    /**
     * 桩号起点
     */
    @TableField("ZHQD")
    private String zhqd;

    /**
     * 桩号终点
     */
    @TableField("ZHDD")
    private String zhdd;

    /**
     * 车辆号牌
     */
    @TableField("CLPH")
    private String clph;

    /**
     * 车货总质量
     */
    @TableField("ZZL")
    private String zzl;

    /**
     * 巡查线路
     */
    @TableField("XCXL")
    private String xcxl;

    /**
     * 巡查起点
     */
    @TableField("XCQD")
    private String xcqd;

    /**
     * 巡查终点
     */
    @TableField("XCZD")
    private String xczd;
}
