package com.bdsoft.dataMonitorLog.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 各包推送数据到前置机需删除记录日志表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SYS_SYNC_DEL_LOG")
public class SysSyncDelLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 数据类型
     */
    @TableField("DATA_TYPE")
    private String dataType;

    /**
     * 数据来源
     */
    @TableField("DATA_SOURCE")
    private String dataSource;

    /**
     * 数据标识字段
     */
    @TableField("DATA_COLUMN")
    private String dataColumn;

    /**
     * 数据标识集合
     */
    @TableField("ID_LIST")
    private String idList;

    /**
     * 推送条数
     */
    @TableField("SUM")
    private Integer sum;

    /**
     * 是否删除(0:待删,1已删除)
     */
    @TableField("IS_DELETE")
    private String isDelete;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;


}
