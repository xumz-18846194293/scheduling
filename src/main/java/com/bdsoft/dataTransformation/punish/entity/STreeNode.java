package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.util.StringUtils;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author rf
 * @since 2020-10-30
 */
@TableName("s_treenode")
@ApiModel(value = "STreenode对象", description = "")
@JsonIgnoreProperties({ "createTime", "createUser","updateUser","updateTime","deleteUser","deleteTime","deleteFlag" })
public class STreeNode implements Serializable {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "主键id",position = 1)
    @TableId("NODEID")
    private String nodeId;

    @ApiModelProperty(value = "节点名称", required = true,position = 2)
    @TableField("NODENAME")
    private String nodeName;

    @ApiModelProperty(value = "节点编码", required = true,position = 3)
    @TableField("NODECODE")
    private String nodeCode;

    @TableField("TREEPATH")
    @ApiModelProperty(value = "节点全路径")
    private String treePath;

    @ApiModelProperty(value = "节点简称", required = true)
    @TableField("NODESHORT")
    private String nodeShort;

    @ApiModelProperty(value = "上级节点ID")
    @TableField("PARENTID")
    private String parentId;

    @ApiModelProperty(value = "管理员账号")
    @TableField("LOGINNAME")
    private String loginName;

    @ApiModelProperty(value = "管理员密码")
    @TableField("PASSWORD")
    private String password;

    @ApiModelProperty(value = "描述")
    @TableField("DESCRIPTION")
    private String description;

    @ApiModelProperty(value = "序号")
    @TableField("PORDER")
    private int porder;

    @ApiModelProperty(value = "是否可用", hidden = true)
    @TableField("ISUSED")
    private int isUsed;

    @ApiModelProperty(value = "节点层级")
    @TableField("LEVELVALUE")
    private String levelValue;

    @ApiModelProperty(value = "映射单位")
    @TableField("UNIT")
    private String unit;

    @ApiModelProperty(value = "节点类型，关联S_SCHEME_NODETYPE.ID")
    @TableField("NODETYPE")
    private String nodeType;

    @ApiModelProperty(value = "组织状态 0正常 1撤销 2删除 默认0")
    @TableField("NODESTART")
    private Integer nodestart;

    @ApiModelProperty(value = "部署位置？")
    @TableField("NODEIP")
    private String nodeIp;

    @ApiModelProperty(value = "是否开通私有云 0否 1是 2停用")
    @TableField("PRIVATECLOUND")
    private int privateClound;

    @ApiModelProperty(value = "人员分组个数（最大63）")
    @TableField("MAXGROUPNUM")
    private Integer maxgroupnum;

    @ApiModelProperty(value = "生效时间")
    @TableField("EFFECTIVETIME")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date effectiveTime;

    @ApiModelProperty(value = "失效时间")
    @TableField("FAILURETIME")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date failureTime;

    @ApiModelProperty(value = "创建者", hidden = true)
    @TableField(value = "CREATEUSER", fill = FieldFill.INSERT)
    private String createUser;

    @ApiModelProperty(value = "创建时间", hidden = true)
    @TableField(value = "CREATETIME", fill = FieldFill.INSERT)
    private Date createTime;

    @ApiModelProperty(value = "更新者", hidden = true)
    @TableField(value = "UPDATEUSER", fill = FieldFill.UPDATE)
    private String updateUser;

    @ApiModelProperty(value = "更新时间", hidden = true)
    @TableField(value = "UPDATETIME", fill = FieldFill.UPDATE)
    private Date updateTime;

    @ApiModelProperty(value = "删除者", hidden = true)
    @TableField("DELETEUSER")
    private String deleteUser;

    @ApiModelProperty(value = "删除时间", hidden = true)
    @TableField("DELETETIME")
    private Date deleteTime;

    @ApiModelProperty(value = "删除状态(0未删除 1已删除 默认为 0)", hidden = true)
    @TableField("DELETEFLAG")
    private Integer deleteFlag;

    @ApiModelProperty(value = "是否独立模式")
    @TableField("ISINDEPENDEND")
    private Integer isIndependend;

    @ApiModelProperty(value = "行政区划编码")
    @TableField("ADMINDIVISIONCODE")
    private String admindivisioncode;

    public String getAdmindivisioncode() {
        return admindivisioncode;
    }

    public void setAdmindivisioncode(String admindivisioncode) {
        this.admindivisioncode = admindivisioncode;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeCode() {
        return nodeCode;
    }

    public void setNodeCode(String nodeCode) {
        this.nodeCode = nodeCode;
    }

    public String getTreePath() {
        return treePath;
    }

    public void setTreePath(String treePath) {
        this.treePath = treePath;
    }

    public String getNodeShort() {
        return nodeShort;
    }

    public void setNodeShort(String nodeShort) {
        this.nodeShort = nodeShort;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public Integer getNodestart() {
        return nodestart;
    }

    public void setNodestart(Integer nodestart) {
        this.nodestart = nodestart;
    }

    public String getLoginName() {
        return loginName;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPorder() {
        return porder;
    }

    public void setPorder(int porder) {
        this.porder = porder;
    }

    public int getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(int isUsed) {
        this.isUsed = isUsed;
    }

    public String getLevelValue() {
        return levelValue;
    }

    public void setLevelValue(String levelValue) {
        this.levelValue = levelValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public String getNodeIp() {
        return nodeIp;
    }

    public void setNodeIp(String nodeIp) {
        this.nodeIp = nodeIp;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public int getPrivateClound() {
        return privateClound;
    }

    public void setPrivateClound(int privateClound) {
        this.privateClound = privateClound;
    }

    public Date getEffectiveTime() {
        return !StringUtils.isEmpty(this.effectiveTime) ? (Date)this.effectiveTime.clone() : null;
    }

    public void setEffectiveTime(Date effectiveTime) {
        this.effectiveTime = effectiveTime;
    }

    public Date getFailureTime() {
        return !StringUtils.isEmpty(this.failureTime) ? (Date)this.failureTime.clone() : null;
    }

    public void setFailureTime(Date failureTime) {
        this.failureTime = failureTime;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Date getCreateTime() {
        return !StringUtils.isEmpty(this.createTime) ? (Date)this.createTime.clone() : null;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getUpdateTime() {
        return !StringUtils.isEmpty(this.updateTime) ? (Date)this.updateTime.clone() : null;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getDeleteUser() {
        return deleteUser;
    }

    public void setDeleteUser(String deleteUser) {
        this.deleteUser = deleteUser;
    }

    public Date getDeleteTime() {
        return !StringUtils.isEmpty(this.deleteTime) ? (Date)this.deleteTime.clone() : null;
    }

    public void setDeleteTime(Date deleteTime) {
        this.deleteTime = deleteTime;
    }

    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    public Integer getIsIndependend() {
        return isIndependend;
    }

    public void setIsIndependend(Integer isIndependend) {
        this.isIndependend = isIndependend;
    }

    public Integer getMaxgroupnum() {
        return maxgroupnum;
    }

    public void setMaxgroupnum(Integer maxgroupnum) {
        this.maxgroupnum = maxgroupnum;
    }

    @Override
    public String toString() {
        return "STreenode{" +
                "nodeId='" + nodeId + '\'' +
                ", nodeName='" + nodeName + '\'' +
                ", nodeCode='" + nodeCode + '\'' +
                ", nodeShort='" + nodeShort + '\'' +
                ", parentId='" + parentId + '\'' +
                ", loginName='" + loginName + '\'' +
                ", password='" + password + '\'' +
                ", description='" + description + '\'' +
                ", porder=" + porder +
                ", isUsed=" + isUsed +
                ", levelValue='" + levelValue + '\'' +
                ", unit='" + unit + '\'' +
                ", nodeType='" + nodeType + '\'' +
                ", nodeIp='" + nodeIp + '\'' +
                ", privateClound=" + privateClound +
                ", maxgroupnum=" + maxgroupnum +
                ", effectiveTime=" + effectiveTime +
                ", failureTime=" + failureTime +
                ", createUser='" + createUser + '\'' +
                ", createTime=" + createTime +
                ", updateUser='" + updateUser + '\'' +
                ", updateTime=" + updateTime +
                ", deleteUser='" + deleteUser + '\'' +
                ", deleteTime=" + deleteTime +
                ", deleteFlag=" + deleteFlag +
                ", isIndependend=" + isIndependend +
                '}';
    }
}
