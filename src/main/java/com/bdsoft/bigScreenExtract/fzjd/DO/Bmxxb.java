package com.bdsoft.bigScreenExtract.fzjd.DO;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 大屏执法人员组织机构（前置机）
 * @TableName BMXXB
 */
@Data
public class Bmxxb implements Serializable {
    /**
     * id
     */
    private Long id;

    /**
     * 部门名称
     */
    private String bmmc;

    /**
     * 机构类型id
     */
    private String jglxid;

    /**
     * 机构类型名称
     */
    private String jglxmc;

    /**
     * 上级机构id
     */
    private Long sjjgid;

    /**
     * 上级机构名称
     */
    private String sjjgmc;

    /**
     * 机构级别
     */
    private String jgjb;

    /**
     * 机构简称
     */
    private String jgjc;

    /**
     * 所属地区
     */
    private String ssdq;

    /**
     * 行业id
     */
    private String hyid;

    /**
     * 行业名称
     */
    private String hymc;

    /**
     * 职责描述
     */
    private String zzms;

    /**
     * 创建时间
     */
    private Date ccsj;

    /**
     * 修改时间
     */
    private Date gxsj;

    /**
     * 状态 1启用，2禁用
     */
    private String zt;

    /**
     * 创建人
     */
    private String cjr;

    /**
     * 执法机构编号
     */
    private String zfjgbh;

    /**
     * 机构地址
     */
    private String jgdz;

    /**
     * 机构电话
     */
    private String jgdh;

    /**
     * 机构全称
     */
    private String jgqc;

    /**
     * 
     */
    private String zcssjgxl;

    /**
     * 
     */
    private String zfztidxl;

    /**
     * 
     */
    private Long sortNumber;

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
        Bmxxb other = (Bmxxb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getBmmc() == null ? other.getBmmc() == null : this.getBmmc().equals(other.getBmmc()))
            && (this.getJglxid() == null ? other.getJglxid() == null : this.getJglxid().equals(other.getJglxid()))
            && (this.getJglxmc() == null ? other.getJglxmc() == null : this.getJglxmc().equals(other.getJglxmc()))
            && (this.getSjjgid() == null ? other.getSjjgid() == null : this.getSjjgid().equals(other.getSjjgid()))
            && (this.getSjjgmc() == null ? other.getSjjgmc() == null : this.getSjjgmc().equals(other.getSjjgmc()))
            && (this.getJgjb() == null ? other.getJgjb() == null : this.getJgjb().equals(other.getJgjb()))
            && (this.getJgjc() == null ? other.getJgjc() == null : this.getJgjc().equals(other.getJgjc()))
            && (this.getSsdq() == null ? other.getSsdq() == null : this.getSsdq().equals(other.getSsdq()))
            && (this.getHyid() == null ? other.getHyid() == null : this.getHyid().equals(other.getHyid()))
            && (this.getHymc() == null ? other.getHymc() == null : this.getHymc().equals(other.getHymc()))
            && (this.getZzms() == null ? other.getZzms() == null : this.getZzms().equals(other.getZzms()))
            && (this.getCcsj() == null ? other.getCcsj() == null : this.getCcsj().equals(other.getCcsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getZt() == null ? other.getZt() == null : this.getZt().equals(other.getZt()))
            && (this.getCjr() == null ? other.getCjr() == null : this.getCjr().equals(other.getCjr()))
            && (this.getZfjgbh() == null ? other.getZfjgbh() == null : this.getZfjgbh().equals(other.getZfjgbh()))
            && (this.getJgdz() == null ? other.getJgdz() == null : this.getJgdz().equals(other.getJgdz()))
            && (this.getJgdh() == null ? other.getJgdh() == null : this.getJgdh().equals(other.getJgdh()))
            && (this.getJgqc() == null ? other.getJgqc() == null : this.getJgqc().equals(other.getJgqc()))
            && (this.getZcssjgxl() == null ? other.getZcssjgxl() == null : this.getZcssjgxl().equals(other.getZcssjgxl()))
            && (this.getZfztidxl() == null ? other.getZfztidxl() == null : this.getZfztidxl().equals(other.getZfztidxl()))
            && (this.getSortNumber() == null ? other.getSortNumber() == null : this.getSortNumber().equals(other.getSortNumber()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getBmmc() == null) ? 0 : getBmmc().hashCode());
        result = prime * result + ((getJglxid() == null) ? 0 : getJglxid().hashCode());
        result = prime * result + ((getJglxmc() == null) ? 0 : getJglxmc().hashCode());
        result = prime * result + ((getSjjgid() == null) ? 0 : getSjjgid().hashCode());
        result = prime * result + ((getSjjgmc() == null) ? 0 : getSjjgmc().hashCode());
        result = prime * result + ((getJgjb() == null) ? 0 : getJgjb().hashCode());
        result = prime * result + ((getJgjc() == null) ? 0 : getJgjc().hashCode());
        result = prime * result + ((getSsdq() == null) ? 0 : getSsdq().hashCode());
        result = prime * result + ((getHyid() == null) ? 0 : getHyid().hashCode());
        result = prime * result + ((getHymc() == null) ? 0 : getHymc().hashCode());
        result = prime * result + ((getZzms() == null) ? 0 : getZzms().hashCode());
        result = prime * result + ((getCcsj() == null) ? 0 : getCcsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getZt() == null) ? 0 : getZt().hashCode());
        result = prime * result + ((getCjr() == null) ? 0 : getCjr().hashCode());
        result = prime * result + ((getZfjgbh() == null) ? 0 : getZfjgbh().hashCode());
        result = prime * result + ((getJgdz() == null) ? 0 : getJgdz().hashCode());
        result = prime * result + ((getJgdh() == null) ? 0 : getJgdh().hashCode());
        result = prime * result + ((getJgqc() == null) ? 0 : getJgqc().hashCode());
        result = prime * result + ((getZcssjgxl() == null) ? 0 : getZcssjgxl().hashCode());
        result = prime * result + ((getZfztidxl() == null) ? 0 : getZfztidxl().hashCode());
        result = prime * result + ((getSortNumber() == null) ? 0 : getSortNumber().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", bmmc=").append(bmmc);
        sb.append(", jglxid=").append(jglxid);
        sb.append(", jglxmc=").append(jglxmc);
        sb.append(", sjjgid=").append(sjjgid);
        sb.append(", sjjgmc=").append(sjjgmc);
        sb.append(", jgjb=").append(jgjb);
        sb.append(", jgjc=").append(jgjc);
        sb.append(", ssdq=").append(ssdq);
        sb.append(", hyid=").append(hyid);
        sb.append(", hymc=").append(hymc);
        sb.append(", zzms=").append(zzms);
        sb.append(", ccsj=").append(ccsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", zt=").append(zt);
        sb.append(", cjr=").append(cjr);
        sb.append(", zfjgbh=").append(zfjgbh);
        sb.append(", jgdz=").append(jgdz);
        sb.append(", jgdh=").append(jgdh);
        sb.append(", jgqc=").append(jgqc);
        sb.append(", zcssjgxl=").append(zcssjgxl);
        sb.append(", zfztidxl=").append(zfztidxl);
        sb.append(", sortNumber=").append(sortNumber);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}