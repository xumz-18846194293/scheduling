package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;

/**
 * 车辆许可信息表
 */
@Data
@TableName("ARCHIVE_VEH_PERMIT")
public class ArchiveVehPermit implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 车牌号
     */
    private String plate;

    /**
     * 许可证号
     */
    @TableField("PERMIT_NO")
    private String permitNo;

    /**
     * 发证日期
     */
    @TableField("PERMIT_DATE")
    private String permitDate;

    /**
     * 核发机关
     */
    @TableField("ORGAN_NAME")
    private String organName;

    /**
     * 经营范围
     */
    @TableField("BUSINESS_CONTENT")
    private String businessContent;

    /**
     * 许可有效日期
     */
    @TableField("EXPIRATION_DATE")
    private String expirationDate;

    /**
     * 许可类型
     */
    private String type;
}