package com.bdsoft.hbase.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 系统计数表
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SYS_COUNT")
public class SysCount implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * uuid
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 表名
     */
    @TableField("TABLE_VALUE")
    private String tableValue;

    /**
     * 表名注释
     */
    @TableField("TABLE_NAME")
    private String tableName;

    /**
     * 数据数量
     */
    @TableField("COUNT")
    private Integer count;

    /**
     * 数据记录时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 数据更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 数据统计日期
     */
    @TableField("STAT_DATE")
    private Date statDate;
}
