package com.bdsoft.bigScreenExtract.sy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * 大屏-首页-支队指标表
 * @TableName DP_SY_ZDZBB
 */
@TableName(value ="DP_SY_ZDZBB")
public class DpSyZdzbb implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 
     */
    private Integer agrys;

    /**
     * 
     */
    private Integer zfrys;

    /**
     * 
     */
    private String zdid;

    /**
     * 
     */
    private String zdmc;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    public Long getId() {
        return id;
    }

    /**
     * 
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 
     */
    public Integer getAgrys() {
        return agrys;
    }

    /**
     * 
     */
    public void setAgrys(Integer agrys) {
        this.agrys = agrys;
    }

    /**
     * 
     */
    public Integer getZfrys() {
        return zfrys;
    }

    /**
     * 
     */
    public void setZfrys(Integer zfrys) {
        this.zfrys = zfrys;
    }

    /**
     * 
     */
    public String getZdid() {
        return zdid;
    }

    /**
     * 
     */
    public void setZdid(String zdid) {
        this.zdid = zdid;
    }

    /**
     * 
     */
    public String getZdmc() {
        return zdmc;
    }

    /**
     * 
     */
    public void setZdmc(String zdmc) {
        this.zdmc = zdmc;
    }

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
        DpSyZdzbb other = (DpSyZdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getAgrys() == null ? other.getAgrys() == null : this.getAgrys().equals(other.getAgrys()))
            && (this.getZfrys() == null ? other.getZfrys() == null : this.getZfrys().equals(other.getZfrys()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZdmc() == null ? other.getZdmc() == null : this.getZdmc().equals(other.getZdmc()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getAgrys() == null) ? 0 : getAgrys().hashCode());
        result = prime * result + ((getZfrys() == null) ? 0 : getZfrys().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZdmc() == null) ? 0 : getZdmc().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", agrys=").append(agrys);
        sb.append(", zfrys=").append(zfrys);
        sb.append(", zdid=").append(zdid);
        sb.append(", zdmc=").append(zdmc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}