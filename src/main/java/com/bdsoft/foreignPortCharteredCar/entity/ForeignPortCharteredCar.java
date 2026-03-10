package com.bdsoft.foreignPortCharteredCar.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 外埠包车备案信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-10-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("FOREIGN_PORT_CHARTERED_CAR")
public class ForeignPortCharteredCar implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId("OID")
    private String oid;

    /**
     * 业户名称
     */
    @TableField("OWNER_NAME")
    private String ownerName;

    /**
     * 经营许可证号
     */
    @TableField("LICENSE_CODE")
    private String licenseCode;

    /**
     * 车牌号
     */
    @TableField("VEHICLE_NO")
    private String vehicleNo;

    /**
     * 车牌颜色
     */
    @TableField("PLATE_COLOR")
    private String plateColor;

    /**
     * 道路运输证号
     */
    @TableField("TRANSCERTIFICATE_CODE")
    private String transcertificateCode;

    /**
     * 第一驾驶员姓名
     */
    @TableField("STAFF_NAME")
    private String staffName;

    /**
     * 第一驾驶员从业资格证号
     */
    @TableField("CERTIFICATE_CODE")
    private String certificateCode;

    /**
     * 第二驾驶员姓名
     */
    @TableField("STAFF_NAME2")
    private String staffName2;

    /**
     * 第二驾驶员从业资格证号
     */
    @TableField("CERTIFICATE_CODE2")
    private String certificateCode2;

    /**
     * 第三驾驶员姓名
     */
    @TableField("STAFF_NAME3")
    private String staffName3;

    /**
     * 第三驾驶员从业资格证号
     */
    @TableField("CERTIFICATE_CODE3")
    private String certificateCode3;

    /**
     * 起点
     */
    @TableField("START_NAME")
    private String startName;

    /**
     * 起点代码
     */
    @TableField("START_CODE")
    private String startCode;

    /**
     * 途径地
     */
    @TableField("ORDER_NAME")
    private String orderName;

    /**
     * 途径地代码
     */
    @TableField("ORDER_CODE")
    private String orderCode;

    /**
     * 终点
     */
    @TableField("END_NAME")
    private String endName;

    /**
     * 终点代码
     */
    @TableField("END_CODE")
    private String endCode;

    /**
     * 乘客人数
     */
    @TableField("PASSENGER_NUM")
    private String passengerNum;

    /**
     * 标志牌号
     */
    @TableField("LABEL_NUM")
    private String labelNum;

    /**
     * 有效期起
     */
    @TableField("VALIDBEGIN_DATE")
    private String validbeginDate;

    /**
     * 有效期止
     */
    @TableField("EXPIRE_DATE")
    private String expireDate;

    /**
     * 打印日期
     */
    @TableField("PRINT_DATE")
    private String printDate;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    @TableField("APPROVALSTATE")
    private String approvalstate;

}
