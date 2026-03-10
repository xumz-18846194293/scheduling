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
 * @TableName DP_ZFXN_RZDZBB
 */
@TableName(value ="DP_ZFXN_RZDZBB")
public class DpZfxnRzdzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 案件量
     */
    private Integer ajl;

    /**
     * 执法人员数
     */
    private BigDecimal zfrys;

    /**
     * 结案量
     */
    private Integer jal;

    /**
     * 罚没款总量
     */
    private BigDecimal fmkzl;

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
     * 创建时间
     */
    private Date cjsj;

    /**
     * 更新时间
     */
    private Date gxsj;

    /**
     * 年月日
     */
    private String nyr;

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
     * 警告量
     */
    private Integer jgl;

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
     * 案件量
     */
    public Integer getAjl() {
        return ajl;
    }

    /**
     * 案件量
     */
    public void setAjl(Integer ajl) {
        this.ajl = ajl;
    }

    /**
     * 执法人员数
     */
    public BigDecimal getZfrys() {
        return zfrys;
    }

    /**
     * 执法人员数
     */
    public void setZfrys(BigDecimal zfrys) {
        this.zfrys = zfrys;
    }

    /**
     * 结案量
     */
    public Integer getJal() {
        return jal;
    }

    /**
     * 结案量
     */
    public void setJal(Integer jal) {
        this.jal = jal;
    }

    /**
     * 罚没款总量
     */
    public BigDecimal getFmkzl() {
        return fmkzl;
    }

    /**
     * 罚没款总量
     */
    public void setFmkzl(BigDecimal fmkzl) {
        this.fmkzl = fmkzl;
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
     * 年月日
     */
    public String getNyr() {
        return nyr;
    }

    /**
     * 年月日
     */
    public void setNyr(String nyr) {
        this.nyr = nyr;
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
     * 警告量
     */
    public Integer getJgl() {
        return jgl;
    }

    /**
     * 警告量
     */
    public void setJgl(Integer jgl) {
        this.jgl = jgl;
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
        DpZfxnRzdzbb other = (DpZfxnRzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getAjl() == null ? other.getAjl() == null : this.getAjl().equals(other.getAjl()))
            && (this.getZfrys() == null ? other.getZfrys() == null : this.getZfrys().equals(other.getZfrys()))
            && (this.getJal() == null ? other.getJal() == null : this.getJal().equals(other.getJal()))
            && (this.getFmkzl() == null ? other.getFmkzl() == null : this.getFmkzl().equals(other.getFmkzl()))
            && (this.getJcl() == null ? other.getJcl() == null : this.getJcl().equals(other.getJcl()))
            && (this.getLal() == null ? other.getLal() == null : this.getLal().equals(other.getLal()))
            && (this.getCfl() == null ? other.getCfl() == null : this.getCfl().equals(other.getCfl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNyr() == null ? other.getNyr() == null : this.getNyr().equals(other.getNyr()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()))
            && (this.getHybm() == null ? other.getHybm() == null : this.getHybm().equals(other.getHybm()))
            && (this.getHy() == null ? other.getHy() == null : this.getHy().equals(other.getHy()))
            && (this.getJgl() == null ? other.getJgl() == null : this.getJgl().equals(other.getJgl()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getAjl() == null) ? 0 : getAjl().hashCode());
        result = prime * result + ((getZfrys() == null) ? 0 : getZfrys().hashCode());
        result = prime * result + ((getJal() == null) ? 0 : getJal().hashCode());
        result = prime * result + ((getFmkzl() == null) ? 0 : getFmkzl().hashCode());
        result = prime * result + ((getJcl() == null) ? 0 : getJcl().hashCode());
        result = prime * result + ((getLal() == null) ? 0 : getLal().hashCode());
        result = prime * result + ((getCfl() == null) ? 0 : getCfl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNyr() == null) ? 0 : getNyr().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZd() == null) ? 0 : getZd().hashCode());
        result = prime * result + ((getHybm() == null) ? 0 : getHybm().hashCode());
        result = prime * result + ((getHy() == null) ? 0 : getHy().hashCode());
        result = prime * result + ((getJgl() == null) ? 0 : getJgl().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", ajl=").append(ajl);
        sb.append(", zfrys=").append(zfrys);
        sb.append(", jal=").append(jal);
        sb.append(", fmkzl=").append(fmkzl);
        sb.append(", jcl=").append(jcl);
        sb.append(", lal=").append(lal);
        sb.append(", cfl=").append(cfl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nyr=").append(nyr);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", hybm=").append(hybm);
        sb.append(", hy=").append(hy);
        sb.append(", jgl=").append(jgl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}