package com.bdsoft.perdept.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 机构信息model
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ZfryJgxxModel.java
 * @createTime 2024年01月10日 11:37:00
 */
@Data
public class ZfryJgxxModel {

    private static final long serialVersionUID = 1L;

    /**
     * 机构id
     */
    private Integer id;

    private String orgCode;

    private String orgName;

    private String orgTypeId;

    private String orgTypeName;

    private String parentId;

    private String parentName;

    private String organizationLevel;

    private String shortName;

    private String area;

    private String industryId;

    private String industryName;

    private String description;

    private String createTime;

    private String updateTime;

    private String createBy;

    private String status;
}
