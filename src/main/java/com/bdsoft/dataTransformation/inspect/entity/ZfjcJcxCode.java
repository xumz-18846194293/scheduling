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
@TableName("ZFJC_JCX_CODE")
public class ZfjcJcxCode implements Serializable {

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

    @TableField("ITEMID")
    private String itemid;

    @TableField("ITEMTEXT")
    private String itemtext;

    @TableField("ISALLDETAIL")
    private Integer isalldetail;

    @TableField("INDEXORDER")
    private Integer indexorder;

    @TableField("CREATE_TIME")
    private Date createTime;


}
