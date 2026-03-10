package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;

/**
 * 企业许可信息表
 */
@Data
@TableName("ARCHIVE_ENTERPRISE_PERMIT")
public class ArchiveEnterprisePermit implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业名称
     */
    private String name;

    /**
     * 企业统一信用代码
     */
    @TableField("CREDIT_CODE")
    private String creditCode;

    /**
     * 许可证号
     */
    @TableField("PERMIT_NO")
    private String permitNo;

    /**
     * 许可开始日期
     */
    @TableField("PERMIT_DATE")
    private String permitDate;

    /**
     * 许可有效日期
     */
    @TableField("EXPIRATION_DATE")
    private String expirationDate;

    /**
     * 核发机关
     */
    @TableField("ORG_NAME")
    private String orgName;

    /**
     * 许可类型
     */
    @TableField("PERMIT_TYPE")
    private String permitType;

    /**
     * 许可内容
     */
    private String content;

    /**
     * 许可证附件地址
     */
    @TableField("PERMIT_FILE_URL")
    private String permitFileUrl;

    /**
     * 行业
     */
    @TableField("INDUSTRY")
    private String industry;

}