package com.bdsoft.bigScreenExtract.jsjb.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-接诉即办-日支队平台指标表
 * @TableName DP_JSJB_RZDZBB
 */
@TableName(value ="DP_JSJB_RZDZBB")
@Data
public class DpJsjbRzdzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 接收数量
     */
    private Integer jssl;

    /**
     * 退回数量
     */
    private Integer thsl;

    /**
     * 承办数量
     */
    private Integer cbsl;

    /**
     * 办结数量
     */
    private Integer bjsl;

    /**
     * 支队响应量
     */
    private Integer zdxyl;

    /**
     * 支队解决量
     */
    private Integer zdjjl;

    /**
     * 支队满意量
     */
    private Integer zdmyl;

    /**
     * 市考核响应量
     */
    private Integer skhxyl;

    /**
     * 市考核解决量
     */
    private Integer skhjjl;

    /**
     * 市考核满意量
     */
    private Integer skhmyl;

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
        DpJsjbRzdzbb other = (DpJsjbRzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getJssl() == null ? other.getJssl() == null : this.getJssl().equals(other.getJssl()))
            && (this.getThsl() == null ? other.getThsl() == null : this.getThsl().equals(other.getThsl()))
            && (this.getCbsl() == null ? other.getCbsl() == null : this.getCbsl().equals(other.getCbsl()))
            && (this.getBjsl() == null ? other.getBjsl() == null : this.getBjsl().equals(other.getBjsl()))
            && (this.getZdxyl() == null ? other.getZdxyl() == null : this.getZdxyl().equals(other.getZdxyl()))
            && (this.getZdjjl() == null ? other.getZdjjl() == null : this.getZdjjl().equals(other.getZdjjl()))
            && (this.getZdmyl() == null ? other.getZdmyl() == null : this.getZdmyl().equals(other.getZdmyl()))
            && (this.getSkhxyl() == null ? other.getSkhxyl() == null : this.getSkhxyl().equals(other.getSkhxyl()))
            && (this.getSkhjjl() == null ? other.getSkhjjl() == null : this.getSkhjjl().equals(other.getSkhjjl()))
            && (this.getSkhmyl() == null ? other.getSkhmyl() == null : this.getSkhmyl().equals(other.getSkhmyl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNyr() == null ? other.getNyr() == null : this.getNyr().equals(other.getNyr()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getJssl() == null) ? 0 : getJssl().hashCode());
        result = prime * result + ((getThsl() == null) ? 0 : getThsl().hashCode());
        result = prime * result + ((getCbsl() == null) ? 0 : getCbsl().hashCode());
        result = prime * result + ((getBjsl() == null) ? 0 : getBjsl().hashCode());
        result = prime * result + ((getZdxyl() == null) ? 0 : getZdxyl().hashCode());
        result = prime * result + ((getZdjjl() == null) ? 0 : getZdjjl().hashCode());
        result = prime * result + ((getZdmyl() == null) ? 0 : getZdmyl().hashCode());
        result = prime * result + ((getSkhxyl() == null) ? 0 : getSkhxyl().hashCode());
        result = prime * result + ((getSkhjjl() == null) ? 0 : getSkhjjl().hashCode());
        result = prime * result + ((getSkhmyl() == null) ? 0 : getSkhmyl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNyr() == null) ? 0 : getNyr().hashCode());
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
        sb.append(", jssl=").append(jssl);
        sb.append(", thsl=").append(thsl);
        sb.append(", cbsl=").append(cbsl);
        sb.append(", bjsl=").append(bjsl);
        sb.append(", zdxyl=").append(zdxyl);
        sb.append(", zdjjl=").append(zdjjl);
        sb.append(", zdmyl=").append(zdmyl);
        sb.append(", skhxyl=").append(skhxyl);
        sb.append(", skhjjl=").append(skhjjl);
        sb.append(", skhmyl=").append(skhmyl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nyr=").append(nyr);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}