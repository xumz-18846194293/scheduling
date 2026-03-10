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
 * @since 2022-11-29
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_FYJCJG")
public class ZfjcFyjcjg implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("CHECK_NAME")
    private String checkName;

    @TableField("CHECK_SHORT_NAME")
    private String checkShortName;

    @TableField("CHECK_NAME_CODE")
    private String checkNameCode;

    @TableField("CHECK_NAME_RESULT")
    private String checkNameResult;

    @TableField("CREATE_TIME")
    private Date createTime;


}
