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
@TableName("ZFJC_FYJC_CODE")
public class ZfjcFyjcCode implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("HYLB")
    private String hylb;

    @TableField("PARAMNAME")
    private String paramname;

    @TableField("PARAMALIAS")
    private String paramalias;

    @TableField("HYLBALIAS")
    private String hylbalias;

    @TableField("PARAMTYPE")
    private String paramtype;

    @TableField("DEFAULTVALUE")
    private String defaultvalue;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("CHECK_CODE")
    private String checkCode;

    @TableField("CHECK_CONTENT")
    private String checkContent;

    /**
     * 行业类别编码
     */
    @TableField("HYLBBM")
    private String hylbbm;


}
