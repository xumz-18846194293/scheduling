package com.bdsoft.dataTransformation.complaint.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 
 * @TableName WFXW
 */
@TableName(value ="WFXW")
@Data
public class Wfxw implements Serializable {
    /**
     * 
     */
    private String zdlbbh;

    /**
     * 
     */
    private String fid;

    /**
     * 
     */
    private String lbbm;

    /**
     * 
     */
    private String lbmc;

    /**
     * 
     */
    private String lbms;

    /**
     * 
     */
    private String zt;

    /**
     * 
     */
    private String czrybh;

    /**
     * 
     */
    private String czsj;

    /**
     * 
     */
    private String ztbz;

    /**
     * 
     */
    private String tbbz;

    /**
     * 
     */
    private String zdzt;

    /**
     * 
     */
    private String mbgs;

    /**
     * 
     */
    private String blmb;

    /**
     * 
     */
    private String descId;

    /**
     * 
     */
    private String bh;

    /**
     * 
     */
    private String pbh;

    /**
     * 
     */
    private String lbjc;

    /**
     * 
     */
    private String lbxz;

    /**
     * 
     */
    private String bz;

    /**
     * 
     */
    private String newBm;

    /**
     * 
     */
    private String wfxwCode;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Wfxw other = (Wfxw) that;
        return (this.getZdlbbh() == null ? other.getZdlbbh() == null : this.getZdlbbh().equals(other.getZdlbbh()))
            && (this.getFid() == null ? other.getFid() == null : this.getFid().equals(other.getFid()))
            && (this.getLbbm() == null ? other.getLbbm() == null : this.getLbbm().equals(other.getLbbm()))
            && (this.getLbmc() == null ? other.getLbmc() == null : this.getLbmc().equals(other.getLbmc()))
            && (this.getLbms() == null ? other.getLbms() == null : this.getLbms().equals(other.getLbms()))
            && (this.getZt() == null ? other.getZt() == null : this.getZt().equals(other.getZt()))
            && (this.getCzrybh() == null ? other.getCzrybh() == null : this.getCzrybh().equals(other.getCzrybh()))
            && (this.getCzsj() == null ? other.getCzsj() == null : this.getCzsj().equals(other.getCzsj()))
            && (this.getZtbz() == null ? other.getZtbz() == null : this.getZtbz().equals(other.getZtbz()))
            && (this.getTbbz() == null ? other.getTbbz() == null : this.getTbbz().equals(other.getTbbz()))
            && (this.getZdzt() == null ? other.getZdzt() == null : this.getZdzt().equals(other.getZdzt()))
            && (this.getMbgs() == null ? other.getMbgs() == null : this.getMbgs().equals(other.getMbgs()))
            && (this.getBlmb() == null ? other.getBlmb() == null : this.getBlmb().equals(other.getBlmb()))
            && (this.getDescId() == null ? other.getDescId() == null : this.getDescId().equals(other.getDescId()))
            && (this.getBh() == null ? other.getBh() == null : this.getBh().equals(other.getBh()))
            && (this.getPbh() == null ? other.getPbh() == null : this.getPbh().equals(other.getPbh()))
            && (this.getLbjc() == null ? other.getLbjc() == null : this.getLbjc().equals(other.getLbjc()))
            && (this.getLbxz() == null ? other.getLbxz() == null : this.getLbxz().equals(other.getLbxz()))
            && (this.getBz() == null ? other.getBz() == null : this.getBz().equals(other.getBz()))
            && (this.getNewBm() == null ? other.getNewBm() == null : this.getNewBm().equals(other.getNewBm()))
            && (this.getWfxwCode() == null ? other.getWfxwCode() == null : this.getWfxwCode().equals(other.getWfxwCode()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getZdlbbh() == null) ? 0 : getZdlbbh().hashCode());
        result = prime * result + ((getFid() == null) ? 0 : getFid().hashCode());
        result = prime * result + ((getLbbm() == null) ? 0 : getLbbm().hashCode());
        result = prime * result + ((getLbmc() == null) ? 0 : getLbmc().hashCode());
        result = prime * result + ((getLbms() == null) ? 0 : getLbms().hashCode());
        result = prime * result + ((getZt() == null) ? 0 : getZt().hashCode());
        result = prime * result + ((getCzrybh() == null) ? 0 : getCzrybh().hashCode());
        result = prime * result + ((getCzsj() == null) ? 0 : getCzsj().hashCode());
        result = prime * result + ((getZtbz() == null) ? 0 : getZtbz().hashCode());
        result = prime * result + ((getTbbz() == null) ? 0 : getTbbz().hashCode());
        result = prime * result + ((getZdzt() == null) ? 0 : getZdzt().hashCode());
        result = prime * result + ((getMbgs() == null) ? 0 : getMbgs().hashCode());
        result = prime * result + ((getBlmb() == null) ? 0 : getBlmb().hashCode());
        result = prime * result + ((getDescId() == null) ? 0 : getDescId().hashCode());
        result = prime * result + ((getBh() == null) ? 0 : getBh().hashCode());
        result = prime * result + ((getPbh() == null) ? 0 : getPbh().hashCode());
        result = prime * result + ((getLbjc() == null) ? 0 : getLbjc().hashCode());
        result = prime * result + ((getLbxz() == null) ? 0 : getLbxz().hashCode());
        result = prime * result + ((getBz() == null) ? 0 : getBz().hashCode());
        result = prime * result + ((getNewBm() == null) ? 0 : getNewBm().hashCode());
        result = prime * result + ((getWfxwCode() == null) ? 0 : getWfxwCode().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", zdlbbh=").append(zdlbbh);
        sb.append(", fid=").append(fid);
        sb.append(", lbbm=").append(lbbm);
        sb.append(", lbmc=").append(lbmc);
        sb.append(", lbms=").append(lbms);
        sb.append(", zt=").append(zt);
        sb.append(", czrybh=").append(czrybh);
        sb.append(", czsj=").append(czsj);
        sb.append(", ztbz=").append(ztbz);
        sb.append(", tbbz=").append(tbbz);
        sb.append(", zdzt=").append(zdzt);
        sb.append(", mbgs=").append(mbgs);
        sb.append(", blmb=").append(blmb);
        sb.append(", descId=").append(descId);
        sb.append(", bh=").append(bh);
        sb.append(", pbh=").append(pbh);
        sb.append(", lbjc=").append(lbjc);
        sb.append(", lbxz=").append(lbxz);
        sb.append(", bz=").append(bz);
        sb.append(", newBm=").append(newBm);
        sb.append(", wfxwCode=").append(wfxwCode);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}