package com.bdsoft.administrativeLicense.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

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
public class AdministrativeLicenseApplicationModel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 许可证编号
     */
    private String sqbh;

    /**
     * 事项名称
     */
    private String businessname;

    /**
     * 申请人（单位全称）
     */
    private String proposer;

    /**
     * 证件类型
     */
    private String zjlx;

    /**
     * 证件号
     */
    private String organizationcode;

    /**
     * 联系电话
     */
    private String proposerphone;

    /**
     * 邮箱
     */
    private String emailaddress;

    /**
     * 联系地址
     */
    private String proposeraddress;

    /**
     * 法人代表姓名
     */
    private String legalpeople;

    /**
     * 法人代表身份证号
     */
    private String legalpeoplesfzh;

    /**
     * 委托代理人
     */
    private String linkman;

    /**
     * 委托代理人身份证号
     */
    private String agentid;

    /**
     * 委托人联系电话
     */
    private String linkmanphone;

    /**
     * 委托代理人联系地址
     */
    private String linkmanaddress;

    /**
     * 公路所在区域
     */
    private String governmentcode_gl;

    /**
     * 拟开工日期
     */
    private String starttime;

    /**
     * 拟竣工日期
     */
    private String endtime;

    /**
     * 施工单位
     */
    private String constructunit;

    /**
     * 统一社会信用代码或组织机构代码
     */
    private String organizationcodesg;

    /**
     * 施工单位联系人
     */
    private String constructman;

    /**
     * 施工单位联系人电话
     */
    private String constructphone;

    /**
     * 决定书信息
     */
    private String decisioninformation;

    /**
     * 创建时间
     */
    private Date createdate;

    //决定书、正式附件
    private List<FileModel> certificate;

    //勘查材料
    private List<FileModel> surveyMaterials;

    //施工方案
    private List<FileModel> constructionSchemeMaterials;

    /**
     * 工程名称
     */
    private String projectname;

    /**
     * 事项简称
     */
    private String sxjc;

    /**
     * 文号
     */
    private String wh;


    /*建设单位*/
    private String jsdw;

    /*公路名称*/
    private String roadname;

    /*公路代码*/
    private String roadcode;

    /*桩号起点*/
    private String p_start;

    /*桩号终点*/
    private String p_end;

    /**/
    private String kgrq;

    /**/
    private String jgrq;
}
