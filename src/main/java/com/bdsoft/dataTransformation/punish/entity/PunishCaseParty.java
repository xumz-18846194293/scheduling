package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-17
 */

@EqualsAndHashCode(callSuper = false)
@TableName("PUNISH_CASE_PARTY")
@Getter
@Setter
public class PunishCaseParty implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("DSRID")
    private String DSRID;

    @TableId("case_num")
    private String caseNum;

    @TableField("DSRLXBM")
    private String DSRLXBM;

    @TableField("DSRLX")
    private String DSRLX;

    @TableField("DSRMC")
    private String DSRMC;

    @TableField("DSRSFZJLX")
    private String DSRSFZJLX;

    @TableField("DSRZJHM")
    private String DSRZJHM;

    @TableField("DSRLXDH")
    private String DSRLXDH;

    @TableField("DSRYB")
    private String DSRYB;

    @TableField("DWBH")
    private String DWBH;

    @TableField("JYXKZ")
    private String JYXKZ;

    @TableField("DWDZ")
    private String DWDZ;

    @TableField("TYSHXYDM")
    private String TYSHXYDM;

    @TableField("DWMC")
    private String DWMC;

    @TableField("WTDLRXM")
    private String WTDLRXM;

    @TableField("WTRSFZH")
    private String WTRSFZH;

    @TableField("WTRLXFS")
    private String WTRLXFS;

    @TableField("WTRZZ")
    private String WTRZZ;

    @TableField("WTRYX")
    private String WTRYX;

    @TableField("FDDBR")
    private String FDDBR;

    @TableField("ZSXZQH")
    private String ZSXZQH;

    @TableField("ZS")
    private String ZS;

    @TableField("ZCDZXZQH")
    private String ZCDZXZQH;

    @TableField("ZCDZ")
    private String ZCDZ;

    @TableField("CZBH")
    private String CZBH;

    @TableField("CZMC")
    private String CZMC;

    @TableField("CZLX")
    private String CZLX;

    @TableField("SJHM")
    private String SJHM;

    @TableField("CLPH")
    private String CLPH;

    @TableField("PPXH")
    private String PPXH;

    @TableField("ZJZH")
    private String ZJZH;

    @TableField("CJH")
    private String CJH;

    @TableField("XSGLS")
    private String XSGLS;

    @TableField("YS")
    private String YS;

    @TableField("CX")
    private String CX;

    /**
     * 车辆名称 （新增）
     */
    @TableField("CXMC")
    private String CXMC;

    @TableField("CSZS")
    private String CSZS;

    @TableField("CSFS")
    private String CSFS;

    @TableField("CJSJ")
    private String CJSJ;

    @TableField("XGSJ")
    private String XGSJ;

    @TableField("CJRY")
    private String CJRY;

    @TableField("XGRJ")
    private String XGRJ;

    @TableField("CLYSZ")
    private String CLYSZ;

    @TableField("CLYSZJH")
    private String CLYSZJH;

    @TableField("QYDH")
    private String QYDH;

    @TableField("CLXZBM")
    private String CLXZBM;

    @TableField("CLXZ")
    private String CLXZ;

    @TableField("CLSYRXZBM")
    private String CLSYRXZBM;

    @TableField("CLSYRXZ")
    private String CLSYRXZ;

    @TableField("TCCBM")
    private String TCCBM;

    @TableField("TCC")
    private String TCC;

    @TableField("CXBM")
    private String CXBM;

    /**
     * 车辆运输证编码
     */
    @TableField("CLYSZBM")
    private String CLYSZBM;

    /**
     * 案件交办-交办日期
     */
    @TableField("AGGIGN_DATE")
    private Date aggignDate;

    /**
     * 案件交办-交办说明
     */
    @TableField("ASSIGN_ITEM")
    private String assignItem;

    /**
     * 案件交办-交办单位
     */
    @TableField("ASSIGN_NAME")
    private String assignName;

    /**
     * 案件移送-移送日期
     */
    @TableField("ORGAN_MOVE_DATE")
    private Date organMoveDate;

    /**
     * 案件移送-移送说明
     */
    @TableField("ORGAN_MOVE_ITEM ")
    private String organMoveItem;

    /**
     * 案件移送-移送日期
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 个体工商户-组成形式（01-个人经营 02-家庭经营）
     */
    @TableField("JYFSBM")
    private String jyfsbm;


}
