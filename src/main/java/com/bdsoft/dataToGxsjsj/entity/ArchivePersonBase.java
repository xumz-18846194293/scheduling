package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;

/**
 * 人员基础信息表
 */
@Data
@TableName("ARCHIVE_PERSON_BASE")
public class ArchivePersonBase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 身份证号
     */
    private String id;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 教育程度
     */
    private String education;

    /**
     * 民族
     */
    private String ethnic;

    /**
     * 关联企业统一信用代码
     */
    @TableField("ENTERPRISE_CODE")
    private String enterpriseCode;

    /**
     * 关联企业名称
     */
    @TableField("ENTERPRISE_NAME")
    private String enterpriseName;

    /**
     * 人员状态
     */
    @TableField("PERSON_STATUS")
    private String personStatus;

    /**
     * 行业
     */
    private String industry;
}