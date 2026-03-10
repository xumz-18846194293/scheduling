package com.bdsoft.caseShare.entity.jtb;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 交通部-违法行为映射表
 */
@TableName(value = "JTB_YSB")
@Data
public class JtbYsb {
    /**
     * 序号，主键
     */
    @TableId
    private String id;

    /**
     * 行业
     */
    @TableField
    private String hymc;

    /**
     * 处罚主体
     */
    @TableField
    private String cfzt;

    /**
     * 职权编号
     */
    @TableField
    private String zqbh;
    /**
     * 职权描述
     */
    @TableField
    private String zqmc;
    /**
     * 裁量基准编码
     */
    @TableField
    private String cljzbh;
    /**
     * 违法行为
     */
    @TableField
    private String wfxw;
    /**
     * 违法情形
     */
    @TableField
    private String wfqx;
    /**
     * 是否627
     */
    @TableField
    private String sf627;
    /**
     * 是否现行系统
     */
    @TableField
    private String sfxxxt;
    /**
     * 交通部-违法行为代码（新编）
     */
    @TableField
    private String jtbWfxwbm;
    /**
     * 交通部-违法行为（新编）
     */
    @TableField
    private String jtbWfxw;
}
