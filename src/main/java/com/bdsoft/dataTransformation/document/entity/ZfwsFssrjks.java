package com.bdsoft.dataTransformation.document.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法文书_非税收入缴款书
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_XZCFJKS")
public class ZfwsFssrjks implements Serializable {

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
     * 文书填写记录表ID
     */
    @TableField("WSTXJLBID")
    private String wstxjlbid;

    /**
     * 填制日期
     */
    @TableField("TZRQ")
    private String tzrq;

    /**
     * 账号
     */
    @TableField("ZH")
    private String zh;

    /**
     * 开户银行
     */
    @TableField("KHYH")
    private String khyh;

    /**
     * 财政机关
     */
    @TableField("CZJG")
    private String czjg;

    /**
     * 预算级次
     */
    @TableField("YSJC")
    private String ysjc;

    /**
     * 收缴国库
     */
    @TableField("SJGK")
    private String sjgk;

    /**
     * 科目全称
     */
    @TableField("KMQC")
    private String kmqc;

    /**
     * 科目编码
     */
    @TableField("KMBM")
    private String kmbm;

    /**
     * 金额
     */
    @TableField("JE")
    private String je;

    /**
     * 缴款期限
     */
    @TableField("JKQX")
    private String jkqx;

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
     * 案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    /**
     * 文书编码
     */
    @TableField("DOC_CODE")
    private String docCode;

    /**
     * 当事人手机号
     */
    @TableField("PARTY_PHONE")
    private String partyPhone;

    /**
     * 当事人邮箱
     */
    @TableField("PARTY_EMAIL")
    private String partyEmail;

    /**
     * 填制日期年
     */
    @TableField("TZRQN")
    private String tzrqn;

    /**
     * 填制日期月
     */
    @TableField("TZRQY")
    private String tzrqy;

    /**
     * 填制日期日
     */
    @TableField("TZRQR")
    private String tzrqr;

    /**
     * 检查编号
     */
    @TableField("JCBH")
    private String jcbh;

    /**
     * 执法大队编号
     */
    @TableField("ZFDDBH")
    private String zfddbh;

    /**
     * 表单编号
     */
    @TableField("BDBH")
    private String bdbh;

    /**
     * 处罚决定书编号
     */
    @TableField("CFJDSBH")
    private String cfjdsbh;

    /**
     * 处罚金额
     */
    @TableField("CFJE")
    private String cfje;

    /**
     * 处罚金额分
     */
    @TableField("CFJEFEN")
    private String cfjefen;

    /**
     * 处罚金额角
     */
    @TableField("CFJEJIAO")
    private String cfjejiao;

    /**
     * 处罚金额元
     */
    @TableField("CFJEYUAN")
    private String cfjeyuan;

    /**
     * 处罚金额拾
     */
    @TableField("CFJESHI")
    private String cfjeshi;

    /**
     * 处罚金额百
     */
    @TableField("CFJEBAI")
    private String cfjebai;

    /**
     * 处罚金额千
     */
    @TableField("CFJEQIAN")
    private String cfjeqian;

    /**
     * 处罚金额万
     */
    @TableField("CFJEWAN")
    private String cfjewan;

    /**
     * 处罚金额十万
     */
    @TableField("CFJESHI_W")
    private String cfjeshiW;

    @TableField("EJM_NO")
    private String ejmNo;

    /**
     * 处罚金额佰万
     */
    @TableField("CFJEBAI_W")
    private String cfjebaiW;

    /**
     * 缴款期限年
     */
    @TableField("JKQXN")
    private String jkqxn;

    /**
     * 缴款期限月
     */
    @TableField("JKQXY")
    private String jkqxy;

    /**
     * 缴款期限日
     */
    @TableField("JKQXR")
    private String jkqxr;

    /**
     * 处罚金额大写
     */
    @TableField("CFJEDX")
    private String cfjedx;

    /**
     * 处罚金额大写分
     */
    @TableField("CFJEDXFEN")
    private String cfjedxfen;

    /**
     * 处罚金额大写角
     */
    @TableField("CFJEDXJIAO")
    private String cfjedxjiao;

    /**
     * 处罚金额大写元
     */
    @TableField("CFJEDXYUAN")
    private String cfjedxyuan;

    /**
     * 处罚金额大写拾
     */
    @TableField("CFJEDXSHI")
    private String cfjedxshi;

    /**
     * 处罚金额大写佰
     */
    @TableField("CFJEDXBAI")
    private String cfjedxbai;

    /**
     * 处罚金额大写千
     */
    @TableField("CFJEDXQIAN")
    private String cfjedxqian;

    /**
     * 处罚金额大写万
     */
    @TableField("CFJEDXWAN")
    private String cfjedxwan;

    /**
     * 处罚金额大写拾万
     */
    @TableField("CFJEDXSHI_W")
    private String cfjedxshiW;

    /**
     * 处罚金额大写佰万
     */
    @TableField("CFJEDXBAI_W")
    private String cfjedxbaiW;

    /**
     * 是否已缴款
     */
    @TableField("SFYJK")
    private String sfyjk;

    /**
     * 操作人员编号
     */
    @TableField("OPERATE_ID")
    private String operateId;

    /**
     * 操作时间
     */
    @TableField("OPERATE_DATE")
    private String operateDate;

    /**
     * 状态标志
     */
    @TableField("FLAG")
    private String flag;

    /**
     * 同步标志
     */
    @TableField("SYNC")
    private String sync;

    /**
     * 是否已核对
     */
    @TableField("SFYHD")
    private String sfyhd;

    /**
     * 缴款日期
     */
    @TableField("JKRQ")
    private String jkrq;

    /**
     * JKSJ
     */
    @TableField("JKSJ")
    private String jksj;

    /**
     * 银行到帐时间
     */
    @TableField("BANKTIME")
    private String banktime;

    /**
     * 银行到账金额
     */
    @TableField("BANKMONEY")
    private String bankmoney;

    /**
     * 国库到账时间
     */
    @TableField("EXCHETIME")
    private String exchetime;

    /**
     * 国库到账金额
     */
    @TableField("EXCHEMONEY")
    private String exchemoney;

    /**
     * 滞纳金
     */
    @TableField("DELAYSUM")
    private String delaysum;

    /**
     * 收入项目编码1
     */
    @TableField("SRXMBM1")
    private String srxmbm1;

    /**
     * 收入项目数量1
     */
    @TableField("SRXMSL1")
    private String srxmsl1;

    /**
     * 收入项目金额1
     */
    @TableField("SRXMJE1")
    private String srxmje1;

    /**
     * 收入项目编码2
     */
    @TableField("SRXMBM2")
    private String srxmbm2;

    /**
     * 收入项目数量2
     */
    @TableField("SRXMSL2")
    private String srxmsl2;

    /**
     * 收入项目金额2
     */
    @TableField("SRXMJE2")
    private String srxmje2;

    /**
     * 收入项目编码3
     */
    @TableField("SRXMBM3")
    private String srxmbm3;

    /**
     * 收入项目数量3
     */
    @TableField("SRXMSL3")
    private String srxmsl3;

    /**
     * 收入项目金额3
     */
    @TableField("SRXMJE3")
    private String srxmje3;

    /**
     * 银行到账时间（手工核对用）
     */
    @TableField("FIRST_BANKTIME")
    private String firstBanktime;

    /**
     * 银行到账金额（手工核对用）
     */
    @TableField("FIRST_BANKMONEY")
    private String firstBankmoney;

    /**
     * 核对人姓名（手工核对用）
     */
    @TableField("CHECK_PERSONNAME")
    private String checkPersonname;

    /**
     * 银行是否确实到账
     */
    @TableField("ISBANKOK")
    private String isbankok;

    /**
     * 缴款方式
     */
    @TableField("PAYMENT_TYPE_CODE")
    private String paymentTypeCode;
}
