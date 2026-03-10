package com.bdsoft.TeamMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 旅游电子行程订单 行程信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("XC_LIST")
public class XcList implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("GROUPNO")
    private String groupno;

    @TableField("TS_NUM")
    private String tsNum;

    @TableField("XC_TIME")
    private String xcTime;

    @TableField("XC_MDD")
    private String xcMdd;

    @TableField("XC_JD")
    private String xcJd;

    @TableField("XC_SC")
    private String xcSc;

    @TableField("XC_FD")
    private String xcFd;

    @TableField("XC_JD_LX")
    private String xcJdLx;

    @TableField("XC_XH")
    private String xcXh;


}
