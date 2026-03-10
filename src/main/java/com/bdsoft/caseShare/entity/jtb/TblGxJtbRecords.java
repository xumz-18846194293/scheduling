package com.bdsoft.caseShare.entity.jtb;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 共享交通部案件信息表
 */
@Data
@TableName(value = "TBL_GX_JTB_RECORDS")
public class TblGxJtbRecords {
    /**
     * 案件推送表ID主键
     */
    @TableField(exist = false)
    private String pushId;
    /**
     *主键
     */
    @TableId("ID")
    private String id;
    /**
     *案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    @TableField("INTERFACE_TYPE_CODE")
    private String interfaceTypeCode;
    /**
     * DC0001:简易案件 DC0002:普通案件-立案信息  DC0003:普通案件-处罚决定信息
     * DC0004:普通案件-执行信息 DC0005:普通案件-终结信息
     */
    @TableField("INTERFACE_TYPE")
    private String interfaceType;
    /**
     *数据信息
     */
    @TableField("DATA_INFO")
    private String dataInfo;
    /**
     *记录入库时间
     */
    @TableField("CJSJ")
    private Date cjsj;
    /**
     *数据更新标志 1-已取走 0-已更新待取走
     */
    @TableField("UP_FLAG")
    private String upFlag;
    /**
     *数据通过结果
     */
    @TableField("RES_FLAG")
    private String resFlag;
    /**
     *数据不通过原因
     */
    @TableField("RES_MSG")
    private String resMsg;
    /**
     *删除标志 1-删除 0-未删除
     */
    @TableField("DEL_FLAG")
    private String delFlag;
}
