package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 执法人员-机构信息
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ZfryJgxx.java
 * @createTime 2024年01月10日 11:23:00
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFRY_JGXX")
public class ZfryJgxx implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 机构id
     */
    @TableId("id")
    private Integer id;

    @TableField("org_code")
    private String orgCode;

    @TableField("org_name")
    private String orgName;

    @TableField("org_type_id")
    private String orgTypeId;

    @TableField("org_type_name")
    private String orgTypeName;

    @TableField("parent_id")
    private String parentId;

    @TableField("parent_name")
    private String parentName;

    @TableField("organization_level")
    private String organizationLevel;

    @TableField("short_name")
    private String shortName;

    @TableField("area")
    private String area;

    @TableField("industry_id")
    private String industryId;

    @TableField("industry_name")
    private String industryName;

    @TableField("description")
    private String description;

    @TableField("create_time")
    private String createTime;

    @TableField("update_time")
    private String updateTime;

    @TableField("create_by")
    private String createBy;

    @TableField("status")
    private String status;
}
