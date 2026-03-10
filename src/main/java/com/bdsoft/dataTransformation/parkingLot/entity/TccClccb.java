package com.bdsoft.dataTransformation.parkingLot.entity;

import com.baomidou.mybatisplus.annotation.TableId;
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
@TableName("TCC_CLCCB")
public class TccClccb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("TCCBH")
    private String tccbh;

    @TableField("AJBH")
    private String ajbh;

    @TableField("QCBH")
    private String qcbh;

    @TableField("CCSJ")
    private String ccsj;

    @TableField("BZ")
    private String bz;

    @TableField("QCR")
    private String qcr;

    @TableField("QCRZJ")
    private String qcrzj;

    @TableField("FCDBH")
    private String fcdbh;

    @TableField("BH")
    private String bh;

    @TableField("FCLX")
    private Integer fclx;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
