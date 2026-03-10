package com.bdsoft.punishCase.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 案件扩展信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-09-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("CASE_EXTRACT")
public class CaseExtract implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("DETAIN_START_TIME")
    private Date detainStartTime;

    @TableField("DETAIN_DEFAULT_END_TIME")
    private Date detainDefaultEndTime;

    @TableField("DETAIN_END_TIME")
    private Date detainEndTime;

    @TableField("DELAY_DETAIN_START_TIME")
    private Date delayDetainStartTime;

    @TableField("DELAY_DETAIN_DEFAULT_END_TIME")
    private Date delayDetainDefaultEndTime;

    @TableField("DELAY_DETAIN_END_TIME")
    private Date delayDetainEndTime;

    @TableField("DETAIN_ADDRESS")
    private String detainAddress;

    @TableField("PUT_CAR_TYPE")
    private String putCarType;

    @TableField("DETAIN_STATUS")
    private String detainStatus;

    @TableField("HEARING_PROCEDURE")
    private String hearingProcedure;

    @TableField("IS_DISCUSSION")
    private String isDiscussion;

    @TableField("IS_ORGAN_MOVE")
    private String isOrganMove;

    @TableField("ORGAN_MOVE_DATE")
    private Date organMoveDate;

    @TableField("PUNISH_AMOUNT")
    private String punishAmount;

    @TableField("ILLEGAL_INCOME")
    private String illegalIncome;

    @TableField("PUNISH_TIME")
    private Date punishTime;

    @TableField("PAYMENT_CHECK_TIME")
    private Date paymentCheckTime;

    @TableField("PAYMENT_SEND_TIME")
    private Date paymentSendTime;

    @TableField("PUNISH_AMOUNT_UPPER_LIMIT")
    private String punishAmountUpperLimit;

    @TableField("PUNISH_AMOUNT_LOWER_LIMIT")
    private String punishAmountLowerLimit;

    @TableField("TAKE_MEASURES")
    private String takeMeasures;

    @TableField("REGISTER_TIME")
    private Date registerTime;

    @TableField("CLOSE_CASE_TIME")
    private Date closeCaseTime;

    @TableField("CASE_RESULT")
    private String caseResult;

    @TableField("REGISTER_START_TIME")
    private Date registerStartTime;

    @TableField("REGISTER_DEFAULT_END_TIME")
    private Date registerDefaultEndTime;

    @TableField("REGISTER_END_TIME")
    private Date registerEndTime;

    @TableField("REGISTER_ADDRESS")
    private String registerAddress;

    @TableField("REGISTER_STATUS")
    private String registerStatus;

    @TableField("SAMPLE_AUTH_CONTENT")
    private String sampleAuthContent;

    @TableField("SAMPLE_AUTH_WAY")
    private String sampleAuthWay;

    @TableField("SAMPLE_AUTH_TYPE")
    private String sampleAuthType;

    @TableField("OTHER_SAMPLE_AUTH_WAY")
    private String otherSampleAuthWay;

    @TableField("SAMPLE_AUTH_START_TIME")
    private Date sampleAuthStartTime;

    @TableField("SAMPLE_AUTH_END_TIME")
    private Date sampleAuthEndTime;

    @TableField("SAMPLE_AUTH_NUM")
    private String sampleAuthNum;

    @TableField("SAMPLE_AUTH_DAMAGE_NUM")
    private String sampleAuthDamageNum;

    @TableField("SAMPLE_AUTH_ORGANIZATION")
    private String sampleAuthOrganization;

    @TableField("SEAL_UP_START_TIME")
    private Date sealUpStartTime;

    @TableField("SEAL_UP_DEFAULT_END_TIME")
    private Date sealUpDefaultEndTime;

    @TableField("SEAL_UP_END_TIME")
    private Date sealUpEndTime;

    @TableField("DELAY_SEAL_UP_START_TIME")
    private Date delaySealUpStartTime;

    @TableField("DELAY_SEAL_UP_DEFAULT_END_TIME")
    private Date delaySealUpDefaultEndTime;

    @TableField("DELAY_SEAL_UP_END_TIME")
    private Date delaySealUpEndTime;

    @TableField("SEAL_UP_CONTENT")
    private String sealUpContent;

    @TableField("SEAL_UP_STATUS")
    private String sealUpStatus;

    @TableField("NOTICE_DCCL_SEND_TIME")
    private Date noticeDcclSendTime;

    @TableField("CGS_DEFAULT_SEND_TIME")
    private Date cgsDefaultSendTime;


}
