package com.bdsoft.drivingorgan.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Zhao
 * @create 2022-03-02-16:28
 *  驾培机构信息
 */
@Getter
@Setter
@ToString
public class Bfaa06DrvnTrainnYehuModel {

    /**
     * 主键ID
     */
    @Alias("ID")
    private String id;

    /**
     * 状态
     */
    @Alias("STATUS")
    private String status;

    /**
     * 是否已锁定
     */
    @Alias("IS_LOCKED")
    private String isLocked;

    /**
     * 业户名称
     */
    @Alias("NAME")
    private String name;

    /**
     * 业户许可证号
     */
    @Alias("LICENSE")
    private String license;

    /**
     * 经营地址
     */
    @Alias("ADDRESS")
    private String address;

    /**
     * 训练地址
     */
    @Alias("TRAIN_ADDRESS")
    private String trainAddress;

    /**
     * 法定代表人
     */
    @Alias("LEGAL_PERSON")
    private String legalPerson;

    /**
     * 法人代表身份证件类型
     */
    @Alias("LEGAL_ID_CARD_TYPE")
    private String legalIdCardType;

    /**
     * 法人代表身份证件号
     */
    @Alias("LEGAL_ID_CARD")
    private String legalIdCard;

    /**
     * 管理负责人
     */
    @Alias("MANAGER")
    private String manager;

    /**
     * 管理负责人手机
     */
    @Alias("MANAGER_MOBILE")
    private String managerMobile;

    /**
     * 管理负责人联系电话
     */
    @Alias("MANAGER_PHONE")
    private String managerPhone;

    /**
     * 经济类型
     */
    @Alias("ECONOMIC_TYPE")
    private String economicType;

    /**
     * 统一社会信用代码
     */
    @Alias("CREDIT_CODE")
    private String creditCode;

    /**
     * 是否开通网上理论培训
     */
    @Alias("IS_ONLINE_THEO_TRAINN")
    private String isOnlineTheoTrainn;

    /**
     * 场地总面积
     */
    @Alias("TOTAL_AREA")
    private String totalArea;

    /**
     * 教室总面积
     */
    @Alias("CLASSROOM_TOTAL_AREA")
    private String classroomTotalArea;

    /**
     * 训练场地面积
     */
    @Alias("TRAIN_FIELD_AREA")
    private String trainFieldArea;

    /**
     * 网址
     */
    @Alias("WEBSITE")
    private String website;

    /**
     * 经办人
     */
    @Alias("AGENT_NAME")
    private String agentName;

    /**
     * 经办人电话
     */
    @Alias("AGENT_PHONE")
    private String agentPhone;

    /**
     * 经办人手机
     */
    @Alias("AGENT_MOBILE")
    private String agentMobile;

    /**
     * 所属机构
     */
    @Alias("BELONG_ORG")
    private String belongOrg;

    /**
     * 经营许可证开始时间
     */
    @Alias("LICENSE_BEGIN_TIME")
    private String licenseBeginTime;

    /**
     * 经营许可证结束时间
     */
    @Alias("LICENSE_END_TIME")
    private String licenseEndTime;

    /**
     * 客货运经营许可证开始时间
     */
    @Alias("PRO_LICENSE_BEGIN_TIME")
    private String proLicenseBeginTime;

    /**
     * 客货运经营许可证结束时间
     */
    @Alias("PRO_LICENSE_END_TIME")
    private String proLicenseEndTime;

    /**
     * 注销原因
     */
    @Alias("LOGOFF_REASON")
    private String logoffReason;

    /**
     * 注销时间
     */
    @Alias("LOGOFF_TIME")
    private String logoffTime;

    /**
     * 注销类型
     */
    @Alias("LOGOFF_TYPE")
    private String logoffType;

    /**
     * 经营范围证件打印内容
     */
    @Alias("CARD_CONTENT")
    private String cardContent;

    /**
     * 客货运经营范围证件打印内容
     */
    @Alias("FREIGHT_CARD_CONTENT")
    private String freightCardContent;

    /**
     * 记录创建时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 最后更新时间
     */
    @Alias("UPDATE_TIME")
    private String updateTime;

    /**
     * 普通货运正本补办(0:不补办 1:补办)
     */
    @Alias("FREIGHT_ORIGINAL_MAKE_UP")
    private String freightOriginalMakeUp;

    /**
     * 普通货运副本补办(0:不补办 1:补办)
     */
    @Alias("FREIGHT_COPY_MAKE_UP")
    private String freightCopyMakeUp;

    /**
     * 客货运、危货正本补办(0:不补办 1:补办)
     */
    @Alias("ORIGINAL_MAKE_UP")
    private String originalMakeUp;

    /**
     * 客货运、危货副本补办(0:不补办 1:补办)
     */
    @Alias("COPY_MAKE_UP")
    private String copyMakeUp;

    /**
     * 模拟器数量
     */
    @Alias("SIMULATOR_NUM")
    private String simulatorNum;

    /**
     * 丢失补办证件的原因
     */
    @Alias("LOST_REASON")
    private String lostReason;

    /**
     * 训练场地址来源
     */
    @Alias("TRAIN_SOURCE")
    private String trainSource;

    /**
     * 所属区域
     */
    @Alias("AREA")
    private String area;

    /**
     * 经营范围
     */
    @Alias("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 老系统yehuid
     */
    @Alias("OLD_YH_ID")
    private String oldYhId;

    /**
     * 创建时间
     */
    @Alias("SERVICE_PLACE_AREA")
    private String servicePlaceArea;

    /**
     * 更新时间
     */
    @Alias("DANGEROUS_LABORATORY_AREA")
    private String dangerousLaboratoryArea;

    @Alias("PRACTITIONERS")
    private String practitioners;

    @Alias("LEGAL_MOBILE")
    private String legalMobile;

    @Alias("REISSUE_NOTE")
    private String reissueNote;

    @Alias("CREATE_DATE")
    private String createDate;

    @Alias("UPDATE_DATE")
    private String updateDate;

}
