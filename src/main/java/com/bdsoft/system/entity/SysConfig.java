package com.bdsoft.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;

/**
 * <p>
 * 系统配置表
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SYS_CONFIG")
@Setter
@Getter
@ToString
public class SysConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private Integer id;

    @TableField("NAME")
    private String name;

    @TableField("VALUE")
    private String value;

    @TableField("REMARK")
    private  String remark;
}
