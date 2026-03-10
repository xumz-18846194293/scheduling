package com.bdsoft.bigScreenExtract.zfxn.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-时空规律-月重点区域显示内容指标表
 * @TableName DP_SKGL_YZDQYXSNRZBB
 */
@TableName(value ="DP_SKGL_YZDQYXSNRZBB")
public class DpSkglYzdqyxsnrzbb implements Serializable {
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
     * 月份
     */
    private String yf;

    /**
     * 显示内容编号
     */
    private String xsnrbh;

    /**
     * 显示内容
     */
    private String xsnr;

    /**
     * 重点区域编号
     */
    private String zdqybh;

    /**
     * 重点区域
     */
    private String zdqy;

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
     * 轨道秩序类量
     */
    private Integer gdzxll;

    /**
     * 轨道保护区量
     */
    private Integer gdbhql;

    /**
     * 公交量
     */
    private Integer gjl;

    /**
     * 质监量
     */
    private Integer zjl;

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
     * 重点区域编号
     */
    public String getZdqybh() {
        return zdqybh;
    }

    /**
     * 重点区域编号
     */
    public void setZdqybh(String zdqybh) {
        this.zdqybh = zdqybh;
    }

    /**
     * 重点区域
     */
    public String getZdqy() {
        return zdqy;
    }

    /**
     * 重点区域
     */
    public void setZdqy(String zdqy) {
        this.zdqy = zdqy;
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
        DpSkglYzdqyxsnrzbb other = (DpSkglYzdqyxsnrzbb) that;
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
            && (this.getYf() == null ? other.getYf() == null : this.getYf().equals(other.getYf()))
            && (this.getXsnrbh() == null ? other.getXsnrbh() == null : this.getXsnrbh().equals(other.getXsnrbh()))
            && (this.getXsnr() == null ? other.getXsnr() == null : this.getXsnr().equals(other.getXsnr()))
            && (this.getZdqybh() == null ? other.getZdqybh() == null : this.getZdqybh().equals(other.getZdqybh()))
            && (this.getZdqy() == null ? other.getZdqy() == null : this.getZdqy().equals(other.getZdqy()))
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
            && (this.getGllzgll() == null ? other.getGllzgll() == null : this.getGllzgll().equals(other.getGllzgll()))
            && (this.getSfglgll() == null ? other.getSfglgll() == null : this.getSfglgll().equals(other.getSfglgll()))
            && (this.getGlyhzyl() == null ? other.getGlyhzyl() == null : this.getGlyhzyl().equals(other.getGlyhzyl()))
            && (this.getGlyjgll() == null ? other.getGlyjgll() == null : this.getGlyjgll().equals(other.getGlyjgll()))
            && (this.getAqscl() == null ? other.getAqscl() == null : this.getAqscl().equals(other.getAqscl()))
            && (this.getFxczcl() == null ? other.getFxczcl() == null : this.getFxczcl().equals(other.getFxczcl()))
            && (this.getGdzxll() == null ? other.getGdzxll() == null : this.getGdzxll().equals(other.getGdzxll()))
            && (this.getGdbhql() == null ? other.getGdbhql() == null : this.getGdbhql().equals(other.getGdbhql()))
            && (this.getGjl() == null ? other.getGjl() == null : this.getGjl().equals(other.getGjl()))
            && (this.getZjl() == null ? other.getZjl() == null : this.getZjl().equals(other.getZjl()));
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
        result = prime * result + ((getYf() == null) ? 0 : getYf().hashCode());
        result = prime * result + ((getXsnrbh() == null) ? 0 : getXsnrbh().hashCode());
        result = prime * result + ((getXsnr() == null) ? 0 : getXsnr().hashCode());
        result = prime * result + ((getZdqybh() == null) ? 0 : getZdqybh().hashCode());
        result = prime * result + ((getZdqy() == null) ? 0 : getZdqy().hashCode());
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
        result = prime * result + ((getGllzgll() == null) ? 0 : getGllzgll().hashCode());
        result = prime * result + ((getSfglgll() == null) ? 0 : getSfglgll().hashCode());
        result = prime * result + ((getGlyhzyl() == null) ? 0 : getGlyhzyl().hashCode());
        result = prime * result + ((getGlyjgll() == null) ? 0 : getGlyjgll().hashCode());
        result = prime * result + ((getAqscl() == null) ? 0 : getAqscl().hashCode());
        result = prime * result + ((getFxczcl() == null) ? 0 : getFxczcl().hashCode());
        result = prime * result + ((getGdzxll() == null) ? 0 : getGdzxll().hashCode());
        result = prime * result + ((getGdbhql() == null) ? 0 : getGdbhql().hashCode());
        result = prime * result + ((getGjl() == null) ? 0 : getGjl().hashCode());
        result = prime * result + ((getZjl() == null) ? 0 : getZjl().hashCode());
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
        sb.append(", yf=").append(yf);
        sb.append(", xsnrbh=").append(xsnrbh);
        sb.append(", xsnr=").append(xsnr);
        sb.append(", zdqybh=").append(zdqybh);
        sb.append(", zdqy=").append(zdqy);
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
        sb.append(", gllzgll=").append(gllzgll);
        sb.append(", sfglgll=").append(sfglgll);
        sb.append(", glyhzyl=").append(glyhzyl);
        sb.append(", glyjgll=").append(glyjgll);
        sb.append(", aqscl=").append(aqscl);
        sb.append(", fxczcl=").append(fxczcl);
        sb.append(", gdzxll=").append(gdzxll);
        sb.append(", gdbhql=").append(gdbhql);
        sb.append(", gjl=").append(gjl);
        sb.append(", zjl=").append(zjl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}