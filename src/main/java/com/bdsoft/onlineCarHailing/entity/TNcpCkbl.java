package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车乘客黑名单
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_CKBL")
public class TNcpCkbl implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * UUID
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 加入黑名单时间
     */
    @TableField("BLACK_TIME")
    private String blackTime;

    /**
     * 退出黑名单时间
     */
    @TableField("UPDATE_TIME")
    private String updateTime;

    /**
     * 乘客身份证号
     */
    @TableField("IDENTITY_NUMBER")
    private String identityNumber;

    /**
     * 乘客称谓
     */
    @TableField("PASSENGER_NAME")
    private String passengerName;

    /**
     * 乘客电话
     */
    @TableField("PASSENGER_TEL")
    private String passengerTel;

    /**
     * 乘客状态/1：黑名单状态 2：解除黑名单
     */
    @TableField("STATUS")
    private String status;

    /**
     * 黑名单原因
     */
    @TableField("REASON")
    private String reason;

    /**
     * 数据来源/平台公司名称首字母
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
