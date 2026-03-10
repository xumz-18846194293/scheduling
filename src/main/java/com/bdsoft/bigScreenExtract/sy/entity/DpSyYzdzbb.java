package com.bdsoft.bigScreenExtract.sy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 大屏-首页-月支队指标表
 * @TableName DP_SY_YZDZBB
 */
@TableName(value ="DP_SY_YZDZBB")
public class DpSyYzdzbb implements Serializable {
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
     * 处罚决定量
     */
    private Integer cfjdl;

    /**
     * 收缴罚没款
     */
    private BigDecimal sjfmk;

//    /**
//     * 执法人员
//     */
//    private BigDecimal zfry;

    /**
     * 执法车辆
     */
    private BigDecimal zfcl;

    /**
     * 执法量
     */
    private BigDecimal zfl;

//    /**
//     * 参与执法人员数
//     */
//    private BigDecimal cyzfrys;
//
//    /**
//     * 执法考试通过人数
//     */
//    private BigDecimal zfkstgrs;

    /**
     * 结案案件数
     */
    private Integer jaajs;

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
     * 处罚决定量
     */
    public Integer getCfjdl() {
        return cfjdl;
    }

    /**
     * 处罚决定量
     */
    public void setCfjdl(Integer cfjdl) {
        this.cfjdl = cfjdl;
    }

    /**
     * 收缴罚没款
     */
    public BigDecimal getSjfmk() {
        return sjfmk;
    }

    /**
     * 收缴罚没款
     */
    public void setSjfmk(BigDecimal sjfmk) {
        this.sjfmk = sjfmk;
    }

    /**
     * 执法车辆
     */
    public BigDecimal getZfcl() {
        return zfcl;
    }

    /**
     * 执法车辆
     */
    public void setZfcl(BigDecimal zfcl) {
        this.zfcl = zfcl;
    }

    /**
     * 执法量
     */
    public BigDecimal getZfl() {
        return zfl;
    }

    /**
     * 执法量
     */
    public void setZfl(BigDecimal zfl) {
        this.zfl = zfl;
    }

    /**
     * 结案案件数
     */
    public Integer getJaajs() {
        return jaajs;
    }

    /**
     * 结案案件数
     */
    public void setJaajs(Integer jaajs) {
        this.jaajs = jaajs;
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
        DpSyYzdzbb other = (DpSyYzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getJcl() == null ? other.getJcl() == null : this.getJcl().equals(other.getJcl()))
            && (this.getLal() == null ? other.getLal() == null : this.getLal().equals(other.getLal()))
            && (this.getCfjdl() == null ? other.getCfjdl() == null : this.getCfjdl().equals(other.getCfjdl()))
            && (this.getSjfmk() == null ? other.getSjfmk() == null : this.getSjfmk().equals(other.getSjfmk()))
            && (this.getZfcl() == null ? other.getZfcl() == null : this.getZfcl().equals(other.getZfcl()))
            && (this.getZfl() == null ? other.getZfl() == null : this.getZfl().equals(other.getZfl()))
            && (this.getJaajs() == null ? other.getJaajs() == null : this.getJaajs().equals(other.getJaajs()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getYf() == null ? other.getYf() == null : this.getYf().equals(other.getYf()))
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
        result = prime * result + ((getJcl() == null) ? 0 : getJcl().hashCode());
        result = prime * result + ((getLal() == null) ? 0 : getLal().hashCode());
        result = prime * result + ((getCfjdl() == null) ? 0 : getCfjdl().hashCode());
        result = prime * result + ((getSjfmk() == null) ? 0 : getSjfmk().hashCode());
        result = prime * result + ((getZfcl() == null) ? 0 : getZfcl().hashCode());
        result = prime * result + ((getZfl() == null) ? 0 : getZfl().hashCode());
        result = prime * result + ((getJaajs() == null) ? 0 : getJaajs().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getYf() == null) ? 0 : getYf().hashCode());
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
        sb.append(", jcl=").append(jcl);
        sb.append(", lal=").append(lal);
        sb.append(", cfjdl=").append(cfjdl);
        sb.append(", sjfmk=").append(sjfmk);
        sb.append(", zfcl=").append(zfcl);
        sb.append(", zfl=").append(zfl);
        sb.append(", jaajs=").append(jaajs);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", yf=").append(yf);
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