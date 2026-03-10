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
 * 执法检查_检查轨迹信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCGJXX")
public class ZfjcJcgjxx implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableField("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CYJD")
    private String cyjd;

    @TableField("CYWD")
    private String cywd;

    @TableField("CYKSSJ")
    private Date cykssj;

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

    @TableField("CASE_ID")
    private String caseId;

    @TableField("CYJSSJ")
    private Date cyjssj;



}
