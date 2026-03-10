package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * CaseInfoVo
 *
 * @author shiwei
 * @version 1.0
 * @description 案件查询基本信息
 * @date 2023/2/21 19:53
 */
@Data
public class CaseJtbInfoSimpleVo {
    // 案件ID
    private String caseNum;
    // 案件编号
    private String bdbh;
    // 违法行为编码
    private String illegalActivitiesCode;
    // 违法行为
    private String illegalActivities;
    // 检查开始时间
    private Date checkStartTime;
    // 检查地点
    private String address;
    // 当事人类型编码
    private String partyTypeCode;

    // 检查地点纬度
    private String jcddjwzbwd;
    // 检查地点经度
    private String jcddjwzbjd;
    // 违章事由
    private String wzsy;
    // 处罚方式
    private String punishWay;
    // 处罚方式编码
    private String punishWayCode;
    // 处罚依据
    private String cfYj;
    // 处罚金额
    private Double punisMoney;
    // 处罚决定时间
    private Date punishDecisionTime;
    // 执法人员1姓名
    private String enforcePeople1Name;
    // 执法人员2姓名
    private String enforcePeople2Name;
    // 执法人员1执法证号
    private String enforcePeople1Code;
    // 执法人员2执法证号
    private String enforcePeople2Code;
    // 行业类别编码
    private String industryTypeCode;
    // 行业板块编码
    private String industryCode;
    // 行业类别
    private String industryType;
    // 支队ID
    private String enforceOrganId;
    // 支队名称
    private String enforceOrganName;
    // 当事人名称
    private String dsrmc;
    // 统一社会信用代码
    private String tyshxydm;
    // 法定代表人
    private String fddbr;
    // 单位地址
    private String dwdz;
    // 住所
    private String zs;
    // 当事人证件号码
    private String dsrzjhm;
    // 当事人联系电话
    private String dsrlxdh;
    // 车辆牌号
    private String clph;
    // 案件状态编码
    private String ajztbm;
    // 案件状态
    private String ajzt;
    // 案件类型编码
    private String caseTypeCode;
    // 案件类型
    private String caseType;
    // 执法机构代码
    private String orgId;
    // 执法机构名称
    private String orgName;
    // 案件结果代码
    private String caseResultCode;
    // 案件结果
    private String caseResult;
    // 结案日期
    private Date caseCloseTime;
    // 案由
    private String caseReason;
    // 立案日期
    private Date registerTime;
    // 立案依据
    private String layj;
    // 案件来源
    private String caseSource;
    // 车主名称
    private String czmc;
    // 准驾证号
    private String zjzh;
    // 车辆运输证证件号
    private String clyszjh;
    // 车辆类型-车型
    private String cx;
    // 受案日期 yyyy-MM-dd,用 registerTime
    private Date acceptingDate;
    // 执法领域 根据行业判断
    private String lawArea;
    // 是否经法制审核
    private String ifLegalReview;
    // 法制审核日期
    private Date legalReviewDate;
    // 法制审核意见
    private String legalReviewOpinions;
    // 法制审核人
    private String legalReviewer;
    // 是否存在暂缓或分期缴纳罚款  0
    private String ifHoldover;
    // 罚款缴纳方式 (01)指定银行缴纳、(02)电子执法系统缴纳、(03)现场缴纳
    private String paymentType;
    // 是否组织听证
    private String isHoldHearing;
    // 听证时间
    private Date witnessesTime;
    // 听证结论
    private String conclusionOfHearing;
    // 是否进行了集体讨论
    private String ifDiscuss;
    // 集体讨论日期
    private Date discussionDate;
    // 是否重大案件
    private String ifMajorCase;
    // 当事人是否申请陈述与申辩
    private String isSelfDefence;
    // 是否采取行政强制措施
    private Integer ifEnforcementMeasure;
    // 行政强制措施内容
    private String enforcementMeasure;
    // 案件是否采取强制执行
    private String ifCompulsor;
    // 案件强制执行类型
    private String compulsoryType;
    // 行政处罚种类,同 punishWay
    private String punishmentType;
    // 扣押方式编码 compulsoryType
    private String withholdTypeCode;
    // 扣押方式
    private String withholdType;

    // 需要的
    // 车牌颜色
    private String plateColor;
    // 船舶识别号
    private String identificationNo;
    // 船舶识别号
    private String shipName;
    // 船舶MMSI码
    private String mmsino;
    // 车辆总重
    private Double carWeight;
    // 超限吨数
    private Double overWeight;
    // 车辆长
    private Double carLen;
    // 车辆宽
    private Double carWidth;
    // 车辆高
    private Double carHeight;

    // 所属区域
    private String ssqy;
}
 