package com.bdsoft.addressTranslation.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 处罚案件信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PUNISH_CASE_INFO")
public class PunishCaseInfoZh implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 案件ID
     */
    @TableId("case_id")
    private Integer caseId;

    /**
     * 案件编号
     */
    private String caseNum;

    /**
     * 案件来源编号
     */
    private String caseSourceCode;

    /**
     * 案件来源
     */
    private String caseSource;

    /**
     * 案件类型编码
     */
    private String caseTypeCode;

    /**
     * 案件类型
     */
    private String caseType;

    /**
     * 投诉单号
     */
    private String complaintNum;

    /**
     * 投诉类型编码
     */
    private String complaintTypeCode;

    /**
     * 交接单
     */
    private String handoverNum;

    /**
     * 检查单号
     */
    private String checkNum;

    /**
     * 检查开始时间
     */
    private String checkStartTime;

    /**
     * 检查结束时间
     */
    private String checkEndTime;

    /**
     * 检查省
     */
    private String checkProvince;

    /**
     * 检查市
     */
    private String checkCity;

    /**
     * 检查区
     */
    private String checkArea;

    /**
     * 检查街道
     */
    private String checkStreet;

    /**
     * 详细地址
     */
    private String address;

    /**
     * 行业编码
     */
    private String industryCode;

    /**
     * 行业名称
     */
    private String industryName;

    /**
     * 行业类别编码
     */
    private String industryTypeCode;

    /**
     * 行业类别
     */
    private String industryType;

    /**
     * 处罚时间
     */
    private String punishTime;

    /**
     * 案发位置
     */
    private String caseAddress;

    /**
     * 违法行为
     */
    @TableField("Illegal_activities")
    private String illegalActivities;

    /**
     * 违法情形
     */
    @TableField("Illegal_situation")
    private String illegalSituation;

    /**
     * 违法行为编码(确认后)
     */
    @TableField("Illegal_activities_code")
    private String illegalActivitiesCode;

    /**
     * 违法情形编码(确认后)
     */
    @TableField("Illegal_situation_code")
    private String illegalSituationCode;

    /**
     * 职权编号
     */
    private String powersNum;

    /**
     * 职权名称
     */
    private String powersName;

    /**
     * 处罚方式
     */
    private String punishWay;

    /**
     * 处罚金额
     */
    private Integer punisMoney;

    /**
     * 缴款核对方式
     */
    private String paymentCheckType;

    /**
     * 缴款核对时间
     */
    private String paymentCheckTime;

    /**
     * 缴款信息发送时间
     */
    private String paymentSendTime;

    /**
     * 归档编号
     */
    private String fileNum;

    /**
     * 结案时间
     */
    private String caseCloseTime;

    /**
     * 处罚决定书时间
     */
    private String punishDecisionWordTime;

    /**
     * 录入时间
     */
    private String inputTime;

    /**
     * 放车时间（未明确）
     */
    private String releaseCarTime;

    /**
     * 非税发送时间
     */
    private String unTaxTime;

    /**
     * 银行到账时间
     */
    private String arrivalTime;

    /**
     * 处罚决定时间
     */
    private String punishDecisionTime;

    /**
     * 执法机构ID
     */
    private String enforceOrganId;

    /**
     * 执法机构名称
     */
    private String enforceOrganName;

    /**
     * 执法大队ID
     */
    private String enforceOrgan1Id;

    /**
     * 执法大队名称
     */
    private String enforceOrgan1Name;

    /**
     * 执法分队ID
     */
    private String enforceOrgan2Id;

    /**
     * 执法分队名称
     */
    private String enforceOrgan2Name;

    /**
     * 当事人类型编码
     */
    private String partyTypeCode;

    /**
     * 当事人类型
     */
    private String partyType;

    /**
     * 当时人信息（json）
     */
    private String partyInfo;

    /**
     * 录机超时编码
     */
    private String recorderCode;

    /**
     * 扣押超时编码
     */
    private String withholdCode;

    /**
     * 跨区执法编码
     */
    private String crossCode;

    /**
     * 自由裁量权编码
     */
    private String freeCode;

    /**
     * 听证编码
     */
    private String hearCode;

    /**
     * 听证
     */
    private String hear;

    /**
     * 是否集体讨论
     */
    private String isDiscuss;

    /**
     * 案件移交编码【移送类文书】
     */
    private String caseHandoverNum;

    /**
     * 案件移交
     */
    private String caseHandover;

    /**
     * 基础信息是否修改标识
     */
    private String infoChangeCode;

    /**
     * 暂扣方式编码
     */
    private String withholdTypeCode;

    /**
     * 暂扣方式
     */
    private String withholdType;

    /**
     * 扣押内容编码
     */
    private String withholdContentCode;

    /**
     * 扣押内容
     */
    private String withholdContent;

    /**
     * 扣押开始时间
     */
    private String withholdStartTime;

    /**
     * 第一次扣押结束时间
     */
    private String withholdEndTime;

    /**
     * 延长扣押开始时间
     */
    private String extendStartTime;

    /**
     * 延长扣押结束时间
     */
    private String extendEndTime;

    /**
     * 实际结束时间
     */
    private String actualEndTime;

    /**
     * 存放状态
     */
    private String isDelete;

    /**
     * 最终检查结论(1合格，2不合格)
     */
    private String conclusion;

    /**
     * 检查结果(1：合格；2：不合格)
     */
    private String checkResult;

    /**
     * 案件结果
     */
    private String caseResult;

    /**
     * 案由
     */
    private String caseReason;

    /**
     * 车辆类型编码
     */
    private String carTypeCloneCode;

    /**
     * 车辆类型
     */
    private String carTypeClone;

    /**
     * 检查区域
     */
    private String carCheckArea;

    /**
     * 出发地
     */
    private String carStartArea;

    /**
     * 目的地
     */
    private String carEndArea;

    /**
     * 停车场
     */
    private String carPark;

    /**
     * 执法人员ID
     */
    private String enforcePeopleId;

    /**
     * 执法人员
     */
    private String enforcePeopleName;

    /**
     * 车辆检查地点
     */
    private String carCheckAddress;

    /**
     * 车辆出发地点
     */
    private String carStartAddress;

    /**
     * 车辆目的地点
     */
    private String carEndAddress;

    /**
     * 渣土车编码
     */
    private String carTypeMuckCode;

    /**
     * 渣土车
     */
    private String carTypeMuck;

    /**
     * 是否不予立案(1:是;2:否)
     */
    private String isNofilling;

    /**
     * 是否销案
     */
    @TableField("is_cancelCase")
    private String isCancelcase;

    /**
     * 违章行为x
     */
    private String wzxwx;

    /**
     * 违章行为
     */
    private String wzxw;

    /**
     * 执法机构编号
     */
    private String orgId;

    /**
     * 执法机构名称
     */
    private String orgName;

    /**
     * 检查情况
     */
    private String jcqk;

    /**
     * 违章事由
     */
    private String wzsy;

    /**
     * 是否有询问笔录(1-是/0-否)
     */
    private String sfyxwbl;

    /**
     * 是否有先行登记物品(1-是/0-否)
     */
    private String sfyxxdjwp;

    /**
     * 是否有通知书(1-是/0-否)
     */
    private String sfytzs;

    /**
     * 操作人员编号
     */
    private String operateId;

    /**
     * 操作时间
     */
    private String operateDate;

    /**
     * 交管处出动人数
     */
    private String jgcdrs;

    /**
     * 公安出动人数
     */
    private String gacdrs;

    /**
     * 工商出动人数
     */
    private String gscdrs;

    /**
     * 本队出动人数
     */
    private String bdcdrs;

    /**
     * 三轮
     */
    private String sl;

    /**
     * 其他
     */
    private String qt;

    /**
     * 中队编号
     */
    private String zdbh;

    /**
     * 中队名称
     */
    private String zhongdmc;

    /**
     * 法人代表
     */
    private String frdb;

    /**
     * 表单编号
     */
    private String bdbh;

    /**
     * 车辆使用人性质
     */
    private String clsyrxz;

    /**
     * 先行登记保存内容
     */
    private String xxdjbcnr;

    /**
     * 是否隐藏(1-是/0-否)
     */
    private String sfyc;

    /**
     * 所属区域
     */
    private String ssqy;

    /**
     * 道路运输证号
     */
    private String dlyszh;

    /**
     * 同步标志
     */
    private String tbbz;

    /**
     * 案件状态
     */
    private String ajzt;

    /**
     * 创建时间
     */
    private String cjsj;

    /**
     * 修改时间
     */
    private String xgsj;

    /**
     * 违章人签字
     */
    private String wzrqz;

    /**
     * 案件状态编码
     */
    private String ajztbm;

    /**
     * 处罚方式编码
     */
    private String punishWayCode;

    /**
     * 案件结果编码
     */
    private String caseResultCode;

    /**
     * 系统code
     */
    private String sysCode;

    /**
     * 系统名称
     */
    private String sysName;

    /**
     * 立案时间
     */
    private String registerTime;

    /**
     * 裁量标准
     */
    private String clbz;

    /**
     * 强制日期
     */
    private String mandatoryTime;

    /**
     * 归档日期
     */
    private String archiveTime;

    /**
     * 是否结案(1:是;2:否)
     */
    @TableField("is_caseClosed")
    private String isCaseclosed;

    /**
     * 是否未结案(1:是;2:否)
     */
    @TableField("is_noCaseClosed")
    private String isNocaseclosed;

    /**
     * 是否强制案件
     */
    @TableField("is_compulsoryCase")
    private String isCompulsorycase;

    /**
     * 是否扣押期满(1:是;2:否)
     */
    @TableField("is_seizureTime")
    private String isSeizuretime;

    /**
     * 是否不予处罚结案(1:是;2:否)
     */
    @TableField("is_penaltyCaseClosed")
    private String isPenaltycaseclosed;

    /**
     * 是否撤销立案(1:是;2:否)
     */
    @TableField("is_revokeCase")
    private String isRevokecase;

    /**
     * 是否复议(1:是;2:否)
     */
    private String isReconsideration;

    /**
     * 跨省载客黑车编码
     */
    private String carTypeBlackCode;

    /**
     * 跨省载客黑车
     */
    private String carTypeBlack;

    /**
     * 冷链运输编码
     */
    private String carTypeColdCode;

    /**
     * 冷链运输
     */
    private String carTypeCold;

    /**
     * 行政强制代码
     */
    private String handleMethodCode;

    /**
     * 行政强制
     */
    private String handleMethod;

    /**
     * 扣押期满
     */
    private String seizureTime;

    /**
     * 先行登记时间
     */
    private String firstRegisterTime;

    /**
     * 实施扣押时间
     */
    private String implementSeizeTime;

    /**
     * 实施查封时间
     */
    private String implementSeizedTime;

    /**
     * 强制卸载时间
     */
    private String mandatoryUninstallTime;

    /**
     * 强制脱离时间
     */
    private String mandatoryDetachTime;

    /**
     * 强制拆除时间
     */
    private String mandatoryRemoveTime;

    /**
     * 代履行时间
     */
    private String substituteTime;

    /**
     * 立即代履行时间
     */
    private String immediatelySubstituteTime;

    /**
     * 裁量基准编号
     */
    private String discretionDatumNum;

    /**
     * 暂扣日期
     */
    private String suspendedTime;

    /**
     * 暂扣车种类
     */
    private String carSuspendedType;

    /**
     * 复议编码
     */
    private String reconsiderationCode;

    /**
     * 复议
     */
    private String reconsideration;

    /**
     * 暂扣内容
     */
    private String suspendedContent;

    /**
     * 处罚措施
     */
    private String penalties;

    /**
     * 不予处罚时间
     */
    @TableField("penaltyCase_time")
    private String penaltycaseTime;

    /**
     * 不予立案时间
     */
    private String nofillingTime;

    /**
     * 撤销立案时间
     */
    @TableField("revokeCase_time")
    private String revokecaseTime;

    /**
     * 销案日期
     */
    @TableField("cancelCase_time")
    private String cancelcaseTime;

    /**
     * 听证日期
     */
    private String hearTime;

    /**
     * 复议日期
     */
    private String reconsiderationTime;

    /**
     * 集体讨论时间
     */
    private String discussTime;

    /**
     * 基础信息是否修改标识
     */
    @TableField("infoChange_time")
    private String infochangeTime;

    /**
     * 保存地点编码
     */
    @TableField("BCDDBM")
    private String bcddbm;

    /**
     * 保存地点
     */
    @TableField("BCDD")
    private String bcdd;

    /**
     * 客运类型编码
     */
    @TableField("KYLXBM")
    private String kylxbm;

    /**
     * 客运类型
     */
    @TableField("KYLX")
    private String kylx;

    /**
     * 强制措施种类编码
     */
    @TableField("QZCSZLBM")
    private String qzcszlbm;

    /**
     * 强制措施种类
     */
    @TableField("QZCSZL")
    private String qzcszl;

    /**
     * 强制保存状态编码
     */
    @TableField("QZBCZTBM")
    private String qzbcztbm;

    /**
     * 强制保存状态
     */
    @TableField("QZBCZT")
    private String qzbczt;

    /**
     * 权利告知
     */
    @TableField("QLGZ")
    private String qlgz;

    /**
     * 缴款书送达
     */
    @TableField("JKSSD")
    private String jkssd;

    /**
     * 先登7日未处理
     */
    @TableField("XDQRWCL")
    private String xdqrwcl;

    /**
     * 办案期限提示
     */
    @TableField("BAQXTS")
    private String baqxts;

    /**
     * 先登保存结果编码
     */
    @TableField("XDBCJGBM")
    private String xdbcjgbm;

    /**
     * 先登保存结果
     */
    @TableField("XDBCJG")
    private String xdbcjg;

    /**
     * 驾驶员所属地
     */
    @TableField("JSRSSD")
    private String jsrssd;

    /**
     * 强制执法
     */
    private String enforcement;

    /**
     * 双公示上传
     */
    private String doublePublicityUpload;

    /**
     * 未戴口罩
     */
    @TableField("WDKZ")
    private String wdkz;

    /**
     * 终止调查案件日期
     */
    private String surveyStopTime;

    /**
     * 经责令改正案件日期
     */
    private String correctUpdateTime;

    /**
     * 终止调查案件
     */
    private String surveyStop;

    /**
     * 经责令改正案件
     */
    private String correctUpdate;

    /**
     * 案件编号（旧版）
     */
    @TableField("OLD_AJBH")
    private String oldAjbh;

    /**
     * 从业资格证号
     */
    private String cyzgzh;

    /**
     * 非公标(1:是;2:否)
     */
    @TableField("FGB")
    private String fgb;

    /**
     * 公道口(1:是;2否)
     */
    @TableField("GDK")
    private String gdk;

    /**
     * 占掘路(1:是;2否)
     */
    @TableField("ZJL")
    private String zjl;

    /**
     * 穿跨埋(1:是;2否)
     */
    @TableField("CKM")
    private String ckm;

    /**
     * 井盖(1:是;2否)
     */
    @TableField("JG")
    private String jg;

    /**
     * 二级案件来源编号
     */
    private String caseSourceCode2;

    /**
     * 二级案件来源
     */
    private String caseSource2;

    /**
     * 送达编码
     */
    @TableField("SDZTBM")
    private String sdztbm;

    /**
     * 送达
     */
    @TableField("SDZT")
    private String sdzt;

    /**
     * 检查情况编码
     */
    private String jcqkbm;

    /**
     * 是否疫情执法检查(1-是/0-否)
     */
    @TableField("YQZFJC")
    private String yqzfjc;

    /**
     * 是否疫情执法检查名称(1-是/0-否)
     */
    @TableField("YQZFJCMC")
    private String yqzfjcmc;

    /**
     * 暂扣车种类
     */
    private String carSuspendedTypeCode;

    /**
     * 暂扣内容
     */
    private String suspendedContentCode;

    /**
     * 是否不予立案案件(1-是/0-否)
     */
    @TableField("SFBYLA")
    private String sfbyla;

    /**
     * 是否销案案件(1-是/0-否)
     */
    @TableField("SFXA")
    private String sfxa;

    /**
     * 是否终止调查案件(1-是/0-否)
     */
    @TableField("SFZZDC")
    private String sfzzdc;

    /**
     * 是否经责令改正案件(1-是/0-否)
     */
    @TableField("SFJZLZG")
    private String sfjzlzg;

    /**
     * 是否经责令改正后改正合格案件(1-是/0-否)
     */
    @TableField("SFJZLZGHG")
    private String sfjzlzghg;

    /**
     * 是否撤销案件(1-是/0-否)
     */
    @TableField("SFCX")
    private String sfcx;

    /**
     * 是否作出处罚案件(1-是/0-否)
     */
    @TableField("SFZCCF")
    private String sfzccf;

    /**
     * 是否经补充调查后作出处罚案件(1-是/0-否)
     */
    @TableField("SFJBCDCZCCF")
    private String sfjbcdczccf;

    /**
     * 执法人员1ID
     */
    private String enforcePeople1Id;

    /**
     * 执法人员1名称
     */
    private String enforcePeople1Name;

    /**
     * 执法人员2ID
     */
    private String enforcePeople2Id;

    /**
     * 执法人员2名称
     */
    private String enforcePeople2Name;

    /**
     * 是否采取先行登记保存措施(1-是/0-否)
     */
    @TableField("SFCQXXDJBCCS")
    private String sfcqxxdjbccs;

    /**
     * 是否采取强制措施(1-是/0-否)
     */
    @TableField("SFCQQZCS")
    private String sfcqqzcs;

    /**
     * 听证状态编码
     */
    private String hearStatusCode;

    /**
     * 听证状态
     */
    private String hearStatus;

    /**
     * 所属重点区域
     */
    @TableField("SSZDQY")
    private String sszdqy;

    /**
     * 检查地点经纬度经度
     */
    @TableField("JCDDJWZBJD")
    private String jcddjwzbjd;

    /**
     * 检查地点经纬度纬度
     */
    @TableField("JCDDJWZBWD")
    private String jcddjwzbwd;

    /**
     * 违法行为编码（新）
     */
    @TableField("NEW_WFXW_CODE")
    private String newWfxwCode;

    /**
     * 违法情形编码（新）
     */
    @TableField("NEW_WFQX_CODE")
    private String newWfqxCode;

    /**
     * 督察员所属机构ID
     */
    @TableField("DCYSSJGID")
    private String dcyssjgid;

    /**
     * 检查案件ID
     */
    @TableField("CHECK_CASE_ID")
    private String checkCaseId;

    /**
     * 裁量基准编码
     */
    private String clbzbm;

    /**
     * 组名称
     */
    @TableField("ZMC")
    private String zmc;

    /**
     * 最新组名称
     */
    @TableField("NEW_ZMC")
    private String newZmc;

    /**
     * 机构路径
     */
    @TableField("DEPT_PATH")
    private String deptPath;

    /**
     * 上传经信局
     */
    @TableField("SCJXJ")
    private String scjxj;

    /**
     * 执法人员1编号
     */
    private String enforcePeople1Code;

    /**
     * 执法人员2编号
     */
    private String enforcePeople2Code;

    /**
     * 文书编号
     */
    @TableField("WSBH")
    private String wsbh;

    @TableField("CASE_ID_GX")
    private String caseIdGx;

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

    @TableField("WFSYFLFG")
    private String wfsyflfg;

    @TableField("CFGSQX_CF")
    private String cfgsqxCf;

    @TableField("MSFF_MONEY")
    private BigDecimal msffMoney;

    @TableField("WFXWFL_CF")
    private String wfxwflCf;

    @TableField("SDGSQX_CF")
    private String sdgsqxCf;

    @TableField("NEED_TO_BUREAU")
    private String needToBureau;

    @TableField("IS_TRANSFORMATION")
    private String  isTransformation;
    @TableField("TYPE")
    private String  type;
}
