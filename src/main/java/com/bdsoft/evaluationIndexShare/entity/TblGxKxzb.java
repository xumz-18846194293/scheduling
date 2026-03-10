package com.bdsoft.evaluationIndexShare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 共享四包考核指标表
 * @TableName TBL_GX_KXZB
 */
@TableName(value ="TBL_GX_KXZB")
@Data
public class TblGxKxzb implements Serializable {

    /**
     * 主键ID
     */
    @TableId
    private String id;

    /**
     * 每月人均处罚量排名
     */
    private Integer rjcflRank;

    /**
     * 年处理决定作出率(百分比)
     */
    private BigDecimal cfjdRate;

    /**
     * 月投诉响应率(百分比)
     */
    private BigDecimal tsxyRate;

    /**
     * 月投诉案件解决率(百分比)
     */
    private BigDecimal tsjjRate;

    /**
     * 月投诉案件满意率(百分比)
     */
    private BigDecimal tsmyRate;

    /**
     * 巡查检查人均未完成率(百分比)
     */
    private BigDecimal xcjcRjwwcRate;

    /**
     * 巡查检查行业计划个数
     */
    private Integer xcjcHyJhs;

    /**
     * 巡查检查行业完成个数
     */
    private Integer xcjcHyWcs;

    /**
     * 入户检查行业计划个数
     */
    private Integer rhjcHyJhs;

    /**
     * 入户检查行业计划完成个数
     */
    private Integer rhjcHyWcs;

    /**
     * A类执法岗位设置比
     */
    private BigDecimal agszRate;

    /**
     * A岗人员参与办案率
     */
    private BigDecimal agcyRate;

    /**
     * A岗人均执法量
     */
    private BigDecimal agrjzf;

    /**
     * 创建时间
     */
    private Date cjsj;

    /**
     * 更新时间
     */
    private Date gxsj;

    /**
     * 年份
     */
    private Object nf;

    /**
     * 月份
     */
    private Object yf;

    /**
     * 支队ID
     */
    private String zdid;

    /**
     * 支队名称
     */
    private String zdmc;

}