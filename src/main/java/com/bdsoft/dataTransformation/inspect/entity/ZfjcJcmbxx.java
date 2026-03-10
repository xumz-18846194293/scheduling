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
 * @since 2022-11-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCMBXX")
public class ZfjcJcmbxx implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("LISTID")
    private String listid;

    @TableField("LISTNAME")
    private String listname;

    @TableField("USERLEVEL")
    private String userlevel;

    @TableField("LISTTYPE")
    private String listtype;

    @TableField("OBJECTTYPE")
    private String objecttype;

    @TableField("OTHERTYPE")
    private String othertype;

    @TableField("CREATEORGID")
    private String createorgid;

    @TableField("CREATEORGNAME")
    private String createorgname;

    @TableField("CREATETIME")
    private String createtime;

    @TableField("ISDELETE")
    private Integer isdelete;

    @TableField("ISSUBMIT")
    private Integer issubmit;

    @TableField("HYLB")
    private String hylb;

    @TableField("HYLBCODE")
    private String hylbcode;

    @TableField("HYLBALIAS")
    private String hylbalias;

    @TableField("JCD_KEY")
    private String jcdKey;

    @TableField("CREATE_TIME")
    private Date createTime;


}
