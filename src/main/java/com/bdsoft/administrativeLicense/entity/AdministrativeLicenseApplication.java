package com.bdsoft.administrativeLicense.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 路政行政许可申请书
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ADMINISTRATIVE_LICENSE_APPLICATION")
public class AdministrativeLicenseApplication implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 许可证编号
     */
    @TableId("SQBH")
    private String sqbh;

    /**
     * 事项名称
     */
    @TableField("BUSINESS_NAME")
    private String businessname;

    /**
     * 申请人（单位全称）
     */
    @TableField("PROPOSER")
    private String proposer;

    /**
     * 证件类型
     */
    @TableField("ZJLX")
    private String zjlx;

    /**
     * 证件号
     */
    @TableField("ORGANIZATIONCODE")
    private String organizationcode;

    /**
     * 联系电话
     */
    @TableField("PROPOSERPHONE")
    private String proposerphone;

    /**
     * 邮箱
     */
    @TableField("EMAILADDRESS")
    private String emailaddress;

    /**
     * 联系地址
     */
    @TableField("PROPOSERADDRESS")
    private String proposeraddress;

    /**
     * 法人代表姓名
     */
    @TableField("LEGALPEOPLE")
    private String legalpeople;

    /**
     * 法人代表身份证号
     */
    @TableField("LEGALPEOPLESFZH")
    private String legalpeoplesfzh;

    /**
     * 委托代理人
     */
    @TableField("LINKMAN")
    private String linkman;

    /**
     * 委托代理人身份证号
     */
    @TableField("AGENT_ID")
    private String agentid;

    /**
     * 委托人联系电话
     */
    @TableField("LINKMANPHONE")
    private String linkmanphone;

    /**
     * 委托代理人联系地址
     */
    @TableField("LINKMANADDRESS")
    private String linkmanaddress;

    /**
     * 公路所在区域
     */
    @TableField("GOVERNMENTCODE_GL")
    private String governmentcode_gl;

    /**
     * 拟开工日期
     */
    @TableField("STARTTIME")
    private String starttime;

    /**
     * 拟竣工日期
     */
    @TableField("ENDTIME")
    private String endtime;

    /**
     * 施工单位
     */
    @TableField("CONSTRUCTUNIT")
    private String constructunit;

    /**
     * 统一社会信用代码或组织机构代码
     */
    @TableField("ORGANIZATIONCODE_SG")
    private String organizationcodesg;

    /**
     * 施工单位联系人
     */
    @TableField("CONSTRUCTMAN")
    private String constructman;

    /**
     * 施工单位联系人电话
     */
    @TableField("CONSTRUCTPHONE")
    private String constructphone;

    /**
     * 决定书信息
     */
    @TableField("DECISIONINFORMATION")
    private String decisioninformation;

    /**
     * 创建时间
     */
    @TableField("CREATEDATE")
    private Date createdate;

    /**
     * 工程名称
     */
    @TableField("PROJECTNAME")
    private String projectname;

    /**
     * 事项简称
     */
    @TableField("sxjc")
    private String sxjc;

    /**
     * 文号
     */
    @TableField("wh")
    private String wh;


    /*建设单位*/
    @TableField("jsdw")
    private String jsdw;

    /*公路名称*/
    @TableField("roadname")
    private String roadname;

    /*公路代码*/
    @TableField("roadcode")
    private String roadcode;

    /*桩号起点*/
    @TableField("p_start")
    private String p_start;

    /*桩号终点*/
    @TableField("p_end")
    private String p_end;

    /**/
    @TableField("kgrq")
    private String kgrq;

    /**/
    @TableField("jgrq")
    private String jgrq;

}
