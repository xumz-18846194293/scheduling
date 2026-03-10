package com.bdsoft.caseShare.entity.jtb;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author shiwei
 * @description 案件的交通部推送情况
 * @TableName PUNISH_JTB_CASE_FEEDBACK
 */
@TableName(value = "PUNISH_JTB_CASE_FEEDBACK")
@Data
public class PunishJtbCaseFeedback implements Serializable {
    /**
     * 案件ID，主键
     */
    @TableId
    private String caseId;

    /**
     * 案件类型编码
     */
    private String caseTypeCode;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-没上传，案件推送给前置机之后更新
     */
    private Integer dc0001QzjStatus;

    /**
     * 委里反馈交通部的数据状态 1-已给交通部, 2失败 ，定时从前置机的交通部表的up_flag(1取走 0还未取走)，res_flag(1成功 0未取走)更新
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Integer dc0001JtbStatus;

    /**
     * 前置机上传失败说明
     */
    private String dc0001QzjDesc;

    /**
     * 交通部上传失败说明
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private String dc0001JtbDesc;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-没上传，案件推送给前置机之后更新
     */
    private Integer dc0002QzjStatus;

    /**
     * 委里反馈交通部的数据状态 1-已给交通部, 2失败, 3-还没取走 ，定时从前置机的交通部表的up_flag(1取走 0还未取走)，res_flag(1成功 0未取走)更新
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Integer dc0002JtbStatus;

    /**
     * 前置机上传失败说明
     */
    private String dc0002QzjDesc;

    /**
     * 交通部上传失败说明
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private String dc0002JtbDesc;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-没上传，案件推送给前置机之后更新
     */
    private Integer dc0003QzjStatus;

    /**
     * 委里反馈交通部的数据状态 1-已给交通部, 2失败, 3-还没取走 ，定时从前置机的交通部表的up_flag(1取走 0还未取走)，res_flag(1成功 0未取走)更新
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Integer dc0003JtbStatus;

    /**
     * 前置机上传失败说明
     */
    private String dc0003QzjDesc;

    /**
     * 交通部上传失败说明
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private String dc0003JtbDesc;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-没上传，案件推送给前置机之后更新
     */
    private Integer dc0004QzjStatus;

    /**
     * 委里反馈交通部的数据状态 1-已给交通部, 2失败, 3-还没取走 ，定时从前置机的交通部表的up_flag(1取走 0还未取走)，res_flag(1成功 0未取走)更新
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Integer dc0004JtbStatus;

    /**
     * 前置机上传失败说明
     */
    private String dc0004QzjDesc;

    /**
     * 交通部上传失败说明
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private String dc0004JtbDesc;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-没上传，案件推送给前置机之后更新
     */
    private Integer dc0005QzjStatus;

    /**
     * 委里反馈交通部的数据状态 1-已给交通部, 2失败, 3-还没取走 ，定时从前置机的交通部表的up_flag(1取走 0还未取走)，res_flag(1成功 0未取走)更新
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Integer dc0005JtbStatus;

    /**
     * 前置机上传失败说明
     */
    private String dc0005QzjDesc;

    /**
     * 交通部上传失败说明
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private String dc0005JtbDesc;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 更新时间
     */
    private Date updateDate;

    /**
     * GXSJSJ.JTB_CASE_PUSH_LIST的update_time 根据这个时间新增该表记录，同步需要推送给交通部的案件
     */
    private Date frontUpdateTime;
}