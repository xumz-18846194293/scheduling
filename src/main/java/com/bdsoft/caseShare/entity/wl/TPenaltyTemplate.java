package com.bdsoft.caseShare.entity.wl;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author shiwei
 * @description 行政处罚事项信息共享给委里
 * @TableName T_PENALTY_TEMPLATE
 */
@TableName(value = "T_PENALTY_TEMPLATE")
@Data
public class TPenaltyTemplate implements Serializable {
    /**
     * 案件ID，主键
     */
    @TableId
    private String id;

    /**
     * 处罚相对人名称
     */
    private String cfXdrMc;

    /**
     * 相对人统一社会信用代码
     */
    private String cfXdrShxym;

    /**
     * 法定代表人
     */
    private String cfFrdb;

    /**
     * 行政相对人类别
     */
    private String cfXdrLb;

    /**
     * 交通部上传失败说明
     */
    private String cfXdrZjlx;

    /**
     * 证件号码
     */
    private String cfXdrZjhm;

    /**
     * 行政处罚决定书文号
     */
    private String cfWsh;

    /**
     * 违法行为类型
     */
    private String cfWfxw;

    /**
     * 处罚依据
     */
    private String cfYj;

    /**
     * 处罚内容
     */
    private String cfNr;

    /**
     * 处罚决定日期
     */
    private Date cfJdrq;

    /**
     * 处罚机关
     */
    private String cfCfjg;

    /**
     * 删除标记
     * 1-已删除
     * 2-未删除
     */
    private Integer delFlag;

    /**
     * 创建记录时间
     */
    private Date cjsj;

    /**
     * 修改记录时间
     */
    private Date gxsj;

    /**
     * 案件的系统来源编码
     */
    private String sysCode;

    /**
     * 案件的系统来源名称
     */
    private String sysName;
}