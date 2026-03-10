package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车乘客备案
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_CKBA")
public class TNcpCkba implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * UUID
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 注册时间/注册时间 (registerDate)	yyyy-MM-dd HH:mm:ss
     */
    @TableField("REGISTER_DATE")
    private String registerDate;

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
