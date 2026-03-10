package com.bdsoft.bigScreenExtract.fzjd.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 大屏-数据资源-年支队指标表
 * @TableName DP_FZJD_NZDZBB
 * @author wzk
 */
@TableName(value ="DP_FZJD_NZDZBB")
@Data
public class DpFzjdNzdzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * A类执法岗位数
     */
    private Integer alzfgws;

    /**
     * A类执法岗位关联率
     */
    private BigDecimal alzfgwszb;

    /**
     * A岗人员数
     */
    private BigDecimal agrys;

    /**
     * A岗人员参与执法率
     */
    private BigDecimal agrycyzfl;

    /**
     * A岗人均执法数量
     */
    private BigDecimal agrjzfsl;

    /**
     * A岗人均执法率
     */
    private BigDecimal agrjzfl;

    /**
     * 培训职责落实率
     */
    private BigDecimal pxzzlsl;

    /**
     * 执法资格考试通过人数
     */
    private BigDecimal zfzgkstgrs;

    /**
     * 执法资格考试总体通过率
     */
    private BigDecimal zfzgkszttgl;

    /**
     * 执法考试执法总队成绩
     */
    private BigDecimal zfkszfzdcj;

    /**
     * 执法考试交通运输部成绩
     */
    private BigDecimal zfksjtysbcj;

    /**
     * 执法考试市政府成绩
     */
    private BigDecimal zfksszfcj;

    /**
     * 执法考试市交通委成绩
     */
    private BigDecimal zfkssjtwcj;

    /**
     * 违法行为职权数
     */
    private Integer wfxwzqs;

    /**
     * 违法行为纳入检查率
     */
    private BigDecimal wfxwnrjcl;

    /**
     * 涉刑移送案件数
     */
    private Integer sxysajs;

    /**
     * 涉刑案件线上移送案件率
     */
    private BigDecimal sxajxsysajl;

    /**
     * 案卷评查执法总队成绩
     */
    private BigDecimal ajpczfzdcj;

    /**
     * 案卷评查交通运输部成绩
     */
    private BigDecimal ajpcjtysbcj;

    /**
     * 案卷评查市政府成绩
     */
    private BigDecimal ajpcszfcj;

    /**
     * 案卷评查市交通委成绩
     */
    private BigDecimal ajpcsjtwcj;

    /**
     * 听证情况作出处罚
     */
    private Integer tzqkzccf;

    /**
     * 听证情况不予处罚
     */
    private Integer tzqkbycf;

    /**
     * 听证情况移送
     */
    private Integer tzqkys;

    /**
     * 听证情况补充调查
     */
    private Integer tzqkbcdc;

    /**
     * 复议情况申请人撤回
     */
    private Integer fyqksqrch;

    /**
     * 复议情况维持
     */
    private Integer fyqkwc;

    /**
     * 复议情况限期履行
     */
    private Integer fyqkqxlx;

    /**
     * 复议情况撤销
     */
    private Integer fyqkcx;

    /**
     * 复议情况变更
     */
    private Integer fyqkbg;

    /**
     * 复议情况确认违法
     */
    private Integer fyqkqrwf;

    /**
     * 复议情况重新作出
     */
    private Integer fyqkcxzc;

    /**
     * 诉讼情况原告申请撤诉
     */
    private Integer ssqkygsqcs;

    /**
     * 诉讼情况驳回
     */
    private Integer ssqkbh;

    /**
     * 诉讼情况限期履行
     */
    private Integer ssqkqxlx;

    /**
     * 诉讼情况撤销
     */
    private Integer ssqkcx;

    /**
     * 诉讼情况变更
     */
    private Integer ssqk;

    /**
     * 诉讼情况确认违法
     */
    private Integer ssqkqrwf;

    /**
     * 诉讼情况确认无效
     */
    private Integer ssqkqrwx;

    /**
     * 诉讼情况重新作出
     */
    private Integer ssqkcxzc;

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
    private String nf;

    /**
     * 支队ID
     */
    private String zdid;

    /**
     * 支队
     */
    private String zd;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}