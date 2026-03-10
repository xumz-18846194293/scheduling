package com.bdsoft.caseShare.entity.common;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 推送失败处理表
 * @author shiwei
 * @TableName TBL_ERROR_LOGS
 */
@TableName(value ="TBL_ERROR_LOGS")
@Data
public class TblErrorLogs implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;

    /**
     * 失败案件
     */
    private String caseId;

    /**
     * 失败原因
     */
    private String retDes;

    /**
     * 失败时间
     */
    private Date retTime;

    /**
     * 主表名字
     */
    private String mainTableName;

    /**
     * 是否删除 1-删除 0-未删除
     */
    private Integer isDelete;

    /**
     * 更新日志记录时间
     */
    private Date updateTime;

    /**
     * 更新日志记录时间
     */
    private Date createTime;
}