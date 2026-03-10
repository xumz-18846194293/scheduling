package com.bdsoft.qiAnAn.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 推送企安安记录表
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-08-31
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PUSH_QIANAN_RECORD")
public class PushQiananRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 检查单id
     */
    @TableField("CHECKLIST_ID")
    private String checklistId;

    /**
     * 检查单id
     */
    @TableField("CHECKITEM_ID")
    private String checkItemId;

    /**
     * 推送数据类型(0:检查单信息接收接口,1:检查单中各项接收接口,2:更新隐患整改结果接口.3:接收处罚立案接口,4:接收处罚决定接口)
     */
    @TableField("DATA_TYPE")
    private String dataType;

    /**
     * 推送返回状态
     */
    @TableField("PUSH_STATUS")
    private String pushStatus;

    /**
     * 推送返回状态
     */
    @TableField("MESSAGE")
    private String message;


    /**
     * 是否推送成功
     */
    @TableField("STATUS")
    private String status;

    /**
     * 是否推送成功
     */
    @TableField("PUSH_DATE")
    private Date pushDate;


    /**
     * 检查时间
     */
    @TableField("CHECK_DATE_TIME")
    private String checkDateTime;
}
