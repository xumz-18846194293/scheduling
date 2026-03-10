package com.bdsoft.caseShare.model.sfj;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author shiwei
 * @Description: 案件主要信息
 */
@Data
public class PunishCaseSimpleInfo {
    @ApiModelProperty(value = "系统名称code,简易需要")
    private String sysCode;

    @ApiModelProperty(value = "案件编号,简易需要")
    private String caseNum;

    @ApiModelProperty(value = "案件来源编号,简易需要")
    private String caseSourceCode;

    @ApiModelProperty(value = "案件来源,简易需要")
    private String caseSource;

    @ApiModelProperty(value = "案件类型编码,简易需要")
    private String caseTypeCode;

    @ApiModelProperty(value = "案件类型,简易需要")
    private String caseType;

    @ApiModelProperty(value = "检查开始时间,简易需要")
    private String checkStartTime;

    @ApiModelProperty(value = "违法行为,简易需要")
    private String illegalActivities;

    @ApiModelProperty(value = "违反法规,简易需要")
    private String wfsyflfg;

    @ApiModelProperty(value = "职权编号,简易需要")
    private String powersNum;

    @ApiModelProperty(value = "创建时间,简易需要")
    private String cjsj;

    @ApiModelProperty(value = "处罚方式,简易需要")
    private String punishWay;

    @ApiModelProperty(value = "处罚金额,简易需要")
    private BigDecimal punisMoney;

    @ApiModelProperty(value = "案件结果,简易需要")
    private String caseResult;

    @ApiModelProperty(value = "案件结果code,简易需要")
    private String caseResultCode;

    @ApiModelProperty(value = "结案时间,简易需要")
    private String caseCloseTime;

    @ApiModelProperty(value = "处罚决定书时间,简易需要")
    private String punishDecisionWordTime;

    @ApiModelProperty(value = "处罚决定时间,简易需要")
    private String punishDecisionTime;

    @ApiModelProperty(value = "当事人类型编码,简易需要")
    private String partyTypeCode;

    @ApiModelProperty(value = "当事人类型,简易需要")
    private String partyType;

    @ApiModelProperty(value = "执法人员1ID,简易需要")
    private String enforcePeople1Id;

    @ApiModelProperty(value = "执法人员1名字,简易需要")
    private String enforcePeople1Name;

    @ApiModelProperty(value = "执法人员1执法证号,简易需要")
    private String enforcePeople1Code;

    @ApiModelProperty(value = "执法人员1身份证号,一般需要")
    private String enforcePeople1Sfz;

    @ApiModelProperty(value = "执法人员2ID,简易需要")
    private String enforcePeople2Id;

    @ApiModelProperty(value = "执法人员2名字,简易需要")
    private String enforcePeople2Name;

    @ApiModelProperty(value = "执法人员2执法证号,简易需要")
    private String enforcePeople2Code;

    @ApiModelProperty(value = "执法人员2身份证号,一般需要")
    private String enforcePeople2Sfz;

    @ApiModelProperty(value = "统一社会信用代码,简易需要")
    private String tyshxydm;

    @ApiModelProperty(value = "企业(单位)名称,简易需要")
    private String dwmc;

    @ApiModelProperty(value = "法定代表人（经营者、负责人）,简易需要")
    private String fddbr;

    @ApiModelProperty(value = "单位地址,简易需要")
    private String dwdz;

    @ApiModelProperty(value = "当事人,简易需要")
    private String dsrmc;

    @ApiModelProperty(value = "车牌号,简易需要")
    private String clph;

    @ApiModelProperty(value = "案件编号,简易需要")
    private String bdbh;

    @ApiModelProperty(value = "当事人证件类型,简易需要")
    private String dsrsfzjlx;

    @ApiModelProperty(value = "当事人证件号码,简易需要")
    private String dsrzjhm;

    @ApiModelProperty(value = "当事人住址,简易需要")
    private String zs;

    @ApiModelProperty(value = "当事人联系电话,简易需要")
    private String dsrlxdh;

    @ApiModelProperty(value = "案件状态编码,简易需要")
    private String ajztbm;

    @ApiModelProperty(value = "案件状态,简易需要")
    private String ajzt;

    @ApiModelProperty("个体工商户-组成形式（01-个人经营 02-家庭经营）,简易需要")
    private String jyfsbm;

    @ApiModelProperty("法人/个体工商户/非法人组织-类型,简易需要")
    private String zcxsbm;

    @ApiModelProperty("立案日期,简易需要")
    private String registerTime;

    private Integer isInternet;
    private Integer isBureau;
    private Integer isInterentTrueFalse;
    private Integer isBureauTrueFalse;
    private Integer isMobile;
    private String mobileNo;
    private String longitude;
    private String latitude;
    @ApiModelProperty("没这个,简易需要")
    private Integer administration;

    /**
     *数据来源部门id
     */
    @ApiModelProperty("数据来源部门id")
    private String organId;

    /**
     *数据来源部门名称
     */
    @ApiModelProperty("数据来源部门名称")
    private String organName;
}