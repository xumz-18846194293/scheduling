package com.bdsoft.bigScreenExtract.skgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-时空规律-年合法运政指标表
 * @TableName DP_SKGL_NHFYZZBB
 */
@TableName(value ="DP_SKGL_NHFYZZBB")
public class DpSkglNhfyzzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 处罚量
     */
    private Integer cfl;

    /**
     * 企业名称
     */
    private String qymc;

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
     * 合法运政编号
     */
    private String hfyzbh;

    /**
     * 合法运政
     */
    private String hfyz;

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
     * 企业名称
     */
    public String getQymc() {
        return qymc;
    }

    /**
     * 企业名称
     */
    public void setQymc(String qymc) {
        this.qymc = qymc;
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
     * 合法运政编号
     */
    public String getHfyzbh() {
        return hfyzbh;
    }

    /**
     * 合法运政编号
     */
    public void setHfyzbh(String hfyzbh) {
        this.hfyzbh = hfyzbh;
    }

    /**
     * 合法运政
     */
    public String getHfyz() {
        return hfyz;
    }

    /**
     * 合法运政
     */
    public void setHfyz(String hfyz) {
        this.hfyz = hfyz;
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
        DpSkglNhfyzzbb other = (DpSkglNhfyzzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getCfl() == null ? other.getCfl() == null : this.getCfl().equals(other.getCfl()))
            && (this.getQymc() == null ? other.getQymc() == null : this.getQymc().equals(other.getQymc()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getHfyzbh() == null ? other.getHfyzbh() == null : this.getHfyzbh().equals(other.getHfyzbh()))
            && (this.getHfyz() == null ? other.getHfyz() == null : this.getHfyz().equals(other.getHfyz()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getCfl() == null) ? 0 : getCfl().hashCode());
        result = prime * result + ((getQymc() == null) ? 0 : getQymc().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getHfyzbh() == null) ? 0 : getHfyzbh().hashCode());
        result = prime * result + ((getHfyz() == null) ? 0 : getHfyz().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", cfl=").append(cfl);
        sb.append(", qymc=").append(qymc);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", hfyzbh=").append(hfyzbh);
        sb.append(", hfyz=").append(hfyz);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}