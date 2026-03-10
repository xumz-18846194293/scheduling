package com.bdsoft.sharedinterface.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author 徐明志
 * @since 2022-06-27
 */
@TableName("AFAB10_CZ_PERSON_PHOTO")
@ApiModel(value="Afab10CzPersonPhoto对象", description="")
public class AfabCzPersonPhoto implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("BASIC_STAFF_CZ_ID")
    private String basicStaffCzId;

    @TableField("PSN")
    private String psn;

    @TableField("PHOTO")
    private byte[] photo;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;

    @TableField("ADDOTHERTIME")
    private Date addothertime;

    @TableField("EDITOTHERTIME")
    private Date editothertime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    public String getBasicStaffCzId() {
        return basicStaffCzId;
    }

    public void setBasicStaffCzId(String basicStaffCzId) {
        this.basicStaffCzId = basicStaffCzId;
    }
    public String getPsn() {
        return psn;
    }

    public void setPsn(String psn) {
        this.psn = psn;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    public Date getAddothertime() {
        return addothertime;
    }

    public void setAddothertime(Date addothertime) {
        this.addothertime = addothertime;
    }
    public Date getEditothertime() {
        return editothertime;
    }

    public void setEditothertime(Date editothertime) {
        this.editothertime = editothertime;
    }

    @Override
    public String toString() {
        return "Afab10CzPersonPhoto{" +
            "id=" + id +
            ", basicStaffCzId=" + basicStaffCzId +
            ", psn=" + psn +
            ", photo=" + photo +
            ", createDate=" + createDate +
            ", updateDate=" + updateDate +
            ", addothertime=" + addothertime +
            ", editothertime=" + editothertime +
        "}";
    }
}
