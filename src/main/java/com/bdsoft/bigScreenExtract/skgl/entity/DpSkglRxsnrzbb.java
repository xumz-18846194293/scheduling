package com.bdsoft.bigScreenExtract.skgl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-时空规律-日显示内容指标表
 * @TableName DP_SKGL_RXSNRZBB
 */
@TableName(value ="DP_SKGL_RXSNRZBB")
public class DpSkglRxsnrzbb implements Serializable {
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
     * 时间段一总量
     */
    private Integer sjdzl1;

    /**
     * 时间段二总量
     */
    private Integer sjdzl2;

    /**
     * 时间段三总量
     */
    private Integer sjdzl3;

    /**
     * 时间段四总量
     */
    private Integer sjdzl4;

    /**
     * 时间段五总量
     */
    private Integer sjdzl5;

    /**
     * 时间段六总量
     */
    private Integer sjdzl6;

    /**
     * 时间段七总量
     */
    private Integer sjdzl7;

    /**
     * 时间段八总量
     */
    private Integer sjdzl8;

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
     * 显示内容编号
     */
    private String xsnrbh;

    /**
     * 显示内容
     */
    private String xsnr;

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
     * 区域编号
     */
    private String qybh;

    /**
     * 区域
     */
    private String qy;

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
     * 时间段一总量
     */
    public Integer getSjdzl1() {
        return sjdzl1;
    }

    /**
     * 时间段一总量
     */
    public void setSjdzl1(Integer sjdzl1) {
        this.sjdzl1 = sjdzl1;
    }

    /**
     * 时间段二总量
     */
    public Integer getSjdzl2() {
        return sjdzl2;
    }

    /**
     * 时间段二总量
     */
    public void setSjdzl2(Integer sjdzl2) {
        this.sjdzl2 = sjdzl2;
    }

    /**
     * 时间段三总量
     */
    public Integer getSjdzl3() {
        return sjdzl3;
    }

    /**
     * 时间段三总量
     */
    public void setSjdzl3(Integer sjdzl3) {
        this.sjdzl3 = sjdzl3;
    }

    /**
     * 时间段四总量
     */
    public Integer getSjdzl4() {
        return sjdzl4;
    }

    /**
     * 时间段四总量
     */
    public void setSjdzl4(Integer sjdzl4) {
        this.sjdzl4 = sjdzl4;
    }

    /**
     * 时间段五总量
     */
    public Integer getSjdzl5() {
        return sjdzl5;
    }

    /**
     * 时间段五总量
     */
    public void setSjdzl5(Integer sjdzl5) {
        this.sjdzl5 = sjdzl5;
    }

    /**
     * 时间段六总量
     */
    public Integer getSjdzl6() {
        return sjdzl6;
    }

    /**
     * 时间段六总量
     */
    public void setSjdzl6(Integer sjdzl6) {
        this.sjdzl6 = sjdzl6;
    }

    /**
     * 时间段七总量
     */
    public Integer getSjdzl7() {
        return sjdzl7;
    }

    /**
     * 时间段七总量
     */
    public void setSjdzl7(Integer sjdzl7) {
        this.sjdzl7 = sjdzl7;
    }

    /**
     * 时间段八总量
     */
    public Integer getSjdzl8() {
        return sjdzl8;
    }

    /**
     * 时间段八总量
     */
    public void setSjdzl8(Integer sjdzl8) {
        this.sjdzl8 = sjdzl8;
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

    /**
     * 运政行业量
     */
    public Integer getYzhyl() {
        return yzhyl;
    }

    /**
     * 运政行业量
     */
    public void setYzhyl(Integer yzhyl) {
        this.yzhyl = yzhyl;
    }

    /**
     * 巡游车经营量
     */
    public Integer getXycjyl() {
        return xycjyl;
    }

    /**
     * 巡游车经营量
     */
    public void setXycjyl(Integer xycjyl) {
        this.xycjyl = xycjyl;
    }

    /**
     * 非法经营巡游车量
     */
    public Integer getFfjyxycl() {
        return ffjyxycl;
    }

    /**
     * 非法经营巡游车量
     */
    public void setFfjyxycl(Integer ffjyxycl) {
        this.ffjyxycl = ffjyxycl;
    }

    /**
     * 网约车经营量
     */
    public Integer getWycjyl() {
        return wycjyl;
    }

    /**
     * 网约车经营量
     */
    public void setWycjyl(Integer wycjyl) {
        this.wycjyl = wycjyl;
    }

    /**
     * 非法经营网约车量
     */
    public Integer getFfjywycl() {
        return ffjywycl;
    }

    /**
     * 非法经营网约车量
     */
    public void setFfjywycl(Integer ffjywycl) {
        this.ffjywycl = ffjywycl;
    }

    /**
     * 旅游车经营量
     */
    public Integer getLycjyl() {
        return lycjyl;
    }

    /**
     * 旅游车经营量
     */
    public void setLycjyl(Integer lycjyl) {
        this.lycjyl = lycjyl;
    }

    /**
     * 非法经营旅游车量
     */
    public Integer getFfjylycl() {
        return ffjylycl;
    }

    /**
     * 非法经营旅游车量
     */
    public void setFfjylycl(Integer ffjylycl) {
        this.ffjylycl = ffjylycl;
    }

    /**
     * 客运及客运站经营量
     */
    public Integer getKyjkyzjyl() {
        return kyjkyzjyl;
    }

    /**
     * 客运及客运站经营量
     */
    public void setKyjkyzjyl(Integer kyjkyzjyl) {
        this.kyjkyzjyl = kyjkyzjyl;
    }

    /**
     * 非法经营客运及客运站量
     */
    public Integer getFfjykyjkyzl() {
        return ffjykyjkyzl;
    }

    /**
     * 非法经营客运及客运站量
     */
    public void setFfjykyjkyzl(Integer ffjykyjkyzl) {
        this.ffjykyjkyzl = ffjykyjkyzl;
    }

    /**
     * 货运及货运站经营量
     */
    public Integer getHyjhyzjyl() {
        return hyjhyzjyl;
    }

    /**
     * 货运及货运站经营量
     */
    public void setHyjhyzjyl(Integer hyjhyzjyl) {
        this.hyjhyzjyl = hyjhyzjyl;
    }

    /**
     * 非法经营货运量
     */
    public Integer getFfjyhyl() {
        return ffjyhyl;
    }

    /**
     * 非法经营货运量
     */
    public void setFfjyhyl(Integer ffjyhyl) {
        this.ffjyhyl = ffjyhyl;
    }

    /**
     * 化学危险品经营量
     */
    public Integer getHxwxpjyl() {
        return hxwxpjyl;
    }

    /**
     * 化学危险品经营量
     */
    public void setHxwxpjyl(Integer hxwxpjyl) {
        this.hxwxpjyl = hxwxpjyl;
    }

    /**
     * 非法经营化学危险品量
     */
    public Integer getFfjyhxwxpl() {
        return ffjyhxwxpl;
    }

    /**
     * 非法经营化学危险品量
     */
    public void setFfjyhxwxpl(Integer ffjyhxwxpl) {
        this.ffjyhxwxpl = ffjyhxwxpl;
    }

    /**
     * 汽修量
     */
    public Integer getQxl() {
        return qxl;
    }

    /**
     * 汽修量
     */
    public void setQxl(Integer qxl) {
        this.qxl = qxl;
    }

    /**
     * 非法经营汽修量
     */
    public Integer getFfjyqxl() {
        return ffjyqxl;
    }

    /**
     * 非法经营汽修量
     */
    public void setFfjyqxl(Integer ffjyqxl) {
        this.ffjyqxl = ffjyqxl;
    }

    /**
     * 租赁行业量
     */
    public Integer getZlhyl() {
        return zlhyl;
    }

    /**
     * 租赁行业量
     */
    public void setZlhyl(Integer zlhyl) {
        this.zlhyl = zlhyl;
    }

    /**
     * 非法经营租赁量
     */
    public Integer getFfjyzll() {
        return ffjyzll;
    }

    /**
     * 非法经营租赁量
     */
    public void setFfjyzll(Integer ffjyzll) {
        this.ffjyzll = ffjyzll;
    }

    /**
     * 非机动车管理量
     */
    public Integer getFjdcgll() {
        return fjdcgll;
    }

    /**
     * 非机动车管理量
     */
    public void setFjdcgll(Integer fjdcgll) {
        this.fjdcgll = fjdcgll;
    }

    /**
     * 驾驶员培训量
     */
    public Integer getJsypxl() {
        return jsypxl;
    }

    /**
     * 驾驶员培训量
     */
    public void setJsypxl(Integer jsypxl) {
        this.jsypxl = jsypxl;
    }

    /**
     * 水路运输量
     */
    public Integer getSlysl() {
        return slysl;
    }

    /**
     * 水路运输量
     */
    public void setSlysl(Integer slysl) {
        this.slysl = slysl;
    }

    /**
     * 路政行业量
     */
    public Integer getLzhyl() {
        return lzhyl;
    }

    /**
     * 路政行业量
     */
    public void setLzhyl(Integer lzhyl) {
        this.lzhyl = lzhyl;
    }

    /**
     * 公路路政管理量
     */
    public Integer getGllzgll() {
        return gllzgll;
    }

    /**
     * 公路路政管理量
     */
    public void setGllzgll(Integer gllzgll) {
        this.gllzgll = gllzgll;
    }

    /**
     * 收费公路管理量
     */
    public Integer getSfglgll() {
        return sfglgll;
    }

    /**
     * 收费公路管理量
     */
    public void setSfglgll(Integer sfglgll) {
        this.sfglgll = sfglgll;
    }

    /**
     * 公路养护作业量
     */
    public Integer getGlyhzyl() {
        return glyhzyl;
    }

    /**
     * 公路养护作业量
     */
    public void setGlyhzyl(Integer glyhzyl) {
        this.glyhzyl = glyhzyl;
    }

    /**
     * 公路应急管理量
     */
    public Integer getGlyjgll() {
        return glyjgll;
    }

    /**
     * 公路应急管理量
     */
    public void setGlyjgll(Integer glyjgll) {
        this.glyjgll = glyjgll;
    }

    /**
     * 安全生产量
     */
    public Integer getAqscl() {
        return aqscl;
    }

    /**
     * 安全生产量
     */
    public void setAqscl(Integer aqscl) {
        this.aqscl = aqscl;
    }

    /**
     * 非现场治超量
     */
    public Integer getFxczcl() {
        return fxczcl;
    }

    /**
     * 非现场治超量
     */
    public void setFxczcl(Integer fxczcl) {
        this.fxczcl = fxczcl;
    }

    /**
     * 轨道行业量
     */
    public Integer getGdhyl() {
        return gdhyl;
    }

    /**
     * 轨道行业量
     */
    public void setGdhyl(Integer gdhyl) {
        this.gdhyl = gdhyl;
    }

    /**
     * 轨道秩序类量
     */
    public Integer getGdzxll() {
        return gdzxll;
    }

    /**
     * 轨道秩序类量
     */
    public void setGdzxll(Integer gdzxll) {
        this.gdzxll = gdzxll;
    }

    /**
     * 轨道保护区量
     */
    public Integer getGdbhql() {
        return gdbhql;
    }

    /**
     * 轨道保护区量
     */
    public void setGdbhql(Integer gdbhql) {
        this.gdbhql = gdbhql;
    }

    /**
     * 公交行业量
     */
    public Integer getGjhyl() {
        return gjhyl;
    }

    /**
     * 公交行业量
     */
    public void setGjhyl(Integer gjhyl) {
        this.gjhyl = gjhyl;
    }

    /**
     * 公交量
     */
    public Integer getGjl() {
        return gjl;
    }

    /**
     * 公交量
     */
    public void setGjl(Integer gjl) {
        this.gjl = gjl;
    }

    /**
     * 质监行业量
     */
    public Integer getZjhyl() {
        return zjhyl;
    }

    /**
     * 质监行业量
     */
    public void setZjhyl(Integer zjhyl) {
        this.zjhyl = zjhyl;
    }

    /**
     * 质监量
     */
    public Integer getZjl() {
        return zjl;
    }

    /**
     * 质监量
     */
    public void setZjl(Integer zjl) {
        this.zjl = zjl;
    }

    /**
     * 区域编号
     */
    public String getQybh() {
        return qybh;
    }

    /**
     * 区域编号
     */
    public void setQybh(String qybh) {
        this.qybh = qybh;
    }

    /**
     * 区域
     */
    public String getQy() {
        return qy;
    }

    /**
     * 区域
     */
    public void setQy(String qy) {
        this.qy = qy;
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
        DpSkglRxsnrzbb other = (DpSkglRxsnrzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getZl() == null ? other.getZl() == null : this.getZl().equals(other.getZl()))
            && (this.getSjdzl1() == null ? other.getSjdzl1() == null : this.getSjdzl1().equals(other.getSjdzl1()))
            && (this.getSjdzl2() == null ? other.getSjdzl2() == null : this.getSjdzl2().equals(other.getSjdzl2()))
            && (this.getSjdzl3() == null ? other.getSjdzl3() == null : this.getSjdzl3().equals(other.getSjdzl3()))
            && (this.getSjdzl4() == null ? other.getSjdzl4() == null : this.getSjdzl4().equals(other.getSjdzl4()))
            && (this.getSjdzl5() == null ? other.getSjdzl5() == null : this.getSjdzl5().equals(other.getSjdzl5()))
            && (this.getSjdzl6() == null ? other.getSjdzl6() == null : this.getSjdzl6().equals(other.getSjdzl6()))
            && (this.getSjdzl7() == null ? other.getSjdzl7() == null : this.getSjdzl7().equals(other.getSjdzl7()))
            && (this.getSjdzl8() == null ? other.getSjdzl8() == null : this.getSjdzl8().equals(other.getSjdzl8()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNyr() == null ? other.getNyr() == null : this.getNyr().equals(other.getNyr()))
            && (this.getXsnrbh() == null ? other.getXsnrbh() == null : this.getXsnrbh().equals(other.getXsnrbh()))
            && (this.getXsnr() == null ? other.getXsnr() == null : this.getXsnr().equals(other.getXsnr()))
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
            && (this.getQybh() == null ? other.getQybh() == null : this.getQybh().equals(other.getQybh()))
            && (this.getQy() == null ? other.getQy() == null : this.getQy().equals(other.getQy()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getZl() == null) ? 0 : getZl().hashCode());
        result = prime * result + ((getSjdzl1() == null) ? 0 : getSjdzl1().hashCode());
        result = prime * result + ((getSjdzl2() == null) ? 0 : getSjdzl2().hashCode());
        result = prime * result + ((getSjdzl3() == null) ? 0 : getSjdzl3().hashCode());
        result = prime * result + ((getSjdzl4() == null) ? 0 : getSjdzl4().hashCode());
        result = prime * result + ((getSjdzl5() == null) ? 0 : getSjdzl5().hashCode());
        result = prime * result + ((getSjdzl6() == null) ? 0 : getSjdzl6().hashCode());
        result = prime * result + ((getSjdzl7() == null) ? 0 : getSjdzl7().hashCode());
        result = prime * result + ((getSjdzl8() == null) ? 0 : getSjdzl8().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNyr() == null) ? 0 : getNyr().hashCode());
        result = prime * result + ((getXsnrbh() == null) ? 0 : getXsnrbh().hashCode());
        result = prime * result + ((getXsnr() == null) ? 0 : getXsnr().hashCode());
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
        result = prime * result + ((getQybh() == null) ? 0 : getQybh().hashCode());
        result = prime * result + ((getQy() == null) ? 0 : getQy().hashCode());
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
        sb.append(", sjdzl1=").append(sjdzl1);
        sb.append(", sjdzl2=").append(sjdzl2);
        sb.append(", sjdzl3=").append(sjdzl3);
        sb.append(", sjdzl4=").append(sjdzl4);
        sb.append(", sjdzl5=").append(sjdzl5);
        sb.append(", sjdzl6=").append(sjdzl6);
        sb.append(", sjdzl7=").append(sjdzl7);
        sb.append(", sjdzl8=").append(sjdzl8);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nyr=").append(nyr);
        sb.append(", xsnrbh=").append(xsnrbh);
        sb.append(", xsnr=").append(xsnr);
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
        sb.append(", qybh=").append(qybh);
        sb.append(", qy=").append(qy);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}