package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车平台公司服务所在地服务机构信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_JGXX")
public class TNcpJgxx implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 网络预约出租汽车经营许可证号
     */
    @TableField("LICENCE")
    private String licence;

    /**
     * 服务机构所在地行政区划编码
     */
    @TableField("ADMIN_CODE")
    private String adminCode;

    /**
     * 服务机构名称
     */
    @TableField("AGENCY")
    private String agency;

    /**
     * 服务机构代码
     */
    @TableField("AGENCY_CODE")
    private String agencyCode;

    /**
     * 服务机构具体地址
     */
    @TableField("AGENCY_ADDRESS")
    private String agencyAddress;

    /**
     * 服务机构负责人姓名
     */
    @TableField("AGENCY_PEOPLE")
    private String agencyPeople;

    /**
     * 服务机构负责人联系方式
     */
    @TableField("TEL")
    private String tel;

    /**
     * 服务机构管理人姓名
     */
    @TableField("AGENCY_MANAGER_NAME")
    private String agencyManagerName;

    /**
     * 服务机构管理人联系电话
     */
    @TableField("MANAGER_TEL")
    private String managerTel;

    /**
     * 行政文书送达邮寄地址
     */
    @TableField("POSTAL_ADDRESS")
    private String postalAddress;

    /**
     * 服务机构紧急联系电话
     */
    @TableField("AGENCY_EMERGENCY_TEL")
    private String agencyEmergencyTel;

    /**
     * 服务机构设立日期/yyyyMMdd
     */
    @TableField("AGENCY_CREATE_DATE")
    private String agencyCreateDate;

    /**
     * 数据来源/平台公司名称首字母
     */
    @TableField("DATASOURCE")
    private String datasource;

    /**
     * 接收时间/yyyy-MM-dd HH:mm:ss/车辆取得网约车运输证的日期
     */
    @TableField("RECEIVE_TIME")
    private String receiveTime;

    /**
     * 数据中心入库时间
     */
    @TableField("IN_DATA_TIME")
    private String inDataTime;


}
