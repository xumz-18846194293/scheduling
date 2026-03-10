package com.bdsoft.dataTransformation.inspect.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * <p>
 * 执法检查 自定义检查分类
 * </p>
 *
 * @author 石炜
 * @since 2024-01-24
 */
@TableName("ZFJC_JCMBLX_QT")
@ApiModel(value = "ZfjcJcmblxQt对象", description = "执法检查 自定义检查分类")
public class ZfjcJcmblxQt implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键，自定义检查单ID")
    @TableId("ID")
    private String id;

    @ApiModelProperty(value = "自定义检查单父ID")
    @TableField("PID")
    private String pid;

    @ApiModelProperty(value = "排序")
    @TableField("SORT")
    private Integer sort;

    @ApiModelProperty(value = "分类名称")
    @TableField("CUSTOM_NAME")
    private String customName;

    @ApiModelProperty(value = "创建支队ID")
    @TableField("ZDID")
    private String zdid;

    @ApiModelProperty(value = "创建支队")
    @TableField("ZD")
    private String zd;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public String getZdid() {
        return zdid;
    }

    public void setZdid(String zdid) {
        this.zdid = zdid;
    }

    public String getZd() {
        return zd;
    }

    public void setZd(String zd) {
        this.zd = zd;
    }
}
