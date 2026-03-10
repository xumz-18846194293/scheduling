package com.bdsoft.bigScreenExtract.sy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 大屏首页-大屏-首页-年或月支队指标表
 * @TableName DP_SY_NYZDZBB
 */
@TableName(value ="DP_SY_NYZDZBB")
@Data
public class DpSyNyzdzbb implements Serializable {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 参与执法人员数
     */
    private Integer cyzfrys;

    /**
     * 创建时间
     */
    private Date cjsj;

    /**
     * 更新时间
     */
    private Date gxsj;

    /**
     * 年份
     */
    private String nf;

    /**
     * 月份
     */
    private String yf;

    /**
     * 支队id
     */
    private String zdid;

    /**
     * 支队
     */
    private String zd;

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
        DpSyNyzdzbb other = (DpSyNyzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getCyzfrys() == null ? other.getCyzfrys() == null : this.getCyzfrys().equals(other.getCyzfrys()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getYf() == null ? other.getYf() == null : this.getYf().equals(other.getYf()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getCyzfrys() == null) ? 0 : getCyzfrys().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getYf() == null) ? 0 : getYf().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZd() == null) ? 0 : getZd().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", cyzfrys=").append(cyzfrys);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", yf=").append(yf);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}