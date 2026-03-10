package com.bdsoft.dataMonitorLog.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

import java.util.Date;

/**
 *
 * @author drh
 * @description 监测指标表
 * @TableName sys_monitor_log
 */
@TableName(value ="sys_monitor_log")
@Data
public class SysMonitorLog implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;

    /**
     *接口名称
     */
    private String interfaceName;

    /**
     * 问题级别
     */
    private String level;

    /**
     * 问题信息
     */
    private String content;

    /**
     * 是否已解决
     */
    private String isResolved;

    /**
     * 操作人
     */
    private String operater;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 定时任务包路径
     */
    private String packagePath;
}
