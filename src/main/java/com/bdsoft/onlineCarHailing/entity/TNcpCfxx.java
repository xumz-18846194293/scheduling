package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车驾驶员处罚信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_CFXX")
public class TNcpCfxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * uuid
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 驾驶车牌号码/6位车牌号，去除“京”字母大写
     */
    @TableField("VEHICLE_LICENSE")
    private String vehicleLicense;

    /**
     * 司机姓名
     */
    @TableField("DRIVER_NAME")
    private String driverName;

    /**
     * 网约车驾驶员证号（即身份证号）
     */
    @TableField("DRIVER_ID_CODE")
    private String driverIdCode;

    /**
     * 处罚时间
     */
    @TableField("PUNISH_TIME")
    private String punishTime;

    /**
     * 处罚原因
     */
    @TableField("PUNISH_REASON")
    private String punishReason;

    /**
     * 处罚结果
     */
    @TableField("PUNISH_RESULT")
    private String punishResult;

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
