package com.bdsoft.dataTransformation.parkingLot.entity;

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
 * @since 2022-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TCC_FYJSB")
public class TccFyjsb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableId("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CLMC")
    private String clmc;

    @TableField("KSSJ")
    private String kssj;

    @TableField("JSSJ")
    private String jssj;

    @TableField("DCFY")
    private Double dcfy;

    @TableField("XCFY")
    private Double xcfy;

    @TableField("ZCLCJS")
    private Integer zclcjs;

    @TableField("ZLXHJS")
    private Integer zlxhjs;

    @TableField("CJR")
    private String cjr;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("TCCBH")
    private Integer tccbh;

    @TableField("ZT")
    private Integer zt;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
