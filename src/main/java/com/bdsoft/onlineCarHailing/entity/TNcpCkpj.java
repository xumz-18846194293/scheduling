package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车乘客评价
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_CKPJ")
public class TNcpCkpj implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 订单号28位字符串
     */
    @TableField("ORDER_NO")
    private String orderNo;

    /**
     * 评价时间
     */
    @TableField("EVALUATE_TIME")
    private String evaluateTime;

    /**
     * 司机满意度(1：非常不满意；)
     */
    @TableField("DRIVER_EVALUATE")
    private String driverEvaluate;

    /**
     * 车辆满意度(1：非常不满意；)
     */
    @TableField("VEHICLE_EVALUATE")
    private String vehicleEvaluate;

    /**
     * 服务满意度(1：非常不满意；)
     */
    @TableField("SERVICE_EVALUATE")
    private String serviceEvaluate;

    /**
     * 评价文字内容(512位字符串)
     */
    @TableField("COMMENT_TYPE")
    private String commentType;

    /**
     * 投诉时间
     */
    @TableField("COMPLAIN_TIME")
    private String complainTime;

    /**
     * 投诉文字内容
     */
    @TableField("COMPLAIN")
    private String complain;

    /**
     * 投诉处理结果
     */
    @TableField("COMPLAIN_RESULT")
    private String complainResult;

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
