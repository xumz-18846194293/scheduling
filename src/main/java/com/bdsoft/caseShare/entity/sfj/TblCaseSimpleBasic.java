package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @author shiwei
 * @TableName TBL_CASE_SIMPLE_BASIC
 */
@TableName(value ="TBL_CASE_SIMPLE_BASIC")
@Data
public class TblCaseSimpleBasic implements Serializable {
    /**
     * 主键
     */
    private String id;

    /**
     * 与主表关联的CASE_ID
     */
    @TableId
    private String caseCode;

    // 业务字段start

    /**
     * 案件所属主体，必填
     */
    private String subjectId;

    /**
     * 案件所属机构，必填
     */
    private String departmentId;

    /**
     * 执法检查日期	必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     */
    private Date enforcementDate;

    /**
     * 登记日期	必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     */
    private Date registrantDate;

    /**
     * 立案日期	必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     */
    private Date filingDate;

    /**
     * 结案日期	必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     */
    private Date closedDate;

    /**
     * 登记人	必填
     */
    private String registrant;

    /**
     * 案件名称
     */
    private String name;

    /**
     * 当事人类型，1	个人
     * 2	法人
     * 3	非法人组织
     * 4	个体工商户
     * 9	其他
     */
    private Integer partyType;

    /**
     * 个人-姓名	当 partyType 为 1 时必填
     */
    private String citizenName;

    /**
     * 个人-联系方式
     */
    private String contactPhoneCitizen;

    /**
     * 个人-证件类型（参考6.2）	当 partyType 为 1 时必填
     * 01	居民身份证
     * 02	驾驶证
     * 03	护照
     * 04	港澳居民来往内地通行证
     * 05	台湾居民来往大陆通行证
     * 06	军官证
     * 07	士兵证
     * 99	其他
     */
    private String citizenCardType;

    /**
     * 个人-证件号码	当 partyType 为 1 时必填
     */
    private String citizenCardCode;

    /**
     * 个人-性别（参考6.3）	当 partyType 为 1 时必填
     * 1	 男
     * 2	 女
     */
    private Integer citizenSex;

    /**
     * 个人-住址	当 partyType 为 1 时必填
     */
    private String citizenAddress;

    /**
     * 公民单位
     */
    private String citizenCompany;

    /**
     * 个体工商户-统一社会信用代码	当 partyType 为 4 时必填
     */
    private String selfemployedCharteredCode;

    /**
     * 个体工商户-经营场所	当 partyType 为 4 时必填
     */
    private String selfemployedAddress;

    /**
     * 个体工商户-名称	当 partyType 为 4 时必填
     */
    private String selfemployedName;
    /**
     * 个体工商户-类型（参考6.5）	当 partyType 为 4 时必填
     * 当无二级字段值，可直接输入一级字段值；
     * 当所选类型存在二级，此字段必须输入二级字段值，无需输入一级字段值
     */
    private String selfemployedType;
    /**
     * 个体工商户-组成形式（参考6.4）	当 partyType 为 4 时必填
     * 01	 个人经营
     * 02	 家庭经营
     */
    private String selfemployedCompoase;
    /**
     * 个体工商户-经营者	当 partyType 为 4 时必填
     */
    private String selfemployedManager;
    /**
     * 个体工商户-联系方式
     */
    private String selfemployedContactWay;

    /**
     * 法人-姓名	当 partyType 为 2 时必填
     */
    private String principal;

    /**
     * 法人-统一社会信用代码	当 partyType 为 2 时必填
     */
    private String organizationCode;

    /**
     * 法人-联系电话（法人或其他组织）
     */
    private String contactPhoneLegalperson;

    /**
     * 法人-单位名称	当 partyType 为 2 时必填
     */
    private String companyName;

    /**
     * 法人-类型（参考6.5）	当 partyType 为 2 时必填
     */
    private String principalType;
    /**
     * 法人-地址	当 partyType 为 2 时必填
     */
    private String address;

    /**
     * 非法人组织-负责人姓名	当 partyType 为 3 时必填
     */
    private String otherOrganName;

    /**
     * 非法人组织-联系方式
     */
    private String otherOrganPhoneNum;

    /**
     * 非法人组织-机构名称	当 partyType 为 3 时必填
     */
    private String otherOrganCompanyName;

    /**
     * 非法人组织-统一社会信用代码	当 partyType 为 3 时必填
     */
    private String otherOrganCode;

    /**
     * 非法人组织-地址	当 partyType 为 3 时必填
     */
    private String otherOrganAddress;

    /**
     * 非法人组织-类型（参考6.5）	当 partyType 为 3 时必填
     */
    private String otherOrganType;

    /**
     *是否作出处罚	必填（1是,2否）
     */
    private Integer isPunishment;

    /**
     * 是否警告	必填(1是、0否)
     */
    private Integer isWarn;

    /**
     * 是否罚款	必填(1是、0否)
     */
    private Integer isFine;

    /**
     * 罚款金额	行政处罚方式为罚款时，罚款金额（fineSum）不可为空或0
     */
    private BigDecimal fineSum;

    /**
     * (0 :轻微违法无危害后果；1:初次违法危害后果轻微)	当isPunishment为2时必填
     */
    private Integer administration;

    /**
     * 案件是否推送“互联网+监管”系统(1是0否)	必填
     */
    private Integer isInternet;

    /**
     * 案件是否推送经信局系统(1是0否)	必填
     */
    private Integer isBureau;

    /**
     * 案件是否已经推送到“互联网+监管”系统(1是0否)	必填
     */
    private Integer isInterentTrueFalse;

    /**
     * 案件是否已经推送到经信局系统(1是0否)	必填
     */
    private Integer isBureauTrueFalse;

    /**
     * 是否移动端办理案件(1是0否)	必填
     */
    private Integer isMobile;

    /**
     * 移动端设备号	当isMobile为1时，移动端设备号必填
     */
    private String mobileNo;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 处罚决定书文号	当isPunishment为1时必填，并且处罚决定书文号不能重复
     */
    private String punishmentCode;

    /**
     * 处罚决定书日期	当isPunishment为1时必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     */
    private Date punishmentDate;

    /**
     * 处罚执行日期 	当isPunishment为1时必填,格式 yyyy-MM-dd，不能超过当前日期
     */
    private Date punishDecisionExecutDate;

    // 业务字段end

    // 非业务字段start

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 数据来源，０系统录入１前置机导入
     */
    private Integer dataSource;

    /**
     * 数据删除标识，０未删除１已删除
     */
    private Integer isDelete;

    /**
     * 插入新记录时的系统时间
     */
    private Date updateDate;

    /**
     * 执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     */
    private String updateFlag;

    /**
     * true表示法制办接收成功，false失败。执法单位插入或更新记录时直接设为空
     */
    private String retFlag;

    /**
     * 失败原因描述。执法单位插入或更新记录时直接设为空
     */
    private String retDes;

    /**
     * 组织机构代码类型
     * 长度为2
     * 01：组织机构代码 02：营业执照注册码03：统一社会信用代码
     */
    private String organizationCodeType;

    /**
     * RET_FLAG和RET_DES状态更新的最后时间。执法单位插入或更新记录时直接设为空
     */
    private Date retTime;
    private String modifiedFlag;
    private Date modifiedTime;
    private Integer infoSource;
    private String sourceCode;
    // 非业务字段end

    /**
     *数据来源部门id
     */
    private String organId;

    /**
     *数据来源部门名称
     */
    private String organName;
}