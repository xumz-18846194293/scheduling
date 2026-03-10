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
 * 大屏-法治监督-年指标表
 * @TableName DP_FZJD_NZBB
 * @author wzk
 */
@TableName(value ="DP_FZJD_NZBB")
@Data
public class DpFzjdNzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * A类执法岗位设置比
     */
    private BigDecimal alzfgwszb;

    /**
     * A类执法岗位标准一
     */
    private BigDecimal alzfgwbzy;

    /**
     * A类执法岗位标准二
     */
    private BigDecimal alzfgwbze;

    /**
     * A类执法岗位标准一
     */
    private BigDecimal alzfgwbzs;

    /**
     * A岗人员参与执法率
     */
    private BigDecimal agrycyzfl;

    /**
     * A岗人员标准一
     */
    private BigDecimal agrybzy;

    /**
     * A岗人员标准二
     */
    private BigDecimal agrybze;

    /**
     * A岗人均执法量
     */
    private BigDecimal agrjzfl;

    /**
     * A岗人均标准一
     */
    private BigDecimal agrjbzy;

    /**
     * A岗人均标准二
     */
    private BigDecimal agrjbze;

    /**
     * 培训职责落实率
     */
    private BigDecimal pxzzlsl;

    /**
     * 执法资格考试通过率
     */
    private BigDecimal zfzgkstgl;

    /**
     * 执法资格考试标准一
     */
    private BigDecimal zfzgksbzy;

    /**
     * 执法资格考试标准二
     */
    private BigDecimal zfzgksbze;

    /**
     * 执法资格考试标准三
     */
    private BigDecimal zfzgksbzs;

    /**
     * 执法考试成绩
     */
    private BigDecimal zfkscj;

    /**
     * 执法考试执法总队标准一
     */
    private BigDecimal zfkszfzdbzy;

    /**
     * 执法考试执法总队标准二
     */
    private BigDecimal zfkszfzdbze;

    /**
     * 执法考试交通运输部标准一
     */
    private BigDecimal zfksjtysbbzy;

    /**
     * 执法考试交通运输部标准二
     */
    private BigDecimal zfksjtysbbze;

    /**
     * 执法考试市政府标准一
     */
    private BigDecimal zfksszfbzy;

    /**
     * 执法考试市政府标准二
     */
    private BigDecimal zfksszfbze;

    /**
     * 执法考试市交通委标准一
     */
    private BigDecimal zfkssjtwbzy;

    /**
     * 执法考试市交通委标准二
     */
    private BigDecimal zfkssjtwbze;

    /**
     * 违法行为纳入检查率
     */
    private BigDecimal zfxwnrjcl;

    /**
     * 违法行为标准一
     */
    private BigDecimal wfxwbzy;

    /**
     * 违法行为标准二
     */
    private BigDecimal wfxwbze;

    /**
     * 违法行为标准三
     */
    private BigDecimal wfxwbzs;

    /**
     * 涉刑案件线上移送案件率
     */
    private BigDecimal sxajxsysajl;

    /**
     * 涉刑移送标准一
     */
    private BigDecimal sxysbzy;

    /**
     * 案卷评查成绩
     */
    private BigDecimal ajpccj;

    /**
     * 案卷评查执法总队标准一
     */
    private BigDecimal ajpczfzdbzy;

    /**
     * 案卷评查执法总队标准二
     */
    private BigDecimal ajpczfzdbze;

    /**
     * 案卷评查交通运输部标准一
     */
    private BigDecimal ajpcjtysbbzy;

    /**
     * 案卷评查交通运输部标准二
     */
    private BigDecimal ajpcjtysbbze;

    /**
     * 案卷评查市政府标准一
     */
    private BigDecimal ajpcszfbzy;

    /**
     * 案卷评查市政府标准二
     */
    private BigDecimal ajpcszfbze;

    /**
     * 案卷评查市交通委标准一
     */
    private BigDecimal ajpcsjtwbzy;

    /**
     * 案卷评查市交通委标准二
     */
    private BigDecimal ajpcsjtwbze;

    /**
     * 听证情况
     */
    private Integer tzqk;

    /**
     * 复议情况
     */
    private Integer fyqk;

    /**
     * 诉讼情况
     */
    private Integer ssqk;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}