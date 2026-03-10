package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_INSPECTION
 * 现场检查即 caseSource 为 1
 */
@TableName(value = "TBL_CASE_COMMON_INSPECTION")
@Data
public class TblCaseCommonInspection implements Serializable {
    public TblCaseCommonInspection(String caseId, Integer infoSource, String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.isDelete = 0;
        this.infoSource = infoSource;
        this.caseDockingId = caseDockingId;
    }
    public TblCaseCommonInspection() {

    }
    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 案件ID,和basic表的case_code关联
     */
    @TableField("CASE_ID")
    private String caseId;

    //  新增处罚案件接口start
    /**
     * 检查单号	必填
     */
    @TableField("INSPECTION_CODE")
    private String inspectionCode;

    /**
     * 检查对象	必填
     */
    @TableField("INSPECTION_OBJECT")
    private String inspectionObject;

    /**
     * 检查事项
     */
    @TableField("INSPECTION_ITEM")
    private String inspectionItem;

    /**
     * 检查日期	必填,格式 yyyy-MM-dd，不能超 过当前日期不可为空并且不能超过当前 时间
     */
    @TableField("INSPECTION_DATE")
    private Date inspectionDate;

    /**
     * 检查地点	必填
     */
    @TableField("INSPECTION_ADDRESS")
    private String inspectionAddress;

    /**
     * 必填（一包说目前只有日常检查）
     * 检查类型 00日常检查、01双随机、02专项、03勘察、04其他
     */
    @TableField("INSPECTION_TYPE")
    private String inspectionType;

    /**
     * （一包还没有）
     * 现场检查-检查方式 01:“双随机、一公开”监管 、 02:重点监管 、 03:信用监管 、99:其他
     */
    @TableField("INSPECTION_METHOD")
    private String inspectionMethod;

    /**
     * 检查单ID
     */
    @TableField("INSPECTION_ID")
    private String inspectionId;

    //  新增处罚案件接口end

    /**
     * 插入新记录时的系统时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 老字段：数据来源，2网约车处罚系统 1.老处罚系统 3.协同办案系统
     */
    @TableField("INFO_SOURCE")
    private Integer infoSource;

    /**
     * 新字段：数据来源:OLD80 老80迁移过来的 DMQZJ 新达梦前置机
     */
    @TableField("SOURCE_CODE")
    private String sourceCode;

    /**
     * 同步标志,轨道系统内部使用，初始值为1（表示未同步）,轨道系统同步后将值修改为0（表示数据已经同步为轨道系统）
     */
    @TableField("MODIFIED_FLAG")
    private String modifiedFlag;

    /**
     *
     */
    @TableField("MODIFIED_TIME")
    private Date modifiedTime;

    /**
     *
     */
    @TableField("IS_DELETE")
    private Integer isDelete;

    /**
     *
     */
    @TableField("UPDATE_FLAG")
    private String updateFlag;

    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;
}