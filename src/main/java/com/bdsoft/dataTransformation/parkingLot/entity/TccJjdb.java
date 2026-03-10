package com.bdsoft.dataTransformation.parkingLot.entity;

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
 * @since 2022-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TCC_JJDB")
public class TccJjdb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("JJDH")
    private String jjdh;

    @TableField("CZXM")
    private String czxm;

    @TableField("CZHM")
    private String czhm;

    @TableField("CSYS")
    private String csys;

    @TableField("CPXH")
    private String cpxh;

    @TableField("CJH")
    private String cjh;

    @TableField("GLS")
    private String gls;

    @TableField("BZ")
    private String bz;

    @TableField("CREATE_TIME")
    private Date createTime;


}
