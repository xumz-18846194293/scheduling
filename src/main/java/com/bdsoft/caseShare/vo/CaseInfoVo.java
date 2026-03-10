package com.bdsoft.caseShare.vo;

import java.util.Date;

/**
 * CaseInfoVo
 * @description 案件查询基本信息
 * @author shiwei
 * @date 2023/2/21 19:53
 * @version 1.0
 */
public class CaseInfoVo {
    // 案件推送表ID主键
    private String pushId;
    // 案件ID
    private String caseNum;
    // 案件编号
    private String bdbh;
    // 裁量基准编码
    private String clbzbm;
    // 违法行为描述
    private String illegalActivities;
    // 当事人类型编码
    private String partyTypeCode;
    // 检查开始时间
    private Date checkStartTime;
    // 检查地点
    private String address;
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
    // 处罚条款
    private String cftk;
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
    // 不予行政处罚的情形
    private String noPunishment;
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

    public String getPushId() {
        return pushId;
    }

    public void setPushId(String pushId) {
        this.pushId = pushId;
    }

    public String getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(String caseNum) {
        this.caseNum = caseNum;
    }

    public String getBdbh() {
        return bdbh;
    }

    public void setBdbh(String bdbh) {
        this.bdbh = bdbh;
    }

    public String getClbzbm() {
        return clbzbm;
    }

    public void setClbzbm(String clbzbm) {
        this.clbzbm = clbzbm;
    }

    public String getIllegalActivities() {
        return illegalActivities;
    }

    public void setIllegalActivities(String illegalActivities) {
        this.illegalActivities = illegalActivities;
    }

    public String getPartyTypeCode() {
        return partyTypeCode;
    }

    public void setPartyTypeCode(String partyTypeCode) {
        this.partyTypeCode = partyTypeCode;
    }

    public Date getCheckStartTime() {
        return checkStartTime;
    }

    public void setCheckStartTime(Date checkStartTime) {
        this.checkStartTime = checkStartTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getJcddjwzbwd() {
        return jcddjwzbwd;
    }

    public void setJcddjwzbwd(String jcddjwzbwd) {
        this.jcddjwzbwd = jcddjwzbwd;
    }

    public String getJcddjwzbjd() {
        return jcddjwzbjd;
    }

    public void setJcddjwzbjd(String jcddjwzbjd) {
        this.jcddjwzbjd = jcddjwzbjd;
    }

    public String getWzsy() {
        return wzsy;
    }

    public void setWzsy(String wzsy) {
        this.wzsy = wzsy;
    }

    public String getPunishWay() {
        return punishWay;
    }

    public void setPunishWay(String punishWay) {
        this.punishWay = punishWay;
    }

    public String getPunishWayCode() {
        return punishWayCode;
    }

    public void setPunishWayCode(String punishWayCode) {
        this.punishWayCode = punishWayCode;
    }

    public String getCftk() {
        return cftk;
    }

    public void setCftk(String cftk) {
        this.cftk = cftk;
    }

    public Double getPunisMoney() {
        return punisMoney;
    }

    public void setPunisMoney(Double punisMoney) {
        this.punisMoney = punisMoney;
    }

    public Date getPunishDecisionTime() {
        return punishDecisionTime;
    }

    public void setPunishDecisionTime(Date punishDecisionTime) {
        this.punishDecisionTime = punishDecisionTime;
    }

    public String getEnforcePeople1Name() {
        return enforcePeople1Name;
    }

    public void setEnforcePeople1Name(String enforcePeople1Name) {
        this.enforcePeople1Name = enforcePeople1Name;
    }

    public String getEnforcePeople2Name() {
        return enforcePeople2Name;
    }

    public void setEnforcePeople2Name(String enforcePeople2Name) {
        this.enforcePeople2Name = enforcePeople2Name;
    }

    public String getEnforcePeople1Code() {
        return enforcePeople1Code;
    }

    public void setEnforcePeople1Code(String enforcePeople1Code) {
        this.enforcePeople1Code = enforcePeople1Code;
    }

    public String getEnforcePeople2Code() {
        return enforcePeople2Code;
    }

    public void setEnforcePeople2Code(String enforcePeople2Code) {
        this.enforcePeople2Code = enforcePeople2Code;
    }

    public String getIndustryTypeCode() {
        return industryTypeCode;
    }

    public void setIndustryTypeCode(String industryTypeCode) {
        this.industryTypeCode = industryTypeCode;
    }

    public String getIndustryCode() {
        return industryCode;
    }

    public void setIndustryCode(String industryCode) {
        this.industryCode = industryCode;
    }

    public String getIndustryType() {
        return industryType;
    }

    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public String getEnforceOrganId() {
        return enforceOrganId;
    }

    public void setEnforceOrganId(String enforceOrganId) {
        this.enforceOrganId = enforceOrganId;
    }

    public String getEnforceOrganName() {
        return enforceOrganName;
    }

    public void setEnforceOrganName(String enforceOrganName) {
        this.enforceOrganName = enforceOrganName;
    }

    public String getDsrmc() {
        return dsrmc;
    }

    public void setDsrmc(String dsrmc) {
        this.dsrmc = dsrmc;
    }

    public String getTyshxydm() {
        return tyshxydm;
    }

    public void setTyshxydm(String tyshxydm) {
        this.tyshxydm = tyshxydm;
    }

    public String getFddbr() {
        return fddbr;
    }

    public void setFddbr(String fddbr) {
        this.fddbr = fddbr;
    }

    public String getDwdz() {
        return dwdz;
    }

    public void setDwdz(String dwdz) {
        this.dwdz = dwdz;
    }

    public String getZs() {
        return zs;
    }

    public void setZs(String zs) {
        this.zs = zs;
    }

    public String getDsrzjhm() {
        return dsrzjhm;
    }

    public void setDsrzjhm(String dsrzjhm) {
        this.dsrzjhm = dsrzjhm;
    }

    public String getDsrlxdh() {
        return dsrlxdh;
    }

    public void setDsrlxdh(String dsrlxdh) {
        this.dsrlxdh = dsrlxdh;
    }

    public String getClph() {
        return clph;
    }

    public void setClph(String clph) {
        this.clph = clph;
    }

    public String getAjztbm() {
        return ajztbm;
    }

    public void setAjztbm(String ajztbm) {
        this.ajztbm = ajztbm;
    }

    public String getAjzt() {
        return ajzt;
    }

    public void setAjzt(String ajzt) {
        this.ajzt = ajzt;
    }

    public String getCaseTypeCode() {
        return caseTypeCode;
    }

    public void setCaseTypeCode(String caseTypeCode) {
        this.caseTypeCode = caseTypeCode;
    }

    public String getCaseType() {
        return caseType;
    }

    public void setCaseType(String caseType) {
        this.caseType = caseType;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getCaseResultCode() {
        return caseResultCode;
    }

    public void setCaseResultCode(String caseResultCode) {
        this.caseResultCode = caseResultCode;
    }

    public String getCaseResult() {
        return caseResult;
    }

    public void setCaseResult(String caseResult) {
        this.caseResult = caseResult;
    }

    public Date getCaseCloseTime() {
        return caseCloseTime;
    }

    public void setCaseCloseTime(Date caseCloseTime) {
        this.caseCloseTime = caseCloseTime;
    }

    public String getCaseReason() {
        return caseReason;
    }

    public void setCaseReason(String caseReason) {
        this.caseReason = caseReason;
    }

    public Date getRegisterTime() {
        return registerTime;
    }

    public void setRegisterTime(Date registerTime) {
        this.registerTime = registerTime;
    }

    public String getLayj() {
        return layj;
    }

    public void setLayj(String layj) {
        this.layj = layj;
    }

    public String getCaseSource() {
        return caseSource;
    }

    public void setCaseSource(String caseSource) {
        this.caseSource = caseSource;
    }

    public String getCzmc() {
        return czmc;
    }

    public void setCzmc(String czmc) {
        this.czmc = czmc;
    }

    public String getZjzh() {
        return zjzh;
    }

    public void setZjzh(String zjzh) {
        this.zjzh = zjzh;
    }

    public String getClyszjh() {
        return clyszjh;
    }

    public void setClyszjh(String clyszjh) {
        this.clyszjh = clyszjh;
    }

    public String getCx() {
        return cx;
    }

    public void setCx(String cx) {
        this.cx = cx;
    }

    public Date getAcceptingDate() {
        return acceptingDate;
    }

    public void setAcceptingDate(Date acceptingDate) {
        this.acceptingDate = acceptingDate;
    }

    public String getLawArea() {
        return lawArea;
    }

    public void setLawArea(String lawArea) {
        this.lawArea = lawArea;
    }

    public Integer getIfEnforcementMeasure() {
        return ifEnforcementMeasure;
    }

    public void setIfEnforcementMeasure(Integer ifEnforcementMeasure) {
        this.ifEnforcementMeasure = ifEnforcementMeasure;
    }

    public String getEnforcementMeasure() {
        return enforcementMeasure;
    }

    public void setEnforcementMeasure(String enforcementMeasure) {
        this.enforcementMeasure = enforcementMeasure;
    }

    public String getNoPunishment() {
        return noPunishment;
    }

    public void setNoPunishment(String noPunishment) {
        this.noPunishment = noPunishment;
    }

    public String getPunishmentType() {
        return punishmentType;
    }

    public void setPunishmentType(String punishmentType) {
        this.punishmentType = punishmentType;
    }

    public String getIfMajorCase() {
        return ifMajorCase;
    }

    public void setIfMajorCase(String ifMajorCase) {
        this.ifMajorCase = ifMajorCase;
    }

    public String getIfLegalReview() {
        return ifLegalReview;
    }

    public void setIfLegalReview(String ifLegalReview) {
        this.ifLegalReview = ifLegalReview;
    }

    public Date getLegalReviewDate() {
        return legalReviewDate;
    }

    public void setLegalReviewDate(Date legalReviewDate) {
        this.legalReviewDate = legalReviewDate;
    }

    public String getLegalReviewOpinions() {
        return legalReviewOpinions;
    }

    public void setLegalReviewOpinions(String legalReviewOpinions) {
        this.legalReviewOpinions = legalReviewOpinions;
    }

    public String getLegalReviewer() {
        return legalReviewer;
    }

    public void setLegalReviewer(String legalReviewer) {
        this.legalReviewer = legalReviewer;
    }

    public String getIfDiscuss() {
        return ifDiscuss;
    }

    public void setIfDiscuss(String ifDiscuss) {
        this.ifDiscuss = ifDiscuss;
    }

    public Date getDiscussionDate() {
        return discussionDate;
    }

    public void setDiscussionDate(Date discussionDate) {
        this.discussionDate = discussionDate;
    }

    public String getIsSelfDefence() {
        return isSelfDefence;
    }

    public void setIsSelfDefence(String isSelfDefence) {
        this.isSelfDefence = isSelfDefence;
    }

    public String getIsHoldHearing() {
        return isHoldHearing;
    }

    public void setIsHoldHearing(String isHoldHearing) {
        this.isHoldHearing = isHoldHearing;
    }

    public Date getWitnessesTime() {
        return witnessesTime;
    }

    public void setWitnessesTime(Date witnessesTime) {
        this.witnessesTime = witnessesTime;
    }

    public String getConclusionOfHearing() {
        return conclusionOfHearing;
    }

    public void setConclusionOfHearing(String conclusionOfHearing) {
        this.conclusionOfHearing = conclusionOfHearing;
    }

    public String getIfHoldover() {
        return ifHoldover;
    }

    public void setIfHoldover(String ifHoldover) {
        this.ifHoldover = ifHoldover;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getIfCompulsor() {
        return ifCompulsor;
    }

    public void setIfCompulsor(String ifCompulsor) {
        this.ifCompulsor = ifCompulsor;
    }

    public String getCompulsoryType() {
        return compulsoryType;
    }

    public void setCompulsoryType(String compulsoryType) {
        this.compulsoryType = compulsoryType;
    }

    public String getPlateColor() {
        return plateColor;
    }

    public void setPlateColor(String plateColor) {
        this.plateColor = plateColor;
    }

    public String getIdentificationNo() {
        return identificationNo;
    }

    public void setIdentificationNo(String identificationNo) {
        this.identificationNo = identificationNo;
    }

    public String getShipName() {
        return shipName;
    }

    public void setShipName(String shipName) {
        this.shipName = shipName;
    }

    public String getMmsino() {
        return mmsino;
    }

    public void setMmsino(String mmsino) {
        this.mmsino = mmsino;
    }

    public Double getCarWeight() {
        return carWeight;
    }

    public void setCarWeight(Double carWeight) {
        this.carWeight = carWeight;
    }

    public Double getOverWeight() {
        return overWeight;
    }

    public void setOverWeight(Double overWeight) {
        this.overWeight = overWeight;
    }

    public Double getCarLen() {
        return carLen;
    }

    public void setCarLen(Double carLen) {
        this.carLen = carLen;
    }

    public Double getCarWidth() {
        return carWidth;
    }

    public void setCarWidth(Double carWidth) {
        this.carWidth = carWidth;
    }

    public Double getCarHeight() {
        return carHeight;
    }

    public void setCarHeight(Double carHeight) {
        this.carHeight = carHeight;
    }

    public String getWithholdTypeCode() {
        return withholdTypeCode;
    }

    public void setWithholdTypeCode(String withholdTypeCode) {
        this.withholdTypeCode = withholdTypeCode;
    }

    public String getWithholdType() {
        return withholdType;
    }

    public void setWithholdType(String withholdType) {
        this.withholdType = withholdType;
    }

    public CaseInfoVo() {
    }
}
 