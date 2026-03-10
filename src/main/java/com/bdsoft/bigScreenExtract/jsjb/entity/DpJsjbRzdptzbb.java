package com.bdsoft.bigScreenExtract.jsjb.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-接诉即办-日支队平台指标表
 * @TableName DP_JSJB_RZDPTZBB
 */
@TableName(value ="DP_JSJB_RZDPTZBB")
@Data
public class DpJsjbRzdptzbb implements Serializable {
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
     * 12345平台数量
     */
    private Integer ptysl;

    /**
     * 12328平台数量
     */
    private Integer ptesl;

    /**
     * 市政府信访举报平台数量
     */
    private Integer ptszfsl;

    /**
     * 总队承接电话、来访举报数量
     */
    private Integer ptzdsl;

    /**
     * 新闻媒体、网络平台曝光数量
     */
    private Integer ptmtsl;

    /**
     * 领导交办案件数量
     */
    private Integer ptldjbajsl;

    /**
     * 其他数量
     */
    private Integer ptqtsl;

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
     * 显示内容编号
     */
    private String xsnrbh;

    /**
     * 显示内容
     */
    private String xsnr;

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
        DpJsjbRzdptzbb other = (DpJsjbRzdptzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getZl() == null ? other.getZl() == null : this.getZl().equals(other.getZl()))
            && (this.getPtysl() == null ? other.getPtysl() == null : this.getPtysl().equals(other.getPtysl()))
            && (this.getPtesl() == null ? other.getPtesl() == null : this.getPtesl().equals(other.getPtesl()))
            && (this.getPtszfsl() == null ? other.getPtszfsl() == null : this.getPtszfsl().equals(other.getPtszfsl()))
            && (this.getPtzdsl() == null ? other.getPtzdsl() == null : this.getPtzdsl().equals(other.getPtzdsl()))
            && (this.getPtmtsl() == null ? other.getPtmtsl() == null : this.getPtmtsl().equals(other.getPtmtsl()))
            && (this.getPtldjbajsl() == null ? other.getPtldjbajsl() == null : this.getPtldjbajsl().equals(other.getPtldjbajsl()))
            && (this.getPtqtsl() == null ? other.getPtqtsl() == null : this.getPtqtsl().equals(other.getPtqtsl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNyr() == null ? other.getNyr() == null : this.getNyr().equals(other.getNyr()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()))
            && (this.getXsnrbh() == null ? other.getXsnrbh() == null : this.getXsnrbh().equals(other.getXsnrbh()))
            && (this.getXsnr() == null ? other.getXsnr() == null : this.getXsnr().equals(other.getXsnr()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getZl() == null) ? 0 : getZl().hashCode());
        result = prime * result + ((getPtysl() == null) ? 0 : getPtysl().hashCode());
        result = prime * result + ((getPtesl() == null) ? 0 : getPtesl().hashCode());
        result = prime * result + ((getPtszfsl() == null) ? 0 : getPtszfsl().hashCode());
        result = prime * result + ((getPtzdsl() == null) ? 0 : getPtzdsl().hashCode());
        result = prime * result + ((getPtmtsl() == null) ? 0 : getPtmtsl().hashCode());
        result = prime * result + ((getPtldjbajsl() == null) ? 0 : getPtldjbajsl().hashCode());
        result = prime * result + ((getPtqtsl() == null) ? 0 : getPtqtsl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNyr() == null) ? 0 : getNyr().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZd() == null) ? 0 : getZd().hashCode());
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
        sb.append(", ptysl=").append(ptysl);
        sb.append(", ptesl=").append(ptesl);
        sb.append(", ptszfsl=").append(ptszfsl);
        sb.append(", ptzdsl=").append(ptzdsl);
        sb.append(", ptmtsl=").append(ptmtsl);
        sb.append(", ptldjbajsl=").append(ptldjbajsl);
        sb.append(", ptqtsl=").append(ptqtsl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nyr=").append(nyr);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", xsnrbh=").append(xsnrbh);
        sb.append(", xsnr=").append(xsnr);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}