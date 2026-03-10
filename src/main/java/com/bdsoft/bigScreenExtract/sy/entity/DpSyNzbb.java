package com.bdsoft.bigScreenExtract.sy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-首页-年指标表
 *
 * @TableName DP_SY_NZBB
 */
@TableName(value = "DP_SY_NZBB")
public class DpSyNzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 投诉举报量
     */
    private Integer tsjbl;

    /**
     * 投诉举报受理量
     */
    private Integer tsjbsll;

    /**
     * 数据类型编码
     */
    private String sjlxbm;

    /**
     * 名称
     */
    private String mc;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 主键ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 创建时间
     */
    public Date getCjsj() {
        return cjsj;
    }

    /**
     * 创建时间
     */
    public void setCjsj(Date cjsj) {
        this.cjsj = cjsj;
    }

    /**
     * 更新时间
     */
    public Date getGxsj() {
        return gxsj;
    }

    /**
     * 更新时间
     */
    public void setGxsj(Date gxsj) {
        this.gxsj = gxsj;
    }

    /**
     * 年份
     */
    public String getNf() {
        return nf;
    }

    /**
     * 年份
     */
    public void setNf(String nf) {
        this.nf = nf;
    }

    public Integer getTsjbl() {
        return tsjbl;
    }

    public void setTsjbl(Integer tsjbl) {
        this.tsjbl = tsjbl;
    }

    public Integer getTsjbsll() {
        return tsjbsll;
    }

    public void setTsjbsll(Integer tsjbsll) {
        this.tsjbsll = tsjbsll;
    }

    public String getSjlxbm() {
        return sjlxbm;
    }

    public void setSjlxbm(String sjlxbm) {
        this.sjlxbm = sjlxbm;
    }

    public String getMc() {
        return mc;
    }

    public void setMc(String mc) {
        this.mc = mc;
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
        DpSyNzbb other = (DpSyNzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getTsjbl() == null ? other.getTsjbl() == null : this.getTsjbl().equals(other.getTsjbl()))
                && (this.getTsjbsll() == null ? other.getTsjbsll() == null : this.getTsjbsll().equals(other.getTsjbsll()))
                && (this.getSjlxbm() == null ? other.getSjlxbm() == null : this.getSjlxbm().equals(other.getSjlxbm()))
                && (this.getMc() == null ? other.getMc() == null : this.getMc().equals(other.getMc()))
                && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
                && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
                && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getTsjbl() == null) ? 0 : getTsjbl().hashCode());
        result = prime * result + ((getTsjbsll() == null) ? 0 : getTsjbsll().hashCode());
        result = prime * result + ((getSjlxbm() == null) ? 0 : getSjlxbm().hashCode());
        result = prime * result + ((getMc() == null) ? 0 : getMc().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", tsjbl=").append(tsjbl);
        sb.append(", tsjbsll=").append(tsjbsll);
        sb.append(", sjlxbm=").append(sjlxbm);
        sb.append(", mc=").append(mc);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}