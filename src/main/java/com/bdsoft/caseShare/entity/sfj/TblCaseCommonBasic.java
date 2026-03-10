package com.bdsoft.caseShare.entity.sfj;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_BASIC
 */
@TableName(value = "TBL_CASE_COMMON_BASIC")
@Data
public class TblCaseCommonBasic implements Serializable {
    public TblCaseCommonBasic(String id, String caseCode, Integer infoSource) {
        if (StrUtil.isEmpty(id)) {
            this.id = UUID.randomUUID().toString().replaceAll("-", "");
        } else {
            this.id = id;
        }
        this.caseCode = caseCode;
        this.dataSource = 1;
        this.createDate = new Date();
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJNEW";
        this.isDelete = 0;
        this.infoSource = infoSource;
        this.isInternet = 0;
        this.isBureau = 0;
        this.isInterentTrueFalse = 1;
        this.isBureauTrueFalse= 1;
    }

    public TblCaseCommonBasic() {

    }
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 案件编号
     */
    @TableField("CASE_CODE")
    private String caseCode;

    /**
     * 主体ID
     */
    @TableField("SUBJECT_ID")
    private String subjectId;

    /**
     * 执法部门ID
     */
    @TableField("DEPARTMENT_ID")
    private String departmentId;

    /**
     * 登记人
     */
    @TableField("REGISTRANT")
    private String registrant;

    /**
     * 执法日期
     */
    @TableField("ENFORCEMENT_DATE")
    private Date enforcementDate;

    /**
     * 登记日期
     */
    @TableField("REGISTRANT_DATE")
    private Date registrantDate;

    /**
     * 案件名称
     */
    @TableField("NAME")
    private String name;

    /**
     * 当事人类型，1公民2法人或其他组织
     */
    @TableField("PARTY_TYPE")
    private Integer partyType;

    /**
     * 公民姓名
     */
    @TableField("CITIZEN_NAME")
    private String citizenName;

    /**
     * 公民性别
     */
    @TableField("CITIZEN_SEX")
    private Integer citizenSex;

    /**
     * 公民有效身份证件类型
     */
    @TableField("CITIZEN_CARD_TYPE")
    private String citizenCardType;

    /**
     * 公民有效身份证件号码
     */
    @TableField("CITIZEN_CARD_CODE")
    private String citizenCardCode;

    /**
     * 公民单位
     */
    @TableField("CITIZEN_COMPANY")
    private String citizenCompany;

    /**
     * 公民住址
     */
    @TableField("CITIZEN_ADDRESS")
    private String citizenAddress;

    /**
     * 单位名称
     */
    @TableField("COMPANY_NAME")
    private String companyName;

    /**
     * 法定代表人或负责人
     */
    @TableField("PRINCIPAL")
    private String principal;

    /**
     * 组织机构代码
     */
    @TableField("ORGANIZATION_CODE")
    private String organizationCode;

    /**
     * 地址
     */
    @TableField("ADDRESS")
    private String address;

    /**
     * 行政处罚决定书文号
     */
    @TableField("PUNISHMENT_CODE")
    private String punishmentCode;

    /**
     * 行政处罚决定书日期
     */
    @TableField("PUNISHMENT_DATE")
    private Date punishmentDate;

    @TableField("PD_SENT_DATE")
    private Date pdSentDate;

    @TableField("PP_SENT_DATE")
    private Date ppSentDate;

    @TableField("SENT_WAY")
    private String sentWay;

    /**
     * 是否警告0不警告1警告
     */
    @TableField("IS_WARN")
    private Integer isWarn;

    /**
     * 是否罚款0不罚款1罚款
     */
    @TableField("IS_FINE")
    private Integer isFine;

    /**
     * 罚款金额
     */
    @TableField("FINE_SUM")
    private BigDecimal fineSum;

    @TableField("IS_REVOKE_LICENSE")
    private Integer isRevokeLicense;

    @TableField("IS_ORDER_CLOSURE")
    private Integer isOrderClosure;

    @TableField("IS_DTAIN")
    private Integer isDtain;

    @TableField("DTAIN_DAYS")
    private Integer dtainDays;

    @TableField("IS_TD_LICENSE")
    private Integer isTdLicense;

    @TableField("IS_CONFISCATE")
    private Integer isConfiscate;

    @TableField("CONFISCATE_MONEY")
    private BigDecimal confiscateMoney;

    @TableField("IS_CONFIS_PROPERTY")
    private Integer isConfisProperty;

    @TableField("CONFISCATE_DETAIL")
    private String confiscateDetail;

    @TableField("CONFISCATE_PRO_MON")
    private String confiscateProMon;

    @TableField("IS_FORCE")
    private Integer isForce;

    @TableField("IS_LIMIT_FREE")
    private Integer isLimitFree;

    @TableField("IS_DISTRESS")
    private Integer isDistress;

    @TableField("IS_DTAIN_PROPERTY")
    private Integer isDtainProperty;

    @TableField("IS_FRESS")
    private Integer isFress;

    @TableField("IS_ORTHER_FORCE")
    private Integer isOrtherForce;

    @TableField("IS_HEARING")
    private Integer isHearing;

    @TableField("HEARING_INFORM_DATE")
    private Date hearingInformDate;

    @TableField("HEARING_TICE_DATE")
    private Date hearingTiceDate;

    @TableField("HEARING_HOLD_DATE")
    private Date hearingHoldDate;

    @TableField("HEARING_HOST")
    private String hearingHost;

    @TableField("HEARING_PARTICIPANTS")
    private String hearingParticipants;

    @TableField("IS_COLLECTIVE_DISCUSSION")
    private Integer isCollectiveDiscussion;

    @TableField("COLLECTIVE_DISCUSSION_DATE")
    private Date collectiveDiscussionDate;

    @TableField("COLLECTIVE_DISCUSS_HOST_NAME")
    private String collectiveDiscussHostName;

    @TableField("COLLECTIVE_DISCUSS_HOST_POST")
    private String collectiveDiscussHostPost;

    @TableField("COLLECTIVE_DISCUSS_ATTENDER")
    private String collectiveDiscussAttender;

    @TableField("IS_TRANSFER")
    private Integer isTransfer;

    @TableField("TRANSFER_ORGAN")
    private String transferOrgan;

    @TableField("TRANSFER_ORGAN_IS_FILING")
    private Integer transferOrganIsFiling;

    @TableField("TRANSFER_REASON")
    private String transferReason;

    @TableField("ORDERCORRECT_TIC_DATE")
    private Date ordercorrectTicDate;

    @TableField("ORDERCORRECT_HOST_RECEIPT_DATE")
    private Date ordercorrectHostReceiptDate;

    @TableField("ORDERCORRECT_LIMI_CORRECT_DATE")
    private Date ordercorrectLimiCorrectDate;

    @TableField("ORDERCORRECT_CONTENT")
    private String ordercorrectContent;

    @TableField("IS_PUNISH_DECISION_EXECUT")
    private Integer isPunishDecisionExecut;

    /**
     * 处罚决定执行日期
     */
    @TableField("PUNISH_DECISION_EXECUT_DATE")
    private Date punishDecisionExecutDate;

    @TableField("IS_PARTY_EXECUTION")
    private Integer isPartyExecution;

    @TableField("PARTY_EXECUTION_SITUATION")
    private String partyExecutionSituation;

    @TableField("PARTY_EXECUTION_FINES")
    private BigDecimal partyExecutionFines;

    @TableField("IS_PEOPLECOURT_ENFORCEMENT")
    private Integer isPeoplecourtEnforcement;

    @TableField("PEOPLECOURT_ENFORCE_STATUS")
    private String peoplecourtEnforceStatus;

    @TableField("PEOPLECOURT_ENFORCE_FINES")
    private BigDecimal peoplecourtEnforceFines;

    @TableField("IS_PEOPLECOURT_ACTUAL_EXEC")
    private Integer isPeoplecourtActualExec;

    @TableField("PEOPLECOURT_ACTUAL_EXEC_STATUS")
    private String peoplecourtActualExecStatus;

    @TableField("PEOPLECOURT_ACTUAL_EXEC_FINES")
    private BigDecimal peoplecourtActualExecFines;

    @TableField("IS_ADMINISTRATIVE_REVEIEW")
    private Integer isAdministrativeReveiew;

    @TableField("IS_PLUS_FINE")
    private Integer isPlusFine;

    @TableField("PLUS_FINE_AMOUNT")
    private BigDecimal plusFineAmount;

    /**
     * 是否行政复议0不复议1复议
     */
    @TableField("IS_RECONSIDERATION")
    private String isReconsideration;

    /**
     * 复议日期
     */
    @TableField("RECONSIDERATION_DATE")
    private Date reconsiderationDate;

    /**
     * 复议结果
     */
    @TableField("RECONSIDERATION_RESULT")
    private String reconsiderationResult;

    /**
     * 是否行政诉讼0不诉讼1诉讼
     */
    @TableField("IS_LAWSUIT")
    private String isLawsuit;

    /**
     * 诉讼日期
     */
    @TableField("LAWSUIT_DATE")
    private Date lawsuitDate;

    /**
     * 诉讼结果
     */
    @TableField("LAWSUIT_RESULT")
    private String lawsuitResult;

    /**
     * 是否结案
     */
    @TableField("IS_END_CASE")
    private String isEndCase;

    /**
     * 结案日期
     */
    @TableField("CLOSED_DATE")
    private Date closedDate;

    /**
     * 当前状态
     */
    @TableField("CURRENT_STATE")
    private String currentState;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;

    /**
     * 数据来源,0系统录入1前置机导入
     */
    @TableField("DATA_SOURCE")
    private Integer dataSource;

    /**
     * 数据删除标识,0未删除1已删除
     */
    @TableField("IS_DELETE")
    private Integer isDelete;

    @TableField("FILE_REVIEW_STATUS")
    private String fileReviewStatus;

    @TableField("CASE_CHECK")
    private String caseCheck;

    @TableField("CASE_CHECK_TIME")
    private Date caseCheckTime;

    @TableField("CASE_REVOKE_CHECK")
    private String caseRevokeCheck;

    @TableField("CASE_REVOKE_CHECK_TIME")
    private Date caseRevokeCheckTime;

    @TableField("DISTRICT_GOV_OFFICE_AUDITOR")
    private String districtGovOfficeAuditor;

    @TableField("DISTRICT_GOV_OFFICE_AUDIT_TIME")
    private Date districtGovOfficeAuditTime;

    @TableField("DISTRICT_GOV_OFFICE_AUDIT_STA")
    private Integer districtGovOfficeAuditSta;

    @TableField("IS_OTHER")
    private Integer isOther;

    @TableField("OTHER_DETAIL_CONTENT")
    private String otherDetailContent;

    @TableField("IS_ORDER_CORRECT")
    private Integer isOrderCorrect;

    @TableField("FILING_NUMBER")
    private String filingNumber;

    @TableField("APPROVED_PERSON")
    private String approvedPerson;

    @TableField("APPROVED_DATE")
    private Date approvedDate;

    /**
     * 联系电话（公民）
     */
    @TableField("CONTACT_PHONE_CITIZEN")
    private String contactPhoneCitizen;

    /**
     * 联系电话（法人或其他组织）
     */
    @TableField("CONTACT_PHONE_LEGALPERSON")
    private String contactPhoneLegalperson;

    @TableField("INFORMINGBOOK_DELIVERY_DATE")
    private Date informingbookDeliveryDate;

    @TableField("SURVEY_END_DATE")
    private Date surveyEndDate;

    @TableField("IS_ORDERCORRECT_DECISION")
    private Integer isOrdercorrectDecision;

    @TableField("IS_PLOT")
    private Integer isPlot;

    @TableField("IS_ORDERCORRECT_EXECTION")
    private Integer isOrdercorrectExection;

    @TableField("STAGED_EXECTION")
    private Integer stagedExection;

    @TableField("DELAYED_EXECTION")
    private Integer delayedExection;

    @TableField("CASE_SOURCE")
    private Integer caseSource;

    @TableField("CASE_SOURCE_OTHER")
    private String caseSourceOther;

    @TableField("DETAIN_PERMIT_DAYS")
    private Integer detainPermitDays;

    /**
     * 立案日期
     */
    @TableField("FILING_DATE")
    private Date filingDate;

    @TableField("HEARING_DATE")
    private Date hearingDate;

    /**
     * 部门编号
     */
    @TableField("BMBH")
    private String bmbh;

    /**
     * 统一社会信用代码
     */
    @TableField("UNIFORM_CREDIT_CODE")
    private String uniformCreditCode;

    /**
     * 违法行为发生地
     */
    @TableField("HAPPEN_PLACE")
    private String happenPlace;

    @TableField("LEGAL_REVIEW_DATE")
    private Date legalReviewDate;

    @TableField("PARTY_ACTIVE_PERFOR_DATE")
    private Date partyActivePerforDate;

    @TableField("IS_ORGAN_ENFORCE")
    private Integer isOrganEnforce;

    @TableField("ORGAN_ENFORCEMENT_DATE")
    private Date organEnforcementDate;

    @TableField("APPLY_COURT_ENFORCE_DATE")
    private Date applyCourtEnforceDate;

    @TableField("COURT_ACTUAL_EXE_DATE")
    private Date courtActualExeDate;

    @TableField("ILLEGAL_FACTS")
    private String illegalFacts;

    @TableField("ILLEGAL_EVIDENCE")
    private String illegalEvidence;

    @TableField("RECORDID")
    private String recordid;

    @TableField("ORGANIZATION_CODE_TYPE")
    private String organizationCodeType;

    @TableField("ILLEGAL_EVIDENCE_TYPE")
    private String illegalEvidenceType;

    @TableField("ILLEGAL_DESCRIPT")
    private String illegalDescript;

    @TableField("CORRECT_TYPE")
    private Integer correctType;

    @TableField("CORRECT_TYPE_DECISION")
    private Integer correctTypeDecision;

    @TableField("CORRECT_TYPE_EXECTION")
    private Integer correctTypeExection;

    @TableField("CORRECT_STARTDATE")
    private Date correctStartdate;

    @TableField("CORRECT_ENDDATE")
    private Date correctEnddate;

    @TableField("CORRECT_STARTDATE_DECISION")
    private Date correctStartdateDecision;

    @TableField("CORRECT_ENDDATE_DECISION")
    private Date correctEnddateDecision;

    @TableField("CORRECT_STARTDATE_EXECTION")
    private Date correctStartdateExection;

    @TableField("CORRECT_ENDDATE_EXECTION")
    private Date correctEnddateExection;

    @TableField("CORRECT_DATE")
    private Date correctDate;

    @TableField("LEGAL_EXAMINA_DATE")
    private Date legalExaminaDate;

    @TableField("STARTDATE_WITHHOLD")
    private Date startdateWithhold;

    @TableField("ENDDATE_WITHHOLD")
    private Date enddateWithhold;

    @TableField("STARTDATE_DETAIN")
    private Date startdateDetain;

    @TableField("ENDDATE_DETAIN")
    private Date enddateDetain;

    @TableField("POSTPONED_TO_DELAY")
    private Date postponedToDelay;

    @TableField("APPLY_DATE_DELAY")
    private Date applyDateDelay;

    @TableField("APPROVAL_DATE_DELAY")
    private Date approvalDateDelay;

    @TableField("DEADLINE_STAGE")
    private Date deadlineStage;

    @TableField("APPLY_DATE_STAGE")
    private Date applyDateStage;

    @TableField("APPROVAL_DATE_STAGE")
    private Date approvalDateStage;

    @TableField("CLOSED_CASE_INFO")
    private String closedCaseInfo;

    @TableField("CLOSED_STATE")
    private String closedState;

    @TableField("LEGAL_EXAMINA_RESULT")
    private String legalExaminaResult;

    @TableField("COLLECTIVE_DISCUSSION_RESULT")
    private String collectiveDiscussionResult;

    /**
     * 其他机构负责人
     */
    @TableField("OTHER_ORGAN_NAME")
    private String otherOrganName;

    /**
     * 其他机构联系方式
     */
    @TableField("OTHER_ORGAN_PHONE_NUM")
    private String otherOrganPhoneNum;

    /**
     * 其他机构名称
     */
    @TableField("OTHER_ORGAN_COMPANY_NAME")
    private String otherOrganCompanyName;

    /**
     * 其他组织 组织机构代码
     */
    @TableField("OTHER_ORGAN_CODE")
    private String otherOrganCode;

    /**
     * 其他组织机构地址
     */
    @TableField("OTHER_ORGAN_ADDRESS")
    private String otherOrganAddress;

    @TableField("STAGES_EXECTION")
    private Integer stagesExection;

    /**
     * 是否提交
     */
    @TableField("IS_SUBMIT")
    private String isSubmit;

    /**
     * 是否个体户
     */
    @TableField("IS_SELFEMPLOYED")
    private String isSelfemployed;

    /**
     * 字号
     */
    @TableField("SELFEMPLOYED_CODE")
    private String selfemployedCode;

    /**
     * 营业执照号
     */
    @TableField("SELFEMPLOYED_CHARTERED_CODE")
    private String selfemployedCharteredCode;

    /**
     * 营业地址
     */
    @TableField("SELFEMPLOYED_ADDRESS")
    private String selfemployedAddress;

    /**
     * 公民当时年龄
     */
    @TableField("CITIZEN_AGE")
    private Integer citizenAge;

    @TableField("IS_PUNISHMENT")
    private Integer isPunishment;

    /**
     * 插入新记录时的系统时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化
     */
    @TableField("UPDATE_FLAG")
    private String updateFlag;

    /**
     * true表示法制办接收成功，false失败。
     执法单位插入或更新记录时直接设为空
     */
    @TableField("RET_FLAG")
    private String retFlag;

    /**
     * 失败原因描述。
     执法单位插入或更新记录时直接设为空
     */
    @TableField("RET_DES")
    private String retDes;

    /**
     * RET_FLAG和RET_DES状态更新的最后时间。
     执法单位插入或更新记录时直接设为空
     */
    @TableField("RET_TIME")
    private Date retTime;

    /**
     * 同步标志,轨道系统内部使用，初始值为1（表示未同步）,轨道系统同步后将值修改为0（表示数据已经同步为轨道系统）
     */
    @TableField("MODIFIED_FLAG")
    private String modifiedFlag;

    @TableField("MODIFIED_TIME")
    private Date modifiedTime;

    /**
     * 数据来源，2网约车处罚系统
     */
    @TableField("INFO_SOURCE")
    private Integer infoSource;

    /**
     * 案件是否推送“互联网+监管”系
     统(1 是 0 否)
     */
    @TableField("IS_INTERNET")
    private Integer isInternet;

    /**
     * 案件是否推送经信局系统(1 是 0
     否)
     */
    @TableField("IS_BUREAU")
    private Integer isBureau;

    /**
     * 案件是否已经推送到“互联网+监
     管”系统(1 是 0 否)
     */
    @TableField("IS_INTERENT_TRUE_FALSE")
    private Integer isInterentTrueFalse;

    /**
     * 案件是否已经推送到经信局系统
     (1 是 0 否)
     */
    @TableField("IS_BUREAU_TRUE_FALSE")
    private Integer isBureauTrueFalse;

    /**
     * 是否移动端办理案件(1 是 0 否)
     */
    @TableField("IS_MOBILE")
    private Integer isMobile;

    /**
     * 移动端设备号
     */
    @TableField("MOBILE_NO")
    private String mobileNo;

    /**
     * 经度
     */
    @TableField("LONGITUDE")
    private String longitude;

    /**
     * 纬度
     */
    @TableField("LATITUDE")
    private String latitude;

    /**
     * (0 :轻微违法无危害后果1:初次违法危害后果轻微)
     */
    @TableField("ADMINISTRATION")
    private Integer administration;

    /**
     * 是否通报批评
     */
    @TableField("IS_REPORT_CRITICISM")
    private String isReportCriticism;

    /**
     * 是否降低资质等级
     */
    @TableField("IS_LOWER_GRADE")
    private String isLowerGrade;

    /**
     * 是否限制开展生产经营活动
     */
    @TableField("IS_LIMIT_PRODUCE")
    private String isLimitProduce;

    /**
     * 是否责令关闭
     */
    @TableField("IS_ORDER_SHUT")
    private String isOrderShut;

    /**
     * 是否限制从业
     */
    @TableField("IS_LIMIT_BUSINESS")
    private String isLimitBusiness;

    /**
     * 责令停产停业起始日期
     */
    @TableField("STARTDATE_ORDER_CLOSURE")
    private Date startdateOrderClosure;

    /**
     * 责令停产停业截止日期
     */
    @TableField("ENDDATE_ORDER_CLOSURE")
    private Date enddateOrderClosure;

    /**
     * 责令停产停业具体内容
     */
    @TableField("ORDER_CLOSURE_DETAIL")
    private String orderClosureDetail;

    /**
     * 限制开展生产经营活动起始日期
     */
    @TableField("STARTDATE_LIMIT_PRODUCE")
    private Date startdateLimitProduce;

    /**
     * 限制开展生产经营活动截止日期
     */
    @TableField("ENDDATE_LIMIT_PRODUCE")
    private Date enddateLimitProduce;

    /**
     * 限制开展生产经营活动具体内容
     */
    @TableField("LIMIT_PRODUCE_DETAIL")
    private String limitProduceDetail;

    /**
     * 限制从业起始日期
     */
    @TableField("STARTDATE_LIMIT_BUSINESS")
    private Date startdateLimitBusiness;

    /**
     * 限制从业截止日期
     */
    @TableField("ENDDATE_LIMIT_BUSINESS")
    private Date enddateLimitBusiness;

    /**
     * 限制从业具体内容
     */
    @TableField("LIMIT_BUSINESS_DETAIL")
    private String limitBusinessDetail;

    /**
     * 原资质等级
     */
    @TableField("LOWER_GRADE_HIS")
    private String lowerGradeHis;

    /**
     * 降低后资质等级
     */
    @TableField("LOWER_GRADE_NEW")
    private String lowerGradeNew;

    /**
     * 降低资质等级起始日期
     */
    @TableField("LOWER_GRADE_DATE")
    private Date lowerGradeDate;

    /**
     * 责令关闭日期
     */
    @TableField("ORDER_SHUT_DATE")
    private Date orderShutDate;

    /**
     * 新字段：数据来源:OLD80 老80迁移过来的 DMQZJ 新达梦前置机
     */
    @TableField("SOURCE_CODE")
    private String sourceCode;

    /**
     * 个体工商户-名称
     */
    @TableField("SELFEMPLOYED_NAME")
    private String selfemployedName;

    /**
     * 个体工商户-类型（01-个人经营 02-家庭经营）
     */
    @TableField("SELFEMPLOYED_TYPE")
    private String selfemployedType;

    /**
     * 个体工商户-组成形式(（字段值（一级） 字段值（二级） 父级字段值)
     */
    @TableField("SELFEMPLOYED_COMPOASE")
    private String selfemployedCompoase;

    /**
     * 个体工商户-经营者
     */
    @TableField("SELFEMPLOYED_MANAGER")
    private String selfemployedManager;

    /**
     * 个体工商户-联系方式
     */
    @TableField("SELFEMPLOYED_CONTACT_WAY")
    private String selfemployedContactWay;

    /**
     * 法人-类型（01-个人经营 02-家庭经营）
     */
    @TableField("PRINCIPAL_TYPE")
    private String principalType;

    /**
     * 法人-地址
     */
    @TableField("COMPANY_ADDRESS")
    private String companyAddress;

    /**
     * 非法人组织-类型（01-个人经营 02-家庭经营）
     */
    @TableField("OTHER_ORGAN_TYPE")
    private String otherOrganType;

    /**
     * 立案文书-承办人名称
     */
    @TableField("UNDERTAKER_NAME")
    private String undertakerName;

    /**
     * 立案文书-承办人意见
     */
    @TableField("UNDERTAKER_OPINION")
    private String undertakerOpinion;

    /**
     * 立案文书-承办人签名时间
     */
    @TableField("UNDERTAKER_DATE")
    private Date undertakerDate;

    /**
     * 立案文书-负责人名称
     */
    @TableField("RESPONSIBLE_NAME")
    private String responsibleName;

    /**
     * 立案文书-负责人意见
     */
    @TableField("RESPONSIBLE_OPINION")
    private String responsibleOpinion;

    /**
     * 立案文书-负责人签名时间
     */
    @TableField("RESPONSIBLE_DATE")
    private Date responsibleDate;

    /**
     * 立案文书-备注
     */
    @TableField("FILING_REMARKS")
    private String filingRemarks;

    /**
     * 立案文书-案件基本情况
     */
    @TableField("CASE_BASE_CONTENT")
    private String caseBaseContent;

    /**
     * 立案文书-承办人ID
     */
    @TableField("UNDERTAKER_ID")
    private String undertakerId;

    /**
     * 数据来源部门id
     */
    @TableField("ORGAN_ID")
    private String organId;

    /**
     * 数据来源部门名称
     */
    @TableField("ORGAN_NAME")
    private String organName;

    /**
     * 是否法制审核（1是，0否）
     */
    @TableField("IS_LEGAL_REVIEW")
    private String isLegalReview;

    @TableField("OTHER_CONTENT")
    private String otherContent;

    /**
     * 非法所得财物明细
     */
    @TableField("CONFISCATE_INCOME_DETAIL")
    private String confiscateIncomeDetail;

    /**
     * 撤销立案日期
     */
    @TableField("REVOKE_REGISTER_DATE")
    private Date revokeRegisterDate;

    /**
     * 撤销立案理由
     */
    @TableField("REVOKE_REGISTER_REASON")
    private String revokeRegisterReason;

    /**
     * 案件终结日期
     */
    @TableField("END_DATE")
    private Date endDate;

    /**
     * 案件终结理由
     */
    @TableField("END_REASON")
    private String endReason;

    /**
     * 内设机构名称
     */
    @TableField("NSJGMC")
    private String NSJGMC;

    /**
     * 内设机构id
     */
    @TableField("NSJGID")
    private String NSJGID;

}