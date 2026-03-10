package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCBLRY")
public class ZfjcJcblry implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("PERSON_ID")
    private String personId;

    @TableField("PERSON_EVIDENCE")
    private String personEvidence;

    @TableField("PERSON_NAME")
    private String personName;

    @TableField("ORGANIZATION_ID")
    private String organizationId;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("XGSJ")
    private String xgsj;

    @TableField("CJRY")
    private String cjry;

    @TableField("XGRJ")
    private String xgrj;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("PERSON_TYPE")
    private String personType;


}
