package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName SAuRoleUser.java
 * @createTime 2024年01月16日 18:01:00
 */
@TableName("S_AU_Role_User")
@ApiModel(
        value = "SAuRoleUser对象",
        description = "SAuRoleUser.用户角色关系"
)
@Data
public class SAuRoleUser implements Serializable {

    private static final long serialVersionUID = 1L;
    @ApiModelProperty("主键ID")
    @TableId("RECORDID")
    private String id;
    @ApiModelProperty("角色ID")
    @TableField("RoleID")
    private String roleId;
    @ApiModelProperty("用户ID")
    @TableField("UserID")
    private String userId;
    @ApiModelProperty("节点ID")
    @TableField("NodeId")
    private String nodeId;
    @ApiModelProperty(
            value = "创建者",
            hidden = true
    )
    @TableField("CreateUser")
    private String createUser;
    @JsonIgnore
    @ApiModelProperty(
            value = "创建时间",
            hidden = true
    )
    @TableField("CreateTime")
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date createTime;
    @ApiModelProperty(
            value = "更新者",
            hidden = true
    )
    @TableField("UpdateUser")
    private String updateUser;
    @JsonIgnore
    @ApiModelProperty(
            value = "更新时间",
            hidden = true
    )
    @TableField("UpdateTime")
    @DateTimeFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private Date updateTime;
    @ApiModelProperty(
            value = "删除状态 0未删除 1删除",
            hidden = true
    )
    @JsonIgnore
    @TableField("DELETEFLAG")
    private Integer deleteFlag;
    @ApiModelProperty(
            value = "删除人",
            hidden = true
    )
    @TableField("DELETEUSER")
    private String deleteUser;
    @ApiModelProperty(
            value = "删除时间",
            hidden = true
    )
    @TableField("DELETETIME")
    @JsonIgnore
    private Date deleteTime;
}
