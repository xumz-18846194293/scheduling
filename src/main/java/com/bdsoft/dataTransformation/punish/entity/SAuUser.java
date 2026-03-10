package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.util.StringUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

@TableName("S_AU_USER")
public class SAuUser implements Serializable {
    private static final long serialVersionUID = 1L;

    private final static String SALT = "gdjddsj";

    @ApiModelProperty("用户ID")
    @TableId("RECORDID")
    private String id;
    @ApiModelProperty("用户名")
    @TableField("UserName")
    private String userName;
    @ApiModelProperty("密码")
    @JsonIgnore
    @TableField("PassWord")
    private String passWord;
    @ApiModelProperty("描述")
    @TableField("Description")
    private String description;
    @ApiModelProperty("是否关联单位人员 0否 1是")
    @TableField("ISRELEVANCE")
    private Integer isRelevance;
    @ApiModelProperty("关联人员ID")
    @TableField("A00")
    private String a00;
    @ApiModelProperty("是否可读,0不可读，1可读")
    @TableField("IsRead")
    private String isRead;
    @ApiModelProperty("是否启用,0不启用，1启用")
    @TableField("ISENABLED")
    private String isEnabled;
    @ApiModelProperty("用户类型，默认0。1系统管理员、2安全管理员 3.审计管理员")
    @TableField("USERTYPE")
    private Integer userType;
    @ApiModelProperty(
            value = "用是否内置，默认0 。 0否 1是",
            hidden = true
    )
    @TableField("ISBUILTIN")
    private Integer isBuiltIn;
    @ApiModelProperty("节点编号")
    @TableField("NodeID")
    private String nodeId;
    @ApiModelProperty("首页路径")
    @TableField("HomePath")
    private String homePath;
    @ApiModelProperty("用户所属于组ID")
    @TableField("GroupID")
    private String groupId;
    @ApiModelProperty("用户组名称，字段冗余")
    @TableField("GroupName")
    private String groupName;
    @ApiModelProperty("是否管理员，0否，1是")
    @TableField("IsAdmin")
    private String isAdmin;
    @ApiModelProperty("数据规则十进制数据")
    @TableField("DATARULE_A01")
    private Long dataruleA01;
    @ApiModelProperty("数据规则二进制数据")
    @TableField("BINARYDATARULE_A01")
    private String binarydataruleA01;
    @ApiModelProperty("排序号")
    @TableField("POrder")
    private String pOrder;
    @ApiModelProperty("邮箱地址")
    @TableField("EMAIL")
    private String email;
    @ApiModelProperty("手机号码")
    @TableField("PHONENUMBER")
    private String phoneNumber;
    @ApiModelProperty("涉密级别(0非密,1一般,2重要,3核心)")
    @TableField("SECRETLEVEL")
    private Integer secretLevel;
    @ApiModelProperty(
            value = "创建者",
            hidden = true
    )
    @TableField("CreateUser")
    @JsonIgnore
    private String createUser;
    @ApiModelProperty(
            value = "创建时间",
            hidden = true
    )
    @JsonIgnore
    @TableField("CreateTime")
    private Date createTime;
    @ApiModelProperty(
            value = "更新者",
            hidden = true
    )
    @TableField("UpdateUser")
    @JsonIgnore
    private String updateUser;
    @ApiModelProperty(
            value = "更新时间",
            hidden = true
    )
    @JsonIgnore
    @TableField("UpdateTime")
    private Date updateTime;
    @ApiModelProperty(
            value = "删除者",
            hidden = true
    )
    @TableField("deleteUser")
    @JsonIgnore
    private String deleteUser;
    @ApiModelProperty(
            value = "删除时间",
            hidden = true
    )
    @JsonIgnore
    @TableField("deleteTime")
    private Date deleteTime;
    @ApiModelProperty("最后更改密码时间")
    @JsonIgnore
    @TableField("LASTUPDATEPASSWORDTIME")
    private Date lastUpdatePasswordTime;
    @ApiModelProperty("错误登录次数")
    @TableField("ERRORLOGINTIMES")
    private Integer errorLoginTimes;
    @ApiModelProperty("禁用时间")
    @JsonIgnore
    @TableField("DISABLEDTIME")
    private Date disabledTime;
    @ApiModelProperty("锁定时间")
    @JsonIgnore
    @TableField("LOCKEDTIME")
    private Date lockedTime;
    @ApiModelProperty("最后登录时间")
    @JsonIgnore
    @TableField("LASTLOGINTIME")
    private Date lastLoginTime;
    @ApiModelProperty("锁定状态 0未锁定 1锁定")
    @TableField("ISLOCKED")
    private String isLocked;
    @ApiModelProperty("账号所属机构")
    @TableField("B00")
    private String b00;
    @ApiModelProperty("当前用户的角色集合")
    @TableField(
            exist = false
    )
    private String[] roles;
    @ApiModelProperty(
            value = "删除状态",
            hidden = true
    )
    @TableField("DELETEFLAG")
    @JsonIgnore
    private Integer deleteflag;
    @ApiModelProperty("生效日期")
    @TableField("EFFECTIVEDATE")
    @DateTimeFormat(
            pattern = "yyyy-MM-dd"
    )
    @JsonFormat(
            pattern = "yyyy-MM-dd",
            timezone = "GMT+8"
    )
    private Date effectiveDate;
    @ApiModelProperty("失效日期")
    @TableField("FAILUREDATE")
    @DateTimeFormat(
            pattern = "yyyy-MM-dd"
    )
    @JsonFormat(
            pattern = "yyyy-MM-dd",
            timezone = "GMT+8"
    )
    private Date failureDate;

    @ApiModelProperty("用户统一认证ID")
    @TableField("userAuthId")
    private String userAuthId;
    @ApiModelProperty(value = "证件类型")
    private String certifictetypeid;
    @ApiModelProperty(value = "证件号码")
    private String certifictenumber;

    public SAuUser() {
    }

    public String getCertifictetypeid() {
        return certifictetypeid;
    }

    public void setCertifictetypeid(String certifictetypeid) {
        this.certifictetypeid = certifictetypeid;
    }


    public String getCertifictenumber() {
        return certifictenumber;
    }


    public void setCertifictenumber(String certifictenumber) {
        this.certifictenumber = certifictenumber;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassWord() {
        return this.passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getA00() {
        return this.a00;
    }

    public void setA00(String a00) {
        this.a00 = a00;
    }

    public String getIsRead() {
        return this.isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getHomePath() {
        return this.homePath;
    }

    public void setHomePath(String homePath) {
        this.homePath = homePath;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getIsAdmin() {
        return this.isAdmin;
    }

    public void setIsAdmin(String isAdmin) {
        this.isAdmin = isAdmin;
    }

    public String getpOrder() {
        return this.pOrder;
    }

    public void setpOrder(String pOrder) {
        this.pOrder = pOrder;
    }

    public String getCreateUser() {
        return this.createUser;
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
        return this.updateUser;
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

    public Date getLastUpdatePasswordTime() {
        return !StringUtils.isEmpty(this.lastUpdatePasswordTime) ? (Date)this.lastUpdatePasswordTime.clone() : null;
    }

    public void setLastUpdatePasswordTime(Date lastUpdatePasswordTime) {
        this.lastUpdatePasswordTime = lastUpdatePasswordTime;
    }

    public Integer getErrorLoginTimes() {
        return this.errorLoginTimes;
    }

    public void setErrorLoginTimes(Integer errorLoginTimes) {
        this.errorLoginTimes = errorLoginTimes;
    }

    public Date getDisabledTime() {
        return !StringUtils.isEmpty(this.disabledTime) ? (Date)this.disabledTime.clone() : null;
    }

    public void setDisabledTime(Date disabledTime) {
        this.disabledTime = disabledTime;
    }

    public Date getLockedTime() {
        return !StringUtils.isEmpty(this.lockedTime) ? (Date)this.lockedTime.clone() : null;
    }

    public void setLockedTime(Date lockedTime) {
        this.lockedTime = lockedTime;
    }

    public Date getLastLoginTime() {
        return !StringUtils.isEmpty(this.lastLoginTime) ? (Date)this.lastLoginTime.clone() : null;
    }

    public void setLastLoginTime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public String getIsLocked() {
        return this.isLocked;
    }

    public void setIsLocked(String isLocked) {
        this.isLocked = isLocked;
    }

    public String getB00() {
        return this.b00;
    }

    public void setB00(String b00) {
        this.b00 = b00;
    }

    public String[] getRoles() {
        return this.roles;
    }

    public void setRoles(String[] roles) {
        this.roles = roles;
    }

    public Date getDeleteTime() {
        return !StringUtils.isEmpty(this.deleteTime) ? (Date)this.deleteTime.clone() : null;
    }

    public void setDeleteTime(Date deleteTime) {
        this.deleteTime = deleteTime;
    }

    public String getDeleteUser() {
        return this.deleteUser;
    }

    public void setDeleteUser(String deleteUser) {
        this.deleteUser = deleteUser;
    }

    public Integer getDeleteflag() {
        return this.deleteflag;
    }

    public void setDeleteflag(Integer deleteflag) {
        this.deleteflag = deleteflag;
    }

    public String getIsEnabled() {
        return this.isEnabled;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Integer getSecretLevel() {
        return this.secretLevel;
    }

    public void setSecretLevel(Integer secretLevel) {
        this.secretLevel = secretLevel;
    }

    public void setIsEnabled(String isEnabled) {
        this.isEnabled = isEnabled;
    }

    public Date getEffectiveDate() {
        return !StringUtils.isEmpty(this.effectiveDate) ? (Date)this.effectiveDate.clone() : null;
    }

    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public Date getFailureDate() {
        return !StringUtils.isEmpty(this.failureDate) ? (Date)this.failureDate.clone() : null;
    }

    public void setFailureDate(Date failureDate) {
        this.failureDate = failureDate;
    }

    public Integer getIsRelevance() {
        return this.isRelevance;
    }

    public void setIsRelevance(Integer isRelevance) {
        this.isRelevance = isRelevance;
    }

    public Long getDataruleA01() {
        return this.dataruleA01;
    }

    public void setDataruleA01(Long dataruleA01) {
        this.dataruleA01 = dataruleA01;
    }

    public String getBinarydataruleA01() {
        return this.binarydataruleA01;
    }

    public void setBinarydataruleA01(String binarydataruleA01) {
        this.binarydataruleA01 = binarydataruleA01;
    }

    public String toString() {
        return "SAuUser{id='" + this.id + '\'' + ", userName='" + this.userName + '\'' + ", passWord='" + this.passWord + '\'' + ", description='" + this.description + '\'' + ", isRelevance=" + this.isRelevance + ", a00='" + this.a00 + '\'' + ", isRead='" + this.isRead + '\'' + ", isEnabled='" + this.isEnabled + '\'' + ", userType=" + this.userType + ", isBuiltIn=" + this.isBuiltIn + ", nodeId='" + this.nodeId + '\'' + ", homePath='" + this.homePath + '\'' + ", groupId='" + this.groupId + '\'' + ", groupName='" + this.groupName + '\'' + ", isAdmin='" + this.isAdmin + '\'' + ", dataruleA01=" + this.dataruleA01 + ", binarydataruleA01='" + this.binarydataruleA01 + '\'' + ", pOrder='" + this.pOrder + '\'' + ", email='" + this.email + '\'' + ", phoneNumber='" + this.phoneNumber + '\'' + ", secretLevel=" + this.secretLevel + ", createUser='" + this.createUser + '\'' + ", createTime=" + this.createTime + ", updateUser='" + this.updateUser + '\'' + ", updateTime=" + this.updateTime + ", deleteUser='" + this.deleteUser + '\'' + ", deleteTime=" + this.deleteTime + ", lastUpdatePasswordTime=" + this.lastUpdatePasswordTime + ", errorLoginTimes=" + this.errorLoginTimes + ", disabledTime=" + this.disabledTime + ", lockedTime=" + this.lockedTime + ", lastLoginTime=" + this.lastLoginTime + ", isLocked='" + this.isLocked + '\'' + ", b00='" + this.b00 + '\'' + ", roles=" + Arrays.toString(this.roles) + ", deleteflag=" + this.deleteflag + ", effectiveDate=" + this.effectiveDate + ", failureDate=" + this.failureDate + '}';
    }

    public Integer getUserType() {
        return this.userType;
    }

    public void setUserType(Integer userType) {
        this.userType = userType;
    }

    public Integer getIsBuiltIn() {
        return this.isBuiltIn;
    }

    public void setIsBuiltIn(Integer isBuiltIn) {
        this.isBuiltIn = isBuiltIn;
    }

    public String getUserAuthId() {
        return userAuthId;
    }

    public void setUserAuthId(String userAuthId) {
        this.userAuthId = userAuthId;
    }
}
