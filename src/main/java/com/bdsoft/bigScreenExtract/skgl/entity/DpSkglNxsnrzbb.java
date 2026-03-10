package com.bdsoft.bigScreenExtract.skgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-时空规律-年显示内容指标表
 * @TableName DP_SKGL_NXSNRZBB
 */
@TableName(value ="DP_SKGL_NXSNRZBB")
public class DpSkglNxsnrzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 总量
     */
    private Integer zl;

    /**
     * 业内总量
     */
    private Integer ynzl;

    /**
     * 非法总量
     */
    private Integer ffzl;

    /**
     * 运政业内量
     */
    private Integer yzynl;

    /**
     * 运政非法量
     */
    private Integer yzffl;

    /**
     * 路政业内量
     */
    private Integer lzynl;

    /**
     * 路政非法量
     */
    private Integer lzffl;

    /**
     * 轨道业内量
     */
    private Integer gdynl;

    /**
     * 轨道非法量
     */
    private Integer gdffl;

    /**
     * 公交业内量
     */
    private Integer gjynl;

    /**
     * 公交非法量
     */
    private Integer gjffl;

    /**
     * 质监业内量
     */
    private Integer zjynl;

    /**
     * 质监非法量
     */
    private Integer zjffl;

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
     * 显示内容编号
     */
    private String xsnrbh;

    /**
     * 显示内容
     */
    private String xsnr;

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
     * 总量
     */
    public Integer getZl() {
        return zl;
    }

    /**
     * 总量
     */
    public void setZl(Integer zl) {
        this.zl = zl;
    }

    /**
     * 业内总量
     */
    public Integer getYnzl() {
        return ynzl;
    }

    /**
     * 业内总量
     */
    public void setYnzl(Integer ynzl) {
        this.ynzl = ynzl;
    }

    /**
     * 非法总量
     */
    public Integer getFfzl() {
        return ffzl;
    }

    /**
     * 非法总量
     */
    public void setFfzl(Integer ffzl) {
        this.ffzl = ffzl;
    }

    /**
     * 运政业内量
     */
    public Integer getYzynl() {
        return yzynl;
    }

    /**
     * 运政业内量
     */
    public void setYzynl(Integer yzynl) {
        this.yzynl = yzynl;
    }

    /**
     * 运政非法量
     */
    public Integer getYzffl() {
        return yzffl;
    }

    /**
     * 运政非法量
     */
    public void setYzffl(Integer yzffl) {
        this.yzffl = yzffl;
    }

    /**
     * 路政业内量
     */
    public Integer getLzynl() {
        return lzynl;
    }

    /**
     * 路政业内量
     */
    public void setLzynl(Integer lzynl) {
        this.lzynl = lzynl;
    }

    /**
     * 路政非法量
     */
    public Integer getLzffl() {
        return lzffl;
    }

    /**
     * 路政非法量
     */
    public void setLzffl(Integer lzffl) {
        this.lzffl = lzffl;
    }

    /**
     * 轨道业内量
     */
    public Integer getGdynl() {
        return gdynl;
    }

    /**
     * 轨道业内量
     */
    public void setGdynl(Integer gdynl) {
        this.gdynl = gdynl;
    }

    /**
     * 轨道非法量
     */
    public Integer getGdffl() {
        return gdffl;
    }

    /**
     * 轨道非法量
     */
    public void setGdffl(Integer gdffl) {
        this.gdffl = gdffl;
    }

    /**
     * 公交业内量
     */
    public Integer getGjynl() {
        return gjynl;
    }

    /**
     * 公交业内量
     */
    public void setGjynl(Integer gjynl) {
        this.gjynl = gjynl;
    }

    /**
     * 公交非法量
     */
    public Integer getGjffl() {
        return gjffl;
    }

    /**
     * 公交非法量
     */
    public void setGjffl(Integer gjffl) {
        this.gjffl = gjffl;
    }

    /**
     * 质监业内量
     */
    public Integer getZjynl() {
        return zjynl;
    }

    /**
     * 质监业内量
     */
    public void setZjynl(Integer zjynl) {
        this.zjynl = zjynl;
    }

    /**
     * 质监非法量
     */
    public Integer getZjffl() {
        return zjffl;
    }

    /**
     * 质监非法量
     */
    public void setZjffl(Integer zjffl) {
        this.zjffl = zjffl;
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
     * 显示内容编号
     */
    public String getXsnrbh() {
        return xsnrbh;
    }

    /**
     * 显示内容编号
     */
    public void setXsnrbh(String xsnrbh) {
        this.xsnrbh = xsnrbh;
    }

    /**
     * 显示内容
     */
    public String getXsnr() {
        return xsnr;
    }

    /**
     * 显示内容
     */
    public void setXsnr(String xsnr) {
        this.xsnr = xsnr;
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
        DpSkglNxsnrzbb other = (DpSkglNxsnrzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getZl() == null ? other.getZl() == null : this.getZl().equals(other.getZl()))
            && (this.getYnzl() == null ? other.getYnzl() == null : this.getYnzl().equals(other.getYnzl()))
            && (this.getFfzl() == null ? other.getFfzl() == null : this.getFfzl().equals(other.getFfzl()))
            && (this.getYzynl() == null ? other.getYzynl() == null : this.getYzynl().equals(other.getYzynl()))
            && (this.getYzffl() == null ? other.getYzffl() == null : this.getYzffl().equals(other.getYzffl()))
            && (this.getLzynl() == null ? other.getLzynl() == null : this.getLzynl().equals(other.getLzynl()))
            && (this.getLzffl() == null ? other.getLzffl() == null : this.getLzffl().equals(other.getLzffl()))
            && (this.getGdynl() == null ? other.getGdynl() == null : this.getGdynl().equals(other.getGdynl()))
            && (this.getGdffl() == null ? other.getGdffl() == null : this.getGdffl().equals(other.getGdffl()))
            && (this.getGjynl() == null ? other.getGjynl() == null : this.getGjynl().equals(other.getGjynl()))
            && (this.getGjffl() == null ? other.getGjffl() == null : this.getGjffl().equals(other.getGjffl()))
            && (this.getZjynl() == null ? other.getZjynl() == null : this.getZjynl().equals(other.getZjynl()))
            && (this.getZjffl() == null ? other.getZjffl() == null : this.getZjffl().equals(other.getZjffl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNf() == null ? other.getNf() == null : this.getNf().equals(other.getNf()))
            && (this.getXsnrbh() == null ? other.getXsnrbh() == null : this.getXsnrbh().equals(other.getXsnrbh()))
            && (this.getXsnr() == null ? other.getXsnr() == null : this.getXsnr().equals(other.getXsnr()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getZl() == null) ? 0 : getZl().hashCode());
        result = prime * result + ((getYnzl() == null) ? 0 : getYnzl().hashCode());
        result = prime * result + ((getFfzl() == null) ? 0 : getFfzl().hashCode());
        result = prime * result + ((getYzynl() == null) ? 0 : getYzynl().hashCode());
        result = prime * result + ((getYzffl() == null) ? 0 : getYzffl().hashCode());
        result = prime * result + ((getLzynl() == null) ? 0 : getLzynl().hashCode());
        result = prime * result + ((getLzffl() == null) ? 0 : getLzffl().hashCode());
        result = prime * result + ((getGdynl() == null) ? 0 : getGdynl().hashCode());
        result = prime * result + ((getGdffl() == null) ? 0 : getGdffl().hashCode());
        result = prime * result + ((getGjynl() == null) ? 0 : getGjynl().hashCode());
        result = prime * result + ((getGjffl() == null) ? 0 : getGjffl().hashCode());
        result = prime * result + ((getZjynl() == null) ? 0 : getZjynl().hashCode());
        result = prime * result + ((getZjffl() == null) ? 0 : getZjffl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNf() == null) ? 0 : getNf().hashCode());
        result = prime * result + ((getXsnrbh() == null) ? 0 : getXsnrbh().hashCode());
        result = prime * result + ((getXsnr() == null) ? 0 : getXsnr().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", zl=").append(zl);
        sb.append(", ynzl=").append(ynzl);
        sb.append(", ffzl=").append(ffzl);
        sb.append(", yzynl=").append(yzynl);
        sb.append(", yzffl=").append(yzffl);
        sb.append(", lzynl=").append(lzynl);
        sb.append(", lzffl=").append(lzffl);
        sb.append(", gdynl=").append(gdynl);
        sb.append(", gdffl=").append(gdffl);
        sb.append(", gjynl=").append(gjynl);
        sb.append(", gjffl=").append(gjffl);
        sb.append(", zjynl=").append(zjynl);
        sb.append(", zjffl=").append(zjffl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nf=").append(nf);
        sb.append(", xsnrbh=").append(xsnrbh);
        sb.append(", xsnr=").append(xsnr);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}