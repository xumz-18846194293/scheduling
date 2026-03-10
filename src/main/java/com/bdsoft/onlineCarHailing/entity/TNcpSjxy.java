package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车司机信誉信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_SJXY")
public class TNcpSjxy implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 网约车驾驶员证号
     */
    @TableField("DRIVER_ID_CODE")
    private String driverIdCode;

    /**
     * 完成订单次数
     */
    @TableField("COMPLETE_NUM")
    private String completeNum;

    /**
     * 处罚次数
     */
    @TableField("PECCANCY_NUM")
    private String peccancyNum;

    /**
     * 服务质量信誉等级/字符串，五分制（五分最高）（考核规则由平台公司自行定义，将考核结果折算为五分制传输即可）
     */
    @TableField("CREDIT_LEVEL")
    private String creditLevel;

    /**
     * 服务质量信誉考核日期
     */
    @TableField("CHECK_DATE")
    private String checkDate;

    /**
     * 服务质量信誉考核机构
     */
    @TableField("CHECK_AGENCY")
    private String checkAgency;

    /**
     * 信誉评价
     */
    @TableField("BREAK_REASON")
    private String breakReason;

    /**
     * 乘客投诉次数
     */
    @TableField("COMPLAIN_NUM")
    private String complainNum;

    /**
     * 数据来源
     */
    @TableField("DATA_SOURCE")
    private String dataSource;

    /**
     * 接收时间
     */
    @TableField("RECEIVE_TIME")
    private String receiveTime;

    /**
     * 数据中心入库时间
     */
    @TableField("IN_DATA_TIME")
    private String inDataTime;


}
