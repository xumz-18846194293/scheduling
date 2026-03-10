package com.bdsoft.drivingorgan.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 驾培机构信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BFAA06_DRVN_TRAINN_YEHU")
public class Bfaa06DrvnTrainnYehu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 状态
     */
    @TableField("STATUS")
    private String status;

    /**
     * 是否已锁定
     */
    @TableField("IS_LOCKED")
    private String isLocked;

    /**
     * 业户名称
     */
    @TableField("NAME")
    private String name;

    /**
     * 业户许可证号
     */
    @TableField("LICENSE")
    private String license;

    /**
     * 经营地址
     */
    @TableField("ADDRESS")
    private String address;

    /**
     * 训练地址
     */
    @TableField("TRAIN_ADDRESS")
    private String trainAddress;

    /**
     * 法定代表人
     */
    @TableField("LEGAL_PERSON")
    private String legalPerson;

    /**
     * 法人代表身份证件类型
     */
    @TableField("LEGAL_ID_CARD_TYPE")
    private String legalIdCardType;

    /**
     * 法人代表身份证件号
     */
    @TableField("LEGAL_ID_CARD")
    private String legalIdCard;

    /**
     * 管理负责人
     */
    @TableField("MANAGER")
    private String manager;

    /**
     * 管理负责人手机
     */
    @TableField("MANAGER_MOBILE")
    private String managerMobile;

    /**
     * 管理负责人联系电话
     */
    @TableField("MANAGER_PHONE")
    private String managerPhone;

    /**
     * 经济类型
     */
    @TableField("ECONOMIC_TYPE")
    private String economicType;

    /**
     * 统一社会信用代码
     */
    @TableField("CREDIT_CODE")
    private String creditCode;

    /**
     * 是否开通网上理论培训
     */
    @TableField("IS_ONLINE_THEO_TRAINN")
    private String isOnlineTheoTrainn;

    /**
     * 场地总面积
     */
    @TableField("TOTAL_AREA")
    private String totalArea;

    /**
     * 教室总面积
     */
    @TableField("CLASSROOM_TOTAL_AREA")
    private String classroomTotalArea;

    /**
     * 训练场地面积
     */
    @TableField("TRAIN_FIELD_AREA")
    private String trainFieldArea;

    /**
     * 网址
     */
    @TableField("WEBSITE")
    private String website;

    /**
     * 经办人
     */
    @TableField("AGENT_NAME")
    private String agentName;

    /**
     * 经办人电话
     */
    @TableField("AGENT_PHONE")
    private String agentPhone;

    /**
     * 经办人手机
     */
    @TableField("AGENT_MOBILE")
    private String agentMobile;

    /**
     * 所属机构
     */
    @TableField("BELONG_ORG")
    private String belongOrg;

    /**
     * 经营许可证开始时间
     */
    @TableField("LICENSE_BEGIN_TIME")
    private Date licenseBeginTime;

    /**
     * 经营许可证结束时间
     */
    @TableField("LICENSE_END_TIME")
    private Date licenseEndTime;

    /**
     * 客货运经营许可证开始时间
     */
    @TableField("PRO_LICENSE_BEGIN_TIME")
    private Date proLicenseBeginTime;

    /**
     * 客货运经营许可证结束时间
     */
    @TableField("PRO_LICENSE_END_TIME")
    private Date proLicenseEndTime;

    /**
     * 注销原因
     */
    @TableField("LOGOFF_REASON")
    private String logoffReason;

    /**
     * 注销时间
     */
    @TableField("LOGOFF_TIME")
    private Date logoffTime;

    /**
     * 注销类型
     */
    @TableField("LOGOFF_TYPE")
    private String logoffType;

    /**
     * 经营范围证件打印内容
     */
    @TableField("CARD_CONTENT")
    private String cardContent;

    /**
     * 客货运经营范围证件打印内容
     */
    @TableField("FREIGHT_CARD_CONTENT")
    private String freightCardContent;

    /**
     * 记录创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 最后更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 普通货运正本补办(0:不补办 1:补办)
     */
    @TableField("FREIGHT_ORIGINAL_MAKE_UP")
    private String freightOriginalMakeUp;

    /**
     * 普通货运副本补办(0:不补办 1:补办)
     */
    @TableField("FREIGHT_COPY_MAKE_UP")
    private String freightCopyMakeUp;

    /**
     * 客货运、危货正本补办(0:不补办 1:补办)
     */
    @TableField("ORIGINAL_MAKE_UP")
    private String originalMakeUp;

    /**
     * 客货运、危货副本补办(0:不补办 1:补办)
     */
    @TableField("COPY_MAKE_UP")
    private String copyMakeUp;

    /**
     * 模拟器数量
     */
    @TableField("SIMULATOR_NUM")
    private String simulatorNum;

    /**
     * 丢失补办证件的原因
     */
    @TableField("LOST_REASON")
    private String lostReason;

    /**
     * 训练场地址来源
     */
    @TableField("TRAIN_SOURCE")
    private String trainSource;

    /**
     * 所属区域
     */
    @TableField("AREA")
    private String area;

    /**
     * 经营范围
     */
    @TableField("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 老系统yehuid
     */
    @TableField("OLD_YH_ID")
    private String oldYhId;

    /**
     * 创建时间
     */
    @TableField("SERVICE_PLACE_AREA")
    private String servicePlaceArea;

    /**
     * 更新时间
     */
    @TableField("DANGEROUS_LABORATORY_AREA")
    private String dangerousLaboratoryArea;

    @TableField("PRACTITIONERS")
    private String practitioners;

    @TableField("LEGAL_MOBILE")
    private String legalMobile;

    @TableField("REISSUE_NOTE")
    private String reissueNote;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;


}
