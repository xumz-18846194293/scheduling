package com.bdsoft.caseShare.model.sfj;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author shiwei
 * @Description: 案件主要信息
 */
@Data
public class PunishCaseCommonInfo {
    @ApiModelProperty(value = "系统名称code,一般需要")
    private String sysCode;

    @ApiModelProperty(value = "案件编号,一般需要")
    private String caseNum;

    @ApiModelProperty(value = "案件来源编号,一般需要")
    private String caseSourceCode;

    @ApiModelProperty(value = "案件来源,一般需要")
    private String caseSource;

    @ApiModelProperty(value = "案件类型编码,一般需要")
    private String caseTypeCode;

    @ApiModelProperty(value = "案件类型,一般需要")
    private String caseType;

    @ApiModelProperty(value = "投诉单号,一般需要")
    private String complaintNum;

    @ApiModelProperty(value = "投诉来源,一般需要")
    private String complainSource;

    @ApiModelProperty(value = "投诉人,一般需要")
    private String complainPerson;

    @ApiModelProperty(value = "投诉电话,一般需要")
    private String complainPhone;

    @ApiModelProperty(value = "投诉事项,一般需要")
    private String complainItem;

    @ApiModelProperty(value = "投诉时间,一般需要")
    private String complainDate;

    @ApiModelProperty(value = "创建时间")
    private String cjsj;

    @ApiModelProperty(value = "检查开始时间,一般需要")
    private String checkStartTime;

    @ApiModelProperty(value = "违法行为,一般需要")
    private String illegalActivities;

    @ApiModelProperty(value = "违反法规,一般需要")
    private String wfsyflfg;

    @ApiModelProperty(value = "职权编号,一般需要")
    private String powersNum;

    @ApiModelProperty(value = "处罚方式,一般需要")
    private String punishWay;

    @ApiModelProperty(value = "处罚金额,一般暂时没用上")
    private BigDecimal punisMoney;

    @ApiModelProperty(value = "案件结果,一般需要")
    private String caseResult;

    @ApiModelProperty(value = "案件结果code,一般需要")
    private String caseResultCode;

    @ApiModelProperty(value = "结案时间,一般需要")
    private String caseCloseTime;

    @ApiModelProperty(value = "处罚决定书时间,一般需要")
    private String punishDecisionWordTime;

    @ApiModelProperty(value = "处罚决定时间,一般需要")
    private String punishDecisionTime;

    @ApiModelProperty(value = "当事人类型编码,一般需要")
    private String partyTypeCode;

    @ApiModelProperty(value = "当事人类型,一般需要")
    private String partyType;

    @ApiModelProperty(value = "执法人员1ID,一般需要")
    private String enforcePeople1Id;

    @ApiModelProperty(value = "执法人员1名字,一般需要")
    private String enforcePeople1Name;

    @ApiModelProperty(value = "执法人员1执法证号,一般需要")
    private String enforcePeople1Code;

    @ApiModelProperty(value = "执法人员1身份证号,一般需要")
    private String enforcePeople1Sfz;

    @ApiModelProperty(value = "执法人员2ID,一般需要")
    private String enforcePeople2Id;

    @ApiModelProperty(value = "执法人员2名字,一般需要")
    private String enforcePeople2Name;

    @ApiModelProperty(value = "执法人员2执法证号,一般需要")
    private String enforcePeople2Code;

    @ApiModelProperty(value = "执法人员2身份证号,一般需要")
    private String enforcePeople2Sfz;

    @ApiModelProperty(value = "统一社会信用代码,一般需要")
    private String tyshxydm;

    @ApiModelProperty(value = "企业(单位)名称,一般需要")
    private String dwmc;

    @ApiModelProperty(value = "法定代表人（经营者、负责人）,一般需要")
    private String fddbr;

    @ApiModelProperty(value = "单位地址,一般需要")
    private String dwdz;

    @ApiModelProperty(value = "当事人,一般需要")
    private String dsrmc;

    @ApiModelProperty(value = "车牌号,一般需要")
    private String clph;

    @ApiModelProperty(value = "案件编号,一般需要")
    private String bdbh;

    @ApiModelProperty(value = "当事人证件类型,一般需要")
    private String dsrsfzjlx;

    @ApiModelProperty(value = "当事人证件号码,一般需要")
    private String dsrzjhm;

    @ApiModelProperty(value = "当事人住址,一般需要")
    private String zs;

    @ApiModelProperty(value = "当事人联系电话,一般需要")
    private String dsrlxdh;

    @ApiModelProperty(value = "立案时间,一般需要")
    private String registerTime;

    @ApiModelProperty(value = "案件状态编码,一般需要")
    private String ajztbm;

    @ApiModelProperty(value = "案件状态,一般需要")
    private String ajzt;

    @ApiModelProperty("个体工商户-组成形式（01-个人经营 02-家庭经营）,一般需要")
    private String jyfsbm;

    @ApiModelProperty("法人/个体工商户/非法人组织-类型,一般需要")
    private String zcxsbm;

    @ApiModelProperty("网约车、老处罚行政处罚缴款书送达日期,一般需要")
    private String tzrq;

    @ApiModelProperty("新系统行政处罚缴款书送达日期,一般需要,是拼接的日期字符串，需要取出最大的")
    private String sdsj1;

    @ApiModelProperty("新系统行政处罚缴款书送达日期,一般需要,是拼接的日期字符串，需要取出最大的")
    private String sdsj2;

    @ApiModelProperty("处罚决定书中罚款金额,一般需要")
    private String fineSum;

    @ApiModelProperty("行政拘留天数,一般需要")
    private Integer dtainDays;

    @ApiModelProperty("没收违法所得,一般需要")
    private BigDecimal confiscateMoney;

    @ApiModelProperty("没收非法财物,一般需要")
    private BigDecimal confiscateProMon;

    @ApiModelProperty("暂扣许可证件天数,一般需要")
    private Integer detainPermitDays;

    private Integer isInternet;
    private Integer isBureau;
    private Integer isInterentTrueFalse;
    private Integer isBureauTrueFalse;
    private Integer isMobile;
    private String mobileNo;
    private String longitude;
    private String latitude;

    @ApiModelProperty("暂扣许可证件,一般需要")
    private Date startdateWithhold;

    @ApiModelProperty("暂扣许可证件,一般需要")
    private Date enddateWithhold;

    @ApiModelProperty("行政拘留,一般需要")
    private Date startdateDetain;

    @ApiModelProperty("行政拘留,一般需要")
    private Date enddateDetain;

    @ApiModelProperty("限制开展生产经营活动,一般需要")
    private Date startdateLimitProduce;

    @ApiModelProperty("限制开展生产经营活动,一般需要")
    private Date enddateLimitProduce;

    @ApiModelProperty("限制开展生产经营活动,一般需要")
    private String limitProduceDetail;

    @ApiModelProperty("集体讨论,一般需要")
    private Integer isCollectiveDiscussion;

    @ApiModelProperty("集体讨论主持人,一般需要")
    private String collectiveDiscussHostName;

    @ApiModelProperty("集体讨论参会人,一般需要")
    private String collectiveDiscussAttender;

    @ApiModelProperty("集体讨论日期,一般需要")
    private String collectiveDiscussionDate;

    @ApiModelProperty("责令停产停业,一般需要")
    private String orderClosureDetail;

    @ApiModelProperty("责令停产停业,一般需要")
    private Date startdateOrderClosure;

    @ApiModelProperty("责令停产停业,一般需要")
    private Date enddateOrderClosure;

    @ApiModelProperty("限制从业,一般需要")
    private Date startdateLimitBusiness;

    @ApiModelProperty("限制从业,一般需要")
    private Date enddateLimitBusiness;

    @ApiModelProperty("限制从业,一般需要")
    private String limitBusinessDetail;

    @ApiModelProperty("责令关闭,一般需要")
    private Date orderShutDate;

    @ApiModelProperty("降低资质等级,一般需要")
    private String lowerGradeHis;

    @ApiModelProperty("降低资质等级,一般需要")
    private String lowerGradeNew;

    @ApiModelProperty("降低资质等级,一般需要")
    private Date lowerGradeDate;

    @ApiModelProperty("告知书送达日期	必填,格式 yyyy-MM-dd hh:mm， 不能超过当前日期,一般需要,新系统是拼接的日期字符串，需要取出最大的")
    private String informingbookDeliveryDate;

    @ApiModelProperty("检查类型 00日常检查、01双随机、02专项、03勘察、04其他")
    private String inspectionType;

    @ApiModelProperty("检查单ID")
    private String inspectionId;

    @ApiModelProperty("现场检查-检查方式 01:“双随机、一公开”监管 、 02:重点监管 、 03:信用监管 、99:其他")
    private String inspectionMethod;

    private String address;

    @ApiModelProperty("立案审批-承办人1")
    private String cbr1;

    @ApiModelProperty("立案审批-承办人2")
    private String cbr2;

    @ApiModelProperty("立案审批-承办人意见")
    private String cbryj;

    @ApiModelProperty("立案审批-承办人审批时间")
    private String cbrspsj;

    @ApiModelProperty("立案审批-支队负责人")
    private String zdfzr;

    @ApiModelProperty("立案审批-支队负责人审批意见")
    private String zdfzryj;

    @ApiModelProperty("立案审批-支队负责人审批意见")
    private String zdfzrspsj;

    @ApiModelProperty("立案审批-备注")
    private String laspbz;

    @ApiModelProperty("立案审批-案件基本情况")
    private String laspwfss;

    @ApiModelProperty("检查结果")
    private String checkResult;

    @ApiModelProperty("案件交办-交办日期,一般需要")
    private Date assignDate;

    @ApiModelProperty("案件交办-交办说明,一般需要")
    private String assignItem;

    @ApiModelProperty("案件交办-交办单位,一般需要")
    private String assignName;

    @ApiModelProperty("案件移送-移送日期,一般需要")
    private Date organMoveDate;

    @ApiModelProperty("案件移送-移送说明,一般需要")
    private String organMoveItem;

    @ApiModelProperty("数据来源部门id")
    private String organId;

    @ApiModelProperty("数据来源部门名称")
    private String organName;

    @ApiModelProperty("新增字段是否法制审核（1是，0否）")
    private String isLegalReview;
}