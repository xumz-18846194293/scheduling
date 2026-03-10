package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车司机培训信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_NCP_SJPX")
public class TNcpSjpx implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 驾驶员培训课程名称
     */
    @TableField("COURSE_NAME")
    private String courseName;

    /**
     * 培训课程日期/yyyyMMdd
     */
    @TableField("COURSE_DATE")
    private String courseDate;

    /**
     * 培训开始时间/yyyy-MM-ddHH:mm:ss
     */
    @TableField("COURSE_START_DATE")
    private String courseStartDate;

    /**
     * 培训结束时间/yyyy-MM-ddHH:mm:ss
     */
    @TableField("COURSE_END_DATE")
    private String courseEndDate;

    /**
     * 培训时长/天
     */
    @TableField("COURSE_DAYS")
    private String courseDays;

    /**
     * 网络预约出租汽车经营许可证号
     */
    @TableField("LICENCE")
    private String licence;

    /**
     * 司机标识号网约车驾驶员证证号
     */
    @TableField("DRIVER_ID_CODE")
    private String driverIdCode;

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
