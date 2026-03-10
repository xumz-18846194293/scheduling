package com.bdsoft.bigScreenExtract.jsjb.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-接诉即办-日支队行业指标表
 * @TableName DP_JSJB_RZDHYZBB
 */
@TableName(value ="DP_JSJB_RZDHYZBB")
@Data
public class DpJsjbRzdhyzbb implements Serializable {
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
     * 运政行业量
     */
    private Integer yzhyl;

    /**
     * 巡游车经营量
     */
    private Integer xycjyl;

    /**
     * 非法经营巡游车量
     */
    private Integer ffjyxycl;

    /**
     * 网约车经营量
     */
    private Integer wycjyl;

    /**
     * 非法经营网约车量
     */
    private Integer ffjywycl;

    /**
     * 旅游车经营量
     */
    private Integer lycjyl;

    /**
     * 非法经营旅游车量
     */
    private Integer ffjylycl;

    /**
     * 客运及客运站经营量
     */
    private Integer kyjkyzjyl;

    /**
     * 非法经营客运及客运站量
     */
    private Integer ffjykyjkyzl;

    /**
     * 货运及货运站经营量
     */
    private Integer hyjhyzjyl;

    /**
     * 非法经营货运量
     */
    private Integer ffjyhyl;

    /**
     * 化学危险品经营量
     */
    private Integer hxwxpjyl;

    /**
     * 非法经营化学危险品量
     */
    private Integer ffjyhxwxpl;

    /**
     * 汽修量
     */
    private Integer qxl;

    /**
     * 非法经营汽修量
     */
    private Integer ffjyqxl;

    /**
     * 租赁行业量
     */
    private Integer zlhyl;

    /**
     * 非法经营租赁量
     */
    private Integer ffjyzll;

    /**
     * 非机动车管理量
     */
    private Integer fjdcgll;

    /**
     * 驾驶员培训量
     */
    private Integer jsypxl;

    /**
     * 水路运输量
     */
    private Integer slysl;

    /**
     * 路政行业量
     */
    private Integer lzhyl;

    /**
     * 公路路政管理量
     */
    private Integer gllzgll;

    /**
     * 收费公路管理量
     */
    private Integer sfglgll;

    /**
     * 公路养护作业量 
     */
    private Integer glyhzyl;

    /**
     * 公路应急管理量 
     */
    private Integer glyjgll;

    /**
     * 安全生产量
     */
    private Integer aqscl;

    /**
     * 非现场治超量
     */
    private Integer fxczcl;

    /**
     * 轨道行业量
     */
    private Integer gdhyl;

    /**
     * 轨道秩序类量
     */
    private Integer gdzxll;

    /**
     * 轨道保护区量
     */
    private Integer gdbhql;

    /**
     * 轨道运营安全履职类
     */
    private Integer gdyyaqlzl;

    /**
     * 轨道日常巡查类
     */
    private Integer gdrcxcl;
    /**
     * 其他
     */
    private Integer gdqtl;

    /**
     * 公交行业量
     */
    private Integer gjhyl;

    /**
     * 公交量
     */
    private Integer gjl;

    /**
     * 质监行业量
     */
    private Integer zjhyl;

    /**
     * 质监量
     */
    private Integer zjl;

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
        DpJsjbRzdhyzbb other = (DpJsjbRzdhyzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getZl() == null ? other.getZl() == null : this.getZl().equals(other.getZl()))
            && (this.getYzhyl() == null ? other.getYzhyl() == null : this.getYzhyl().equals(other.getYzhyl()))
            && (this.getXycjyl() == null ? other.getXycjyl() == null : this.getXycjyl().equals(other.getXycjyl()))
            && (this.getFfjyxycl() == null ? other.getFfjyxycl() == null : this.getFfjyxycl().equals(other.getFfjyxycl()))
            && (this.getWycjyl() == null ? other.getWycjyl() == null : this.getWycjyl().equals(other.getWycjyl()))
            && (this.getFfjywycl() == null ? other.getFfjywycl() == null : this.getFfjywycl().equals(other.getFfjywycl()))
            && (this.getLycjyl() == null ? other.getLycjyl() == null : this.getLycjyl().equals(other.getLycjyl()))
            && (this.getFfjylycl() == null ? other.getFfjylycl() == null : this.getFfjylycl().equals(other.getFfjylycl()))
            && (this.getKyjkyzjyl() == null ? other.getKyjkyzjyl() == null : this.getKyjkyzjyl().equals(other.getKyjkyzjyl()))
            && (this.getFfjykyjkyzl() == null ? other.getFfjykyjkyzl() == null : this.getFfjykyjkyzl().equals(other.getFfjykyjkyzl()))
            && (this.getHyjhyzjyl() == null ? other.getHyjhyzjyl() == null : this.getHyjhyzjyl().equals(other.getHyjhyzjyl()))
            && (this.getFfjyhyl() == null ? other.getFfjyhyl() == null : this.getFfjyhyl().equals(other.getFfjyhyl()))
            && (this.getHxwxpjyl() == null ? other.getHxwxpjyl() == null : this.getHxwxpjyl().equals(other.getHxwxpjyl()))
            && (this.getFfjyhxwxpl() == null ? other.getFfjyhxwxpl() == null : this.getFfjyhxwxpl().equals(other.getFfjyhxwxpl()))
            && (this.getQxl() == null ? other.getQxl() == null : this.getQxl().equals(other.getQxl()))
            && (this.getFfjyqxl() == null ? other.getFfjyqxl() == null : this.getFfjyqxl().equals(other.getFfjyqxl()))
            && (this.getZlhyl() == null ? other.getZlhyl() == null : this.getZlhyl().equals(other.getZlhyl()))
            && (this.getFfjyzll() == null ? other.getFfjyzll() == null : this.getFfjyzll().equals(other.getFfjyzll()))
            && (this.getFjdcgll() == null ? other.getFjdcgll() == null : this.getFjdcgll().equals(other.getFjdcgll()))
            && (this.getJsypxl() == null ? other.getJsypxl() == null : this.getJsypxl().equals(other.getJsypxl()))
            && (this.getSlysl() == null ? other.getSlysl() == null : this.getSlysl().equals(other.getSlysl()))
            && (this.getLzhyl() == null ? other.getLzhyl() == null : this.getLzhyl().equals(other.getLzhyl()))
            && (this.getGllzgll() == null ? other.getGllzgll() == null : this.getGllzgll().equals(other.getGllzgll()))
            && (this.getSfglgll() == null ? other.getSfglgll() == null : this.getSfglgll().equals(other.getSfglgll()))
            && (this.getGlyhzyl() == null ? other.getGlyhzyl() == null : this.getGlyhzyl().equals(other.getGlyhzyl()))
            && (this.getGlyjgll() == null ? other.getGlyjgll() == null : this.getGlyjgll().equals(other.getGlyjgll()))
            && (this.getAqscl() == null ? other.getAqscl() == null : this.getAqscl().equals(other.getAqscl()))
            && (this.getFxczcl() == null ? other.getFxczcl() == null : this.getFxczcl().equals(other.getFxczcl()))
            && (this.getGdhyl() == null ? other.getGdhyl() == null : this.getGdhyl().equals(other.getGdhyl()))
            && (this.getGdzxll() == null ? other.getGdzxll() == null : this.getGdzxll().equals(other.getGdzxll()))
            && (this.getGdbhql() == null ? other.getGdbhql() == null : this.getGdbhql().equals(other.getGdbhql()))
            && (this.getGjhyl() == null ? other.getGjhyl() == null : this.getGjhyl().equals(other.getGjhyl()))
            && (this.getGjl() == null ? other.getGjl() == null : this.getGjl().equals(other.getGjl()))
            && (this.getZjhyl() == null ? other.getZjhyl() == null : this.getZjhyl().equals(other.getZjhyl()))
            && (this.getZjl() == null ? other.getZjl() == null : this.getZjl().equals(other.getZjl()))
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
        result = prime * result + ((getYzhyl() == null) ? 0 : getYzhyl().hashCode());
        result = prime * result + ((getXycjyl() == null) ? 0 : getXycjyl().hashCode());
        result = prime * result + ((getFfjyxycl() == null) ? 0 : getFfjyxycl().hashCode());
        result = prime * result + ((getWycjyl() == null) ? 0 : getWycjyl().hashCode());
        result = prime * result + ((getFfjywycl() == null) ? 0 : getFfjywycl().hashCode());
        result = prime * result + ((getLycjyl() == null) ? 0 : getLycjyl().hashCode());
        result = prime * result + ((getFfjylycl() == null) ? 0 : getFfjylycl().hashCode());
        result = prime * result + ((getKyjkyzjyl() == null) ? 0 : getKyjkyzjyl().hashCode());
        result = prime * result + ((getFfjykyjkyzl() == null) ? 0 : getFfjykyjkyzl().hashCode());
        result = prime * result + ((getHyjhyzjyl() == null) ? 0 : getHyjhyzjyl().hashCode());
        result = prime * result + ((getFfjyhyl() == null) ? 0 : getFfjyhyl().hashCode());
        result = prime * result + ((getHxwxpjyl() == null) ? 0 : getHxwxpjyl().hashCode());
        result = prime * result + ((getFfjyhxwxpl() == null) ? 0 : getFfjyhxwxpl().hashCode());
        result = prime * result + ((getQxl() == null) ? 0 : getQxl().hashCode());
        result = prime * result + ((getFfjyqxl() == null) ? 0 : getFfjyqxl().hashCode());
        result = prime * result + ((getZlhyl() == null) ? 0 : getZlhyl().hashCode());
        result = prime * result + ((getFfjyzll() == null) ? 0 : getFfjyzll().hashCode());
        result = prime * result + ((getFjdcgll() == null) ? 0 : getFjdcgll().hashCode());
        result = prime * result + ((getJsypxl() == null) ? 0 : getJsypxl().hashCode());
        result = prime * result + ((getSlysl() == null) ? 0 : getSlysl().hashCode());
        result = prime * result + ((getLzhyl() == null) ? 0 : getLzhyl().hashCode());
        result = prime * result + ((getGllzgll() == null) ? 0 : getGllzgll().hashCode());
        result = prime * result + ((getSfglgll() == null) ? 0 : getSfglgll().hashCode());
        result = prime * result + ((getGlyhzyl() == null) ? 0 : getGlyhzyl().hashCode());
        result = prime * result + ((getGlyjgll() == null) ? 0 : getGlyjgll().hashCode());
        result = prime * result + ((getAqscl() == null) ? 0 : getAqscl().hashCode());
        result = prime * result + ((getFxczcl() == null) ? 0 : getFxczcl().hashCode());
        result = prime * result + ((getGdhyl() == null) ? 0 : getGdhyl().hashCode());
        result = prime * result + ((getGdzxll() == null) ? 0 : getGdzxll().hashCode());
        result = prime * result + ((getGdbhql() == null) ? 0 : getGdbhql().hashCode());
        result = prime * result + ((getGjhyl() == null) ? 0 : getGjhyl().hashCode());
        result = prime * result + ((getGjl() == null) ? 0 : getGjl().hashCode());
        result = prime * result + ((getZjhyl() == null) ? 0 : getZjhyl().hashCode());
        result = prime * result + ((getZjl() == null) ? 0 : getZjl().hashCode());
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
        sb.append(", yzhyl=").append(yzhyl);
        sb.append(", xycjyl=").append(xycjyl);
        sb.append(", ffjyxycl=").append(ffjyxycl);
        sb.append(", wycjyl=").append(wycjyl);
        sb.append(", ffjywycl=").append(ffjywycl);
        sb.append(", lycjyl=").append(lycjyl);
        sb.append(", ffjylycl=").append(ffjylycl);
        sb.append(", kyjkyzjyl=").append(kyjkyzjyl);
        sb.append(", ffjykyjkyzl=").append(ffjykyjkyzl);
        sb.append(", hyjhyzjyl=").append(hyjhyzjyl);
        sb.append(", ffjyhyl=").append(ffjyhyl);
        sb.append(", hxwxpjyl=").append(hxwxpjyl);
        sb.append(", ffjyhxwxpl=").append(ffjyhxwxpl);
        sb.append(", qxl=").append(qxl);
        sb.append(", ffjyqxl=").append(ffjyqxl);
        sb.append(", zlhyl=").append(zlhyl);
        sb.append(", ffjyzll=").append(ffjyzll);
        sb.append(", fjdcgll=").append(fjdcgll);
        sb.append(", jsypxl=").append(jsypxl);
        sb.append(", slysl=").append(slysl);
        sb.append(", lzhyl=").append(lzhyl);
        sb.append(", gllzgll=").append(gllzgll);
        sb.append(", sfglgll=").append(sfglgll);
        sb.append(", glyhzyl=").append(glyhzyl);
        sb.append(", glyjgll=").append(glyjgll);
        sb.append(", aqscl=").append(aqscl);
        sb.append(", fxczcl=").append(fxczcl);
        sb.append(", gdhyl=").append(gdhyl);
        sb.append(", gdzxll=").append(gdzxll);
        sb.append(", gdbhql=").append(gdbhql);
        sb.append(", gjhyl=").append(gjhyl);
        sb.append(", gjl=").append(gjl);
        sb.append(", zjhyl=").append(zjhyl);
        sb.append(", zjl=").append(zjl);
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