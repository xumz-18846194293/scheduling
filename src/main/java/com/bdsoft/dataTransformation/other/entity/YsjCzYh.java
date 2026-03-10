package com.bdsoft.dataTransformation.other.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * @since 2022-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("YSJ_CZ_YH")
public class YsjCzYh implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("LHH")
    private String lhh;

    @TableField("DWMC")
    private String dwmc;

    @TableField("DWJC")
    private String dwjc;

    @TableField("DWDH")
    private String dwdh;

    @TableField("SSQX")
    private String ssqx;

    @TableField("DWDZ")
    private String dwdz;

    @TableField("YZBM")
    private String yzbm;

    @TableField("FRDB")
    private String frdb;

    @TableField("LXR")
    private String lxr;

    @TableField("LXRDH")
    private String lxrdh;

    @TableField("ZGDW")
    private String zgdw;

    @TableField("JYXKZH")
    private String jyxkzh;

    @TableField("CLS")
    private Integer cls;


}
