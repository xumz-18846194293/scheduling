package com.bdsoft.TeamMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 旅游电子行程单 操作日志
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("CZ_LIST")
public class CzList implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    @TableField("M_ID")
    private String mId;

    @TableField("CZ_DATE")
    private Date czDate;

    @TableField("CZ_NAME")
    private String czName;

    @TableField("CZ_LX")
    private String czLx;


}
