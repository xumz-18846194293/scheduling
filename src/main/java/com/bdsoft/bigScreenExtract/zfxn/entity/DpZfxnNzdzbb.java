package com.bdsoft.bigScreenExtract.zfxn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 大屏-执法效能-年支队指标表
 * @TableName DP_ZFXN_NZDZBB
 */
@TableName(value ="DP_ZFXN_NZDZBB")
public class DpZfxnNzdzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 路检路查完成量
     */
    private BigDecimal ljlcwcl;

    /**
     * 入户检查完成量
     */
    private BigDecimal rhjcwcl;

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
     * 支队ID
     */
    private String zdid;

    /**
     * 支队
     */
    private String zd;

    /**
     * 行业ID
     */
    private String hybm;

    /**
     * 行业
     */
    private String hy;

    /**
     * 路检路查计划量
     */
    private Integer ljlcjhl;

    /**
     * 入户检查计划量
     */
    private Integer rhjcjhl;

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
     * 路检路查完成量
     */
    public BigDecimal getLjlcwcl() {
        return ljlcwcl;
    }

    /**
     * 路检路查完成量
     */
    public void setLjlcwcl(BigDecimal ljlcwcl) {
        this.ljlcwcl = ljlcwcl;
    }

    /**
     * 入户检查完成量
     */
    public BigDecimal getRhjcwcl() {
        return rhjcwcl;
    }

    /**
     * 入户检查完成量
     */
    public void setRhjcwcl(BigDecimal rhjcwcl) {
        this.rhjcwcl = rhjcwcl;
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

    /**
     * 支队ID
     */
    public String getZdid() {
        return zdid;
    }

    /**
     * 支队ID
     */
    public void setZdid(String zdid) {
        this.zdid = zdid;
    }

    /**
     * 支队
     */
    public String getZd() {
        return zd;
    }

    /**
     * 支队
     */
    public void setZd(String zd) {
        this.zd = zd;
    }

    /**
     * 行业ID
     */
    public String getHybm() {
        return hybm;
    }

    /**
     * 行业ID
     */
    public void setHybm(String hybm) {
        this.hybm = hybm;
    }

    /**
     * 行业
     */
    public String getHy() {
        return hy;
    }

    /**
     * 行业
     */
    public void setHy(String hy) {
        this.hy = hy;
    }

    /**
     * 路检路查计划量
     */
    public Integer getLjlcjhl() {
        return ljlcjhl;
    }

    /**
     * 路检路查计划量
     */
    public void setLjlcjhl(Integer ljlcjhl) {
        this.ljlcjhl = ljlcjhl;
    }

    /**
     * 入户检查计划量
     */
    public Integer getRhjcjhl() {
        return rhjcjhl;
    }

    /**
     * 入户检查计划量
     */
    public void setRhjcjhl(Integer rhjcjhl) {
        this.rhjcjhl = rhjcjhl;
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
        DpZfxnNzdzbb other = (DpZfxnNzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getLjlcwcl() == null ? other.getLjlcwcl() == null : this.getLjlcwcl().equals(other.getLjlcwcl()))
            && (this.getRhjcwcl() == null ? other.getRhjcwcl() == null : this.getRhjcwcl().equals(other.getRhjcwcl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()))
            && (this.getHybm() == null ? other.getHybm() == null : this.getHybm().equals(other.getHybm()))
            && (this.getHy() == null ? other.getHy() == null : this.getHy().equals(other.getHy()))
            && (this.getLjlcjhl() == null ? other.getLjlcjhl() == null : this.getLjlcjhl().equals(other.getLjlcjhl()))
            && (this.getRhjcjhl() == null ? other.getRhjcjhl() == null : this.getRhjcjhl().equals(other.getRhjcjhl()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getLjlcwcl() == null) ? 0 : getLjlcwcl().hashCode());
        result = prime * result + ((getRhjcwcl() == null) ? 0 : getRhjcwcl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZd() == null) ? 0 : getZd().hashCode());
        result = prime * result + ((getHybm() == null) ? 0 : getHybm().hashCode());
        result = prime * result + ((getHy() == null) ? 0 : getHy().hashCode());
        result = prime * result + ((getLjlcjhl() == null) ? 0 : getLjlcjhl().hashCode());
        result = prime * result + ((getRhjcjhl() == null) ? 0 : getRhjcjhl().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", ljlcwcl=").append(ljlcwcl);
        sb.append(", rhjcwcl=").append(rhjcwcl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", hybm=").append(hybm);
        sb.append(", hy=").append(hy);
        sb.append(", ljlcjhl=").append(ljlcjhl);
        sb.append(", rhjcjhl=").append(rhjcjhl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}