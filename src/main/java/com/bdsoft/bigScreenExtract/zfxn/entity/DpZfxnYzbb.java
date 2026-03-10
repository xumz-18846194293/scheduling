package com.bdsoft.bigScreenExtract.zfxn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 大屏-执法效能-月指标表
 * @TableName DP_ZFXN_YZBB
 */
@TableName(value ="DP_ZFXN_YZBB")
public class DpZfxnYzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 检查量
     */
    private Integer jcl;

    /**
     * 立案量
     */
    private Integer lal;

    /**
     * 处罚量
     */
    private Integer cfl;

    /**
     * 路检路查计划量
     */
    private BigDecimal ljlcjhl;

    /**
     * 入户检查计划量
     */
    private BigDecimal rhjcjhl;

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
     * 检查量
     */
    public Integer getJcl() {
        return jcl;
    }

    /**
     * 检查量
     */
    public void setJcl(Integer jcl) {
        this.jcl = jcl;
    }

    /**
     * 立案量
     */
    public Integer getLal() {
        return lal;
    }

    /**
     * 立案量
     */
    public void setLal(Integer lal) {
        this.lal = lal;
    }

    /**
     * 处罚量
     */
    public Integer getCfl() {
        return cfl;
    }

    /**
     * 处罚量
     */
    public void setCfl(Integer cfl) {
        this.cfl = cfl;
    }

    /**
     * 路检路查计划量
     */
    public BigDecimal getLjlcjhl() {
        return ljlcjhl;
    }

    /**
     * 路检路查计划量
     */
    public void setLjlcjhl(BigDecimal ljlcjhl) {
        this.ljlcjhl = ljlcjhl;
    }

    /**
     * 入户检查计划量
     */
    public BigDecimal getRhjcjhl() {
        return rhjcjhl;
    }

    /**
     * 入户检查计划量
     */
    public void setRhjcjhl(BigDecimal rhjcjhl) {
        this.rhjcjhl = rhjcjhl;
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
     * 月份
     */
    public String getYf() {
        return yf;
    }

    /**
     * 月份
     */
    public void setYf(String yf) {
        this.yf = yf;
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
        DpZfxnYzbb other = (DpZfxnYzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getJcl() == null ? other.getJcl() == null : this.getJcl().equals(other.getJcl()))
            && (this.getLal() == null ? other.getLal() == null : this.getLal().equals(other.getLal()))
            && (this.getCfl() == null ? other.getCfl() == null : this.getCfl().equals(other.getCfl()))
            && (this.getLjlcjhl() == null ? other.getLjlcjhl() == null : this.getLjlcjhl().equals(other.getLjlcjhl()))
            && (this.getRhjcjhl() == null ? other.getRhjcjhl() == null : this.getRhjcjhl().equals(other.getRhjcjhl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getYf() == null ? other.getYf() == null : this.getYf().equals(other.getYf()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getJcl() == null) ? 0 : getJcl().hashCode());
        result = prime * result + ((getLal() == null) ? 0 : getLal().hashCode());
        result = prime * result + ((getCfl() == null) ? 0 : getCfl().hashCode());
        result = prime * result + ((getLjlcjhl() == null) ? 0 : getLjlcjhl().hashCode());
        result = prime * result + ((getRhjcjhl() == null) ? 0 : getRhjcjhl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getYf() == null) ? 0 : getYf().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", jcl=").append(jcl);
        sb.append(", lal=").append(lal);
        sb.append(", cfl=").append(cfl);
        sb.append(", ljlcjhl=").append(ljlcjhl);
        sb.append(", rhjcjhl=").append(rhjcjhl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", yf=").append(yf);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}