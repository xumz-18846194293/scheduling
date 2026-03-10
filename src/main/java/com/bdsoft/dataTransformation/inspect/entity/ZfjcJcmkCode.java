package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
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
 * @since 2022-11-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCMK_CODE")
public class ZfjcJcmkCode implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("LISTID")
    private String listid;

    @TableField("MODULEID")
    private String moduleid;

    @TableField("MODULENAME")
    private String modulename;

    @TableField("MODULETYPE")
    private String moduletype;

    @TableField("INDEXORDER")
    private Integer indexorder;

    @TableField("STATE")
    private Integer state;

    @TableField("CREATE_TIME")
    private Date createTime;


}
