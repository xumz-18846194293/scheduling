package com.bdsoft.bigScreenExtract.ajsl.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * 大屏-案件审理-日支队指标表
 * @TableName DP_AJSL_RZDZBB
 */
@TableName(value ="DP_AJSL_RZDZBB")
public class DpAjslRzdzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 投诉案件量
     */
    private Integer tsajl;

    /**
     * 举报案件量
     */
    private Integer jbajl;

    /**
     * 网上稽查量
     */
    private Integer wsjcl;

    /**
     * 非现场执法量
     */
    private Integer fxczfl;

    /**
     * 媒体曝光量
     */
    private Integer mtbgl;

    /**
     * 其他案件来源量
     */
    private Integer qtajlyl;

    /**
     * 移交案件量
     */
    private Integer ajyjl;

    /**
     * 运政北京城管转入量
     */
    private Integer yzbjcgzrl;

    /**
     * 北京市运输管理局转入量
     */
    private Integer bjsysgljzrl;

    /**
     * 旅游局转入量
     */
    private Integer lyjzrl;

    /**
     * 公交保卫总队转入量
     */
    private Integer gjbwzdzrl;

    /**
     * 属地公路分局转入量
     */
    private Integer sdglfjzrl;

    /**
     * 属地交通局转入量
     */
    private Integer sdjtjzrl;

    /**
     * 轨道运营单位移交量
     */
    private Integer gdyydwyjl;

    /**
     * 轨道交通运营管理处量
     */
    private Integer gdjtsssbglcl;

    /**
     * 公共交通设施设备管理处量
     */
    private Integer ggjtsssbglcl;

    /**
     * 公交集团稽查量
     */
    private Integer gjjtjcl;

    /**
     * 公交北京城管转入量
     */
    private Integer gjbjcgzrl;

    /**
     * 分公司上报量
     */
    private Integer fgssbl;

    /**
     * 公路建设处移交量
     */
    private Integer gljscyjl;

    /**
     * 政府交办量
     */
    private Integer zfjbl;

    /**
     * 案件移出量
     */
    private Integer ajycl;

    /**
     * 行政机关移出量
     */
    private Integer xzjgycl;

    /**
     * 司法机关移出量
     */
    private Integer sfjgycl;

    /**
     * 监察机关移出量
     */
    private Integer jcjgycl;

    /**
     * 检查案件量
     */
    private Integer jcajl;

    /**
     * 简易程序案件量
     */
    private Integer jycxajl;

    /**
     * 普通程序案件量
     */
    private Integer ptcxajl;

    /**
     * 听证程序案件量
     */
    private Integer tzcxajl;

    /**
     * 集体讨论程序案件量
     */
    private Integer jttlcxajl;

    /**
     * 已申请强制执行程序案件量
     */
    private Integer ysqqzzxcxajl;

    /**
     * 采取先行登记保存措施案件量
     */
    private Integer cqxxdjbccsajl;

    /**
     * 采取强制措施案件量
     */
    private Integer cqqzcsajl;

    /**
     * 行政处罚案件数量
     */
    private Integer xzcfajsl;

    /**
     * 未处罚案件量
     */
    private Integer wcfajl;

    /**
     * 不予立案量
     */
    private Integer bylal;

    /**
     * 终止调查案件量
     */
    private Integer zzdcajl;

    /**
     * 不予行政处罚案件量
     */
    private Integer byxzcfajl;

    /**
     * 撤销案件量
     */
    private Integer cxajl;

    /**
     * 经责令改正后改正合格案件量
     */
    private Integer jzlgzhgzhgajl;

    /**
     * 录入登记
     */
    private Integer lrdjjdl;

    /**
     * 立案审批
     */
    private Integer lajdl;

    /**
     * 调查取证
     */
    private Integer ajdcjdl;

    /**
     * 审查决定
     */
    private Integer scjdjdl;

    /**
     * 办结
     */
    private Integer ajbjjdl;

    /**
     * 送达执行
     */
    private Integer sdzxjdl;

    /**
     * 结案报告
     */
    private Integer jajdl;

    /**
     * 归档
     */
    private Integer ajgdjdl;

    /**
     * 罚款量
     */
    private Integer fkl;

    /**
     * 警告量
     */
    private Integer jgl;

    /**
     * 通报批评量
     */
    private Integer tbppl;

    /**
     * 没收违法所得量
     */
    private Integer mswfsdl;

    /**
     * 没收非法财物量
     */
    private Integer msffcwl;

    /**
     * 暂扣许可证件量
     */
    private Integer zkxkzjl;

    /**
     * 降低资质等级量
     */
    private Integer jdzzdjl;

    /**
     * 吊销许可证件量
     */
    private Integer dxxkzjl;

    /**
     * 限制开展经营活动量
     */
    private Integer xzkzjyhdl;

    /**
     * 责令停产停业量
     */
    private Integer zltctyl;

    /**
     * 限制从业量
     */
    private Integer xzcyl;

    /**
     * 责令关闭量
     */
    private Integer zlgbl;

    /**
     * 其他处罚方式量
     */
    private Integer qtcffsl;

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
     * 上级交办量
     */
    private Integer sjjbl;

    /**
     * 举报投诉量
     */
    private Integer jbtsl;

    /**
     * 作出处罚量
     */
    private Integer zccfl;

    /**
     * 不予处罚量
     */
    private Integer bycfl;

    /**
     * 移送量
     */
    private Integer ysl;

    /**
     * 补充调查量
     */
    private Integer bcdcl;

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
     * 投诉案件量
     */
    public Integer getTsajl() {
        return tsajl;
    }

    /**
     * 投诉案件量
     */
    public void setTsajl(Integer tsajl) {
        this.tsajl = tsajl;
    }

    /**
     * 举报案件量
     */
    public Integer getJbajl() {
        return jbajl;
    }

    /**
     * 举报案件量
     */
    public void setJbajl(Integer jbajl) {
        this.jbajl = jbajl;
    }

    /**
     * 网上稽查量
     */
    public Integer getWsjcl() {
        return wsjcl;
    }

    /**
     * 网上稽查量
     */
    public void setWsjcl(Integer wsjcl) {
        this.wsjcl = wsjcl;
    }

    /**
     * 非现场执法量
     */
    public Integer getFxczfl() {
        return fxczfl;
    }

    /**
     * 非现场执法量
     */
    public void setFxczfl(Integer fxczfl) {
        this.fxczfl = fxczfl;
    }

    /**
     * 媒体曝光量
     */
    public Integer getMtbgl() {
        return mtbgl;
    }

    /**
     * 媒体曝光量
     */
    public void setMtbgl(Integer mtbgl) {
        this.mtbgl = mtbgl;
    }

    /**
     * 其他案件来源量
     */
    public Integer getQtajlyl() {
        return qtajlyl;
    }

    /**
     * 其他案件来源量
     */
    public void setQtajlyl(Integer qtajlyl) {
        this.qtajlyl = qtajlyl;
    }

    /**
     * 移交案件量
     */
    public Integer getAjyjl() {
        return ajyjl;
    }

    /**
     * 移交案件量
     */
    public void setAjyjl(Integer ajyjl) {
        this.ajyjl = ajyjl;
    }

    /**
     * 运政北京城管转入量
     */
    public Integer getYzbjcgzrl() {
        return yzbjcgzrl;
    }

    /**
     * 运政北京城管转入量
     */
    public void setYzbjcgzrl(Integer yzbjcgzrl) {
        this.yzbjcgzrl = yzbjcgzrl;
    }

    /**
     * 北京市运输管理局转入量
     */
    public Integer getBjsysgljzrl() {
        return bjsysgljzrl;
    }

    /**
     * 北京市运输管理局转入量
     */
    public void setBjsysgljzrl(Integer bjsysgljzrl) {
        this.bjsysgljzrl = bjsysgljzrl;
    }

    /**
     * 旅游局转入量
     */
    public Integer getLyjzrl() {
        return lyjzrl;
    }

    /**
     * 旅游局转入量
     */
    public void setLyjzrl(Integer lyjzrl) {
        this.lyjzrl = lyjzrl;
    }

    /**
     * 公交保卫总队转入量
     */
    public Integer getGjbwzdzrl() {
        return gjbwzdzrl;
    }

    /**
     * 公交保卫总队转入量
     */
    public void setGjbwzdzrl(Integer gjbwzdzrl) {
        this.gjbwzdzrl = gjbwzdzrl;
    }

    /**
     * 属地公路分局转入量
     */
    public Integer getSdglfjzrl() {
        return sdglfjzrl;
    }

    /**
     * 属地公路分局转入量
     */
    public void setSdglfjzrl(Integer sdglfjzrl) {
        this.sdglfjzrl = sdglfjzrl;
    }

    /**
     * 属地交通局转入量
     */
    public Integer getSdjtjzrl() {
        return sdjtjzrl;
    }

    /**
     * 属地交通局转入量
     */
    public void setSdjtjzrl(Integer sdjtjzrl) {
        this.sdjtjzrl = sdjtjzrl;
    }

    /**
     * 轨道运营单位移交量
     */
    public Integer getGdyydwyjl() {
        return gdyydwyjl;
    }

    /**
     * 轨道运营单位移交量
     */
    public void setGdyydwyjl(Integer gdyydwyjl) {
        this.gdyydwyjl = gdyydwyjl;
    }

    /**
     * 轨道交通运营管理处量
     */
    public Integer getGdjtsssbglcl() {
        return gdjtsssbglcl;
    }

    /**
     * 轨道交通运营管理处量
     */
    public void setGdjtsssbglcl(Integer gdjtsssbglcl) {
        this.gdjtsssbglcl = gdjtsssbglcl;
    }

    /**
     * 公共交通设施设备管理处量
     */
    public Integer getGgjtsssbglcl() {
        return ggjtsssbglcl;
    }

    /**
     * 公共交通设施设备管理处量
     */
    public void setGgjtsssbglcl(Integer ggjtsssbglcl) {
        this.ggjtsssbglcl = ggjtsssbglcl;
    }

    /**
     * 公交集团稽查量
     */
    public Integer getGjjtjcl() {
        return gjjtjcl;
    }

    /**
     * 公交集团稽查量
     */
    public void setGjjtjcl(Integer gjjtjcl) {
        this.gjjtjcl = gjjtjcl;
    }

    /**
     * 公交北京城管转入量
     */
    public Integer getGjbjcgzrl() {
        return gjbjcgzrl;
    }

    /**
     * 公交北京城管转入量
     */
    public void setGjbjcgzrl(Integer gjbjcgzrl) {
        this.gjbjcgzrl = gjbjcgzrl;
    }

    /**
     * 分公司上报量
     */
    public Integer getFgssbl() {
        return fgssbl;
    }

    /**
     * 分公司上报量
     */
    public void setFgssbl(Integer fgssbl) {
        this.fgssbl = fgssbl;
    }

    /**
     * 公路建设处移交量
     */
    public Integer getGljscyjl() {
        return gljscyjl;
    }

    /**
     * 公路建设处移交量
     */
    public void setGljscyjl(Integer gljscyjl) {
        this.gljscyjl = gljscyjl;
    }

    /**
     * 政府交办量
     */
    public Integer getZfjbl() {
        return zfjbl;
    }

    /**
     * 政府交办量
     */
    public void setZfjbl(Integer zfjbl) {
        this.zfjbl = zfjbl;
    }

    /**
     * 案件移出量
     */
    public Integer getAjycl() {
        return ajycl;
    }

    /**
     * 案件移出量
     */
    public void setAjycl(Integer ajycl) {
        this.ajycl = ajycl;
    }

    /**
     * 行政机关移出量
     */
    public Integer getXzjgycl() {
        return xzjgycl;
    }

    /**
     * 行政机关移出量
     */
    public void setXzjgycl(Integer xzjgycl) {
        this.xzjgycl = xzjgycl;
    }

    /**
     * 司法机关移出量
     */
    public Integer getSfjgycl() {
        return sfjgycl;
    }

    /**
     * 司法机关移出量
     */
    public void setSfjgycl(Integer sfjgycl) {
        this.sfjgycl = sfjgycl;
    }

    /**
     * 监察机关移出量
     */
    public Integer getJcjgycl() {
        return jcjgycl;
    }

    /**
     * 监察机关移出量
     */
    public void setJcjgycl(Integer jcjgycl) {
        this.jcjgycl = jcjgycl;
    }

    /**
     * 检查案件量
     */
    public Integer getJcajl() {
        return jcajl;
    }

    /**
     * 检查案件量
     */
    public void setJcajl(Integer jcajl) {
        this.jcajl = jcajl;
    }

    /**
     * 简易程序案件量
     */
    public Integer getJycxajl() {
        return jycxajl;
    }

    /**
     * 简易程序案件量
     */
    public void setJycxajl(Integer jycxajl) {
        this.jycxajl = jycxajl;
    }

    /**
     * 普通程序案件量
     */
    public Integer getPtcxajl() {
        return ptcxajl;
    }

    /**
     * 普通程序案件量
     */
    public void setPtcxajl(Integer ptcxajl) {
        this.ptcxajl = ptcxajl;
    }

    /**
     * 听证程序案件量
     */
    public Integer getTzcxajl() {
        return tzcxajl;
    }

    /**
     * 听证程序案件量
     */
    public void setTzcxajl(Integer tzcxajl) {
        this.tzcxajl = tzcxajl;
    }

    /**
     * 集体讨论程序案件量
     */
    public Integer getJttlcxajl() {
        return jttlcxajl;
    }

    /**
     * 集体讨论程序案件量
     */
    public void setJttlcxajl(Integer jttlcxajl) {
        this.jttlcxajl = jttlcxajl;
    }

    /**
     * 已申请强制执行程序案件量
     */
    public Integer getYsqqzzxcxajl() {
        return ysqqzzxcxajl;
    }

    /**
     * 已申请强制执行程序案件量
     */
    public void setYsqqzzxcxajl(Integer ysqqzzxcxajl) {
        this.ysqqzzxcxajl = ysqqzzxcxajl;
    }

    /**
     * 采取先行登记保存措施案件量
     */
    public Integer getCqxxdjbccsajl() {
        return cqxxdjbccsajl;
    }

    /**
     * 采取先行登记保存措施案件量
     */
    public void setCqxxdjbccsajl(Integer cqxxdjbccsajl) {
        this.cqxxdjbccsajl = cqxxdjbccsajl;
    }

    /**
     * 采取强制措施案件量
     */
    public Integer getCqqzcsajl() {
        return cqqzcsajl;
    }

    /**
     * 采取强制措施案件量
     */
    public void setCqqzcsajl(Integer cqqzcsajl) {
        this.cqqzcsajl = cqqzcsajl;
    }

    /**
     * 行政处罚案件数量
     */
    public Integer getXzcfajsl() {
        return xzcfajsl;
    }

    /**
     * 行政处罚案件数量
     */
    public void setXzcfajsl(Integer xzcfajsl) {
        this.xzcfajsl = xzcfajsl;
    }

    /**
     * 未处罚案件量
     */
    public Integer getWcfajl() {
        return wcfajl;
    }

    /**
     * 未处罚案件量
     */
    public void setWcfajl(Integer wcfajl) {
        this.wcfajl = wcfajl;
    }

    /**
     * 不予立案量
     */
    public Integer getBylal() {
        return bylal;
    }

    /**
     * 不予立案量
     */
    public void setBylal(Integer bylal) {
        this.bylal = bylal;
    }

    /**
     * 终止调查案件量
     */
    public Integer getZzdcajl() {
        return zzdcajl;
    }

    /**
     * 终止调查案件量
     */
    public void setZzdcajl(Integer zzdcajl) {
        this.zzdcajl = zzdcajl;
    }

    /**
     * 不予行政处罚案件量
     */
    public Integer getByxzcfajl() {
        return byxzcfajl;
    }

    /**
     * 不予行政处罚案件量
     */
    public void setByxzcfajl(Integer byxzcfajl) {
        this.byxzcfajl = byxzcfajl;
    }

    /**
     * 撤销案件量
     */
    public Integer getCxajl() {
        return cxajl;
    }

    /**
     * 撤销案件量
     */
    public void setCxajl(Integer cxajl) {
        this.cxajl = cxajl;
    }

    /**
     * 经责令改正后改正合格案件量
     */
    public Integer getJzlgzhgzhgajl() {
        return jzlgzhgzhgajl;
    }

    /**
     * 经责令改正后改正合格案件量
     */
    public void setJzlgzhgzhgajl(Integer jzlgzhgzhgajl) {
        this.jzlgzhgzhgajl = jzlgzhgzhgajl;
    }

    /**
     * 录入登记
     */
    public Integer getLrdjjdl() {
        return lrdjjdl;
    }

    /**
     * 录入登记
     */
    public void setLrdjjdl(Integer lrdjjdl) {
        this.lrdjjdl = lrdjjdl;
    }

    /**
     * 立案审批
     */
    public Integer getLajdl() {
        return lajdl;
    }

    /**
     * 立案审批
     */
    public void setLajdl(Integer lajdl) {
        this.lajdl = lajdl;
    }

    /**
     * 调查取证
     */
    public Integer getAjdcjdl() {
        return ajdcjdl;
    }

    /**
     * 调查取证
     */
    public void setAjdcjdl(Integer ajdcjdl) {
        this.ajdcjdl = ajdcjdl;
    }

    /**
     * 审查决定
     */
    public Integer getScjdjdl() {
        return scjdjdl;
    }

    /**
     * 审查决定
     */
    public void setScjdjdl(Integer scjdjdl) {
        this.scjdjdl = scjdjdl;
    }

    /**
     * 办结
     */
    public Integer getAjbjjdl() {
        return ajbjjdl;
    }

    /**
     * 办结
     */
    public void setAjbjjdl(Integer ajbjjdl) {
        this.ajbjjdl = ajbjjdl;
    }

    /**
     * 送达执行
     */
    public Integer getSdzxjdl() {
        return sdzxjdl;
    }

    /**
     * 送达执行
     */
    public void setSdzxjdl(Integer sdzxjdl) {
        this.sdzxjdl = sdzxjdl;
    }

    /**
     * 结案报告
     */
    public Integer getJajdl() {
        return jajdl;
    }

    /**
     * 结案报告
     */
    public void setJajdl(Integer jajdl) {
        this.jajdl = jajdl;
    }

    /**
     * 归档
     */
    public Integer getAjgdjdl() {
        return ajgdjdl;
    }

    /**
     * 归档
     */
    public void setAjgdjdl(Integer ajgdjdl) {
        this.ajgdjdl = ajgdjdl;
    }

    /**
     * 罚款量
     */
    public Integer getFkl() {
        return fkl;
    }

    /**
     * 罚款量
     */
    public void setFkl(Integer fkl) {
        this.fkl = fkl;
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

    /**
     * 通报批评量
     */
    public Integer getTbppl() {
        return tbppl;
    }

    /**
     * 通报批评量
     */
    public void setTbppl(Integer tbppl) {
        this.tbppl = tbppl;
    }

    /**
     * 没收违法所得量
     */
    public Integer getMswfsdl() {
        return mswfsdl;
    }

    /**
     * 没收违法所得量
     */
    public void setMswfsdl(Integer mswfsdl) {
        this.mswfsdl = mswfsdl;
    }

    /**
     * 没收非法财物量
     */
    public Integer getMsffcwl() {
        return msffcwl;
    }

    /**
     * 没收非法财物量
     */
    public void setMsffcwl(Integer msffcwl) {
        this.msffcwl = msffcwl;
    }

    /**
     * 暂扣许可证件量
     */
    public Integer getZkxkzjl() {
        return zkxkzjl;
    }

    /**
     * 暂扣许可证件量
     */
    public void setZkxkzjl(Integer zkxkzjl) {
        this.zkxkzjl = zkxkzjl;
    }

    /**
     * 降低资质等级量
     */
    public Integer getJdzzdjl() {
        return jdzzdjl;
    }

    /**
     * 降低资质等级量
     */
    public void setJdzzdjl(Integer jdzzdjl) {
        this.jdzzdjl = jdzzdjl;
    }

    /**
     * 吊销许可证件量
     */
    public Integer getDxxkzjl() {
        return dxxkzjl;
    }

    /**
     * 吊销许可证件量
     */
    public void setDxxkzjl(Integer dxxkzjl) {
        this.dxxkzjl = dxxkzjl;
    }

    /**
     * 限制开展经营活动量
     */
    public Integer getXzkzjyhdl() {
        return xzkzjyhdl;
    }

    /**
     * 限制开展经营活动量
     */
    public void setXzkzjyhdl(Integer xzkzjyhdl) {
        this.xzkzjyhdl = xzkzjyhdl;
    }

    /**
     * 责令停产停业量
     */
    public Integer getZltctyl() {
        return zltctyl;
    }

    /**
     * 责令停产停业量
     */
    public void setZltctyl(Integer zltctyl) {
        this.zltctyl = zltctyl;
    }

    /**
     * 限制从业量
     */
    public Integer getXzcyl() {
        return xzcyl;
    }

    /**
     * 限制从业量
     */
    public void setXzcyl(Integer xzcyl) {
        this.xzcyl = xzcyl;
    }

    /**
     * 责令关闭量
     */
    public Integer getZlgbl() {
        return zlgbl;
    }

    /**
     * 责令关闭量
     */
    public void setZlgbl(Integer zlgbl) {
        this.zlgbl = zlgbl;
    }

    /**
     * 其他处罚方式量
     */
    public Integer getQtcffsl() {
        return qtcffsl;
    }

    /**
     * 其他处罚方式量
     */
    public void setQtcffsl(Integer qtcffsl) {
        this.qtcffsl = qtcffsl;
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
     * 上级交办量
     */
    public Integer getSjjbl() {
        return sjjbl;
    }

    /**
     * 上级交办量
     */
    public void setSjjbl(Integer sjjbl) {
        this.sjjbl = sjjbl;
    }

    /**
     * 举报投诉量
     */
    public Integer getJbtsl() {
        return jbtsl;
    }

    /**
     * 举报投诉量
     */
    public void setJbtsl(Integer jbtsl) {
        this.jbtsl = jbtsl;
    }

    /**
     * 作出处罚量
     */
    public Integer getZccfl() {
        return zccfl;
    }

    /**
     * 作出处罚量
     */
    public void setZccfl(Integer zccfl) {
        this.zccfl = zccfl;
    }

    /**
     * 不予处罚量
     */
    public Integer getBycfl() {
        return bycfl;
    }

    /**
     * 不予处罚量
     */
    public void setBycfl(Integer bycfl) {
        this.bycfl = bycfl;
    }

    /**
     * 移送量
     */
    public Integer getYsl() {
        return ysl;
    }

    /**
     * 移送量
     */
    public void setYsl(Integer ysl) {
        this.ysl = ysl;
    }

    /**
     * 补充调查量
     */
    public Integer getBcdcl() {
        return bcdcl;
    }

    /**
     * 补充调查量
     */
    public void setBcdcl(Integer bcdcl) {
        this.bcdcl = bcdcl;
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
        DpAjslRzdzbb other = (DpAjslRzdzbb) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getTsajl() == null ? other.getTsajl() == null : this.getTsajl().equals(other.getTsajl()))
            && (this.getJbajl() == null ? other.getJbajl() == null : this.getJbajl().equals(other.getJbajl()))
            && (this.getWsjcl() == null ? other.getWsjcl() == null : this.getWsjcl().equals(other.getWsjcl()))
            && (this.getFxczfl() == null ? other.getFxczfl() == null : this.getFxczfl().equals(other.getFxczfl()))
            && (this.getMtbgl() == null ? other.getMtbgl() == null : this.getMtbgl().equals(other.getMtbgl()))
            && (this.getQtajlyl() == null ? other.getQtajlyl() == null : this.getQtajlyl().equals(other.getQtajlyl()))
            && (this.getAjyjl() == null ? other.getAjyjl() == null : this.getAjyjl().equals(other.getAjyjl()))
            && (this.getYzbjcgzrl() == null ? other.getYzbjcgzrl() == null : this.getYzbjcgzrl().equals(other.getYzbjcgzrl()))
            && (this.getBjsysgljzrl() == null ? other.getBjsysgljzrl() == null : this.getBjsysgljzrl().equals(other.getBjsysgljzrl()))
            && (this.getLyjzrl() == null ? other.getLyjzrl() == null : this.getLyjzrl().equals(other.getLyjzrl()))
            && (this.getGjbwzdzrl() == null ? other.getGjbwzdzrl() == null : this.getGjbwzdzrl().equals(other.getGjbwzdzrl()))
            && (this.getSdglfjzrl() == null ? other.getSdglfjzrl() == null : this.getSdglfjzrl().equals(other.getSdglfjzrl()))
            && (this.getSdjtjzrl() == null ? other.getSdjtjzrl() == null : this.getSdjtjzrl().equals(other.getSdjtjzrl()))
            && (this.getGdyydwyjl() == null ? other.getGdyydwyjl() == null : this.getGdyydwyjl().equals(other.getGdyydwyjl()))
            && (this.getGdjtsssbglcl() == null ? other.getGdjtsssbglcl() == null : this.getGdjtsssbglcl().equals(other.getGdjtsssbglcl()))
            && (this.getGgjtsssbglcl() == null ? other.getGgjtsssbglcl() == null : this.getGgjtsssbglcl().equals(other.getGgjtsssbglcl()))
            && (this.getGjjtjcl() == null ? other.getGjjtjcl() == null : this.getGjjtjcl().equals(other.getGjjtjcl()))
            && (this.getGjbjcgzrl() == null ? other.getGjbjcgzrl() == null : this.getGjbjcgzrl().equals(other.getGjbjcgzrl()))
            && (this.getFgssbl() == null ? other.getFgssbl() == null : this.getFgssbl().equals(other.getFgssbl()))
            && (this.getGljscyjl() == null ? other.getGljscyjl() == null : this.getGljscyjl().equals(other.getGljscyjl()))
            && (this.getZfjbl() == null ? other.getZfjbl() == null : this.getZfjbl().equals(other.getZfjbl()))
            && (this.getAjycl() == null ? other.getAjycl() == null : this.getAjycl().equals(other.getAjycl()))
            && (this.getXzjgycl() == null ? other.getXzjgycl() == null : this.getXzjgycl().equals(other.getXzjgycl()))
            && (this.getSfjgycl() == null ? other.getSfjgycl() == null : this.getSfjgycl().equals(other.getSfjgycl()))
            && (this.getJcjgycl() == null ? other.getJcjgycl() == null : this.getJcjgycl().equals(other.getJcjgycl()))
            && (this.getJcajl() == null ? other.getJcajl() == null : this.getJcajl().equals(other.getJcajl()))
            && (this.getJycxajl() == null ? other.getJycxajl() == null : this.getJycxajl().equals(other.getJycxajl()))
            && (this.getPtcxajl() == null ? other.getPtcxajl() == null : this.getPtcxajl().equals(other.getPtcxajl()))
            && (this.getTzcxajl() == null ? other.getTzcxajl() == null : this.getTzcxajl().equals(other.getTzcxajl()))
            && (this.getJttlcxajl() == null ? other.getJttlcxajl() == null : this.getJttlcxajl().equals(other.getJttlcxajl()))
            && (this.getYsqqzzxcxajl() == null ? other.getYsqqzzxcxajl() == null : this.getYsqqzzxcxajl().equals(other.getYsqqzzxcxajl()))
            && (this.getCqxxdjbccsajl() == null ? other.getCqxxdjbccsajl() == null : this.getCqxxdjbccsajl().equals(other.getCqxxdjbccsajl()))
            && (this.getCqqzcsajl() == null ? other.getCqqzcsajl() == null : this.getCqqzcsajl().equals(other.getCqqzcsajl()))
            && (this.getXzcfajsl() == null ? other.getXzcfajsl() == null : this.getXzcfajsl().equals(other.getXzcfajsl()))
            && (this.getWcfajl() == null ? other.getWcfajl() == null : this.getWcfajl().equals(other.getWcfajl()))
            && (this.getBylal() == null ? other.getBylal() == null : this.getBylal().equals(other.getBylal()))
            && (this.getZzdcajl() == null ? other.getZzdcajl() == null : this.getZzdcajl().equals(other.getZzdcajl()))
            && (this.getByxzcfajl() == null ? other.getByxzcfajl() == null : this.getByxzcfajl().equals(other.getByxzcfajl()))
            && (this.getCxajl() == null ? other.getCxajl() == null : this.getCxajl().equals(other.getCxajl()))
            && (this.getJzlgzhgzhgajl() == null ? other.getJzlgzhgzhgajl() == null : this.getJzlgzhgzhgajl().equals(other.getJzlgzhgzhgajl()))
            && (this.getLrdjjdl() == null ? other.getLrdjjdl() == null : this.getLrdjjdl().equals(other.getLrdjjdl()))
            && (this.getLajdl() == null ? other.getLajdl() == null : this.getLajdl().equals(other.getLajdl()))
            && (this.getAjdcjdl() == null ? other.getAjdcjdl() == null : this.getAjdcjdl().equals(other.getAjdcjdl()))
            && (this.getScjdjdl() == null ? other.getScjdjdl() == null : this.getScjdjdl().equals(other.getScjdjdl()))
            && (this.getAjbjjdl() == null ? other.getAjbjjdl() == null : this.getAjbjjdl().equals(other.getAjbjjdl()))
            && (this.getSdzxjdl() == null ? other.getSdzxjdl() == null : this.getSdzxjdl().equals(other.getSdzxjdl()))
            && (this.getJajdl() == null ? other.getJajdl() == null : this.getJajdl().equals(other.getJajdl()))
            && (this.getAjgdjdl() == null ? other.getAjgdjdl() == null : this.getAjgdjdl().equals(other.getAjgdjdl()))
            && (this.getFkl() == null ? other.getFkl() == null : this.getFkl().equals(other.getFkl()))
            && (this.getJgl() == null ? other.getJgl() == null : this.getJgl().equals(other.getJgl()))
            && (this.getTbppl() == null ? other.getTbppl() == null : this.getTbppl().equals(other.getTbppl()))
            && (this.getMswfsdl() == null ? other.getMswfsdl() == null : this.getMswfsdl().equals(other.getMswfsdl()))
            && (this.getMsffcwl() == null ? other.getMsffcwl() == null : this.getMsffcwl().equals(other.getMsffcwl()))
            && (this.getZkxkzjl() == null ? other.getZkxkzjl() == null : this.getZkxkzjl().equals(other.getZkxkzjl()))
            && (this.getJdzzdjl() == null ? other.getJdzzdjl() == null : this.getJdzzdjl().equals(other.getJdzzdjl()))
            && (this.getDxxkzjl() == null ? other.getDxxkzjl() == null : this.getDxxkzjl().equals(other.getDxxkzjl()))
            && (this.getXzkzjyhdl() == null ? other.getXzkzjyhdl() == null : this.getXzkzjyhdl().equals(other.getXzkzjyhdl()))
            && (this.getZltctyl() == null ? other.getZltctyl() == null : this.getZltctyl().equals(other.getZltctyl()))
            && (this.getXzcyl() == null ? other.getXzcyl() == null : this.getXzcyl().equals(other.getXzcyl()))
            && (this.getZlgbl() == null ? other.getZlgbl() == null : this.getZlgbl().equals(other.getZlgbl()))
            && (this.getQtcffsl() == null ? other.getQtcffsl() == null : this.getQtcffsl().equals(other.getQtcffsl()))
            && (this.getCjsj() == null ? other.getCjsj() == null : this.getCjsj().equals(other.getCjsj()))
            && (this.getGxsj() == null ? other.getGxsj() == null : this.getGxsj().equals(other.getGxsj()))
            && (this.getNyr() == null ? other.getNyr() == null : this.getNyr().equals(other.getNyr()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZd() == null ? other.getZd() == null : this.getZd().equals(other.getZd()))
            && (this.getSjjbl() == null ? other.getSjjbl() == null : this.getSjjbl().equals(other.getSjjbl()))
            && (this.getJbtsl() == null ? other.getJbtsl() == null : this.getJbtsl().equals(other.getJbtsl()))
            && (this.getZccfl() == null ? other.getZccfl() == null : this.getZccfl().equals(other.getZccfl()))
            && (this.getBycfl() == null ? other.getBycfl() == null : this.getBycfl().equals(other.getBycfl()))
            && (this.getYsl() == null ? other.getYsl() == null : this.getYsl().equals(other.getYsl()))
            && (this.getBcdcl() == null ? other.getBcdcl() == null : this.getBcdcl().equals(other.getBcdcl()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getTsajl() == null) ? 0 : getTsajl().hashCode());
        result = prime * result + ((getJbajl() == null) ? 0 : getJbajl().hashCode());
        result = prime * result + ((getWsjcl() == null) ? 0 : getWsjcl().hashCode());
        result = prime * result + ((getFxczfl() == null) ? 0 : getFxczfl().hashCode());
        result = prime * result + ((getMtbgl() == null) ? 0 : getMtbgl().hashCode());
        result = prime * result + ((getQtajlyl() == null) ? 0 : getQtajlyl().hashCode());
        result = prime * result + ((getAjyjl() == null) ? 0 : getAjyjl().hashCode());
        result = prime * result + ((getYzbjcgzrl() == null) ? 0 : getYzbjcgzrl().hashCode());
        result = prime * result + ((getBjsysgljzrl() == null) ? 0 : getBjsysgljzrl().hashCode());
        result = prime * result + ((getLyjzrl() == null) ? 0 : getLyjzrl().hashCode());
        result = prime * result + ((getGjbwzdzrl() == null) ? 0 : getGjbwzdzrl().hashCode());
        result = prime * result + ((getSdglfjzrl() == null) ? 0 : getSdglfjzrl().hashCode());
        result = prime * result + ((getSdjtjzrl() == null) ? 0 : getSdjtjzrl().hashCode());
        result = prime * result + ((getGdyydwyjl() == null) ? 0 : getGdyydwyjl().hashCode());
        result = prime * result + ((getGdjtsssbglcl() == null) ? 0 : getGdjtsssbglcl().hashCode());
        result = prime * result + ((getGgjtsssbglcl() == null) ? 0 : getGgjtsssbglcl().hashCode());
        result = prime * result + ((getGjjtjcl() == null) ? 0 : getGjjtjcl().hashCode());
        result = prime * result + ((getGjbjcgzrl() == null) ? 0 : getGjbjcgzrl().hashCode());
        result = prime * result + ((getFgssbl() == null) ? 0 : getFgssbl().hashCode());
        result = prime * result + ((getGljscyjl() == null) ? 0 : getGljscyjl().hashCode());
        result = prime * result + ((getZfjbl() == null) ? 0 : getZfjbl().hashCode());
        result = prime * result + ((getAjycl() == null) ? 0 : getAjycl().hashCode());
        result = prime * result + ((getXzjgycl() == null) ? 0 : getXzjgycl().hashCode());
        result = prime * result + ((getSfjgycl() == null) ? 0 : getSfjgycl().hashCode());
        result = prime * result + ((getJcjgycl() == null) ? 0 : getJcjgycl().hashCode());
        result = prime * result + ((getJcajl() == null) ? 0 : getJcajl().hashCode());
        result = prime * result + ((getJycxajl() == null) ? 0 : getJycxajl().hashCode());
        result = prime * result + ((getPtcxajl() == null) ? 0 : getPtcxajl().hashCode());
        result = prime * result + ((getTzcxajl() == null) ? 0 : getTzcxajl().hashCode());
        result = prime * result + ((getJttlcxajl() == null) ? 0 : getJttlcxajl().hashCode());
        result = prime * result + ((getYsqqzzxcxajl() == null) ? 0 : getYsqqzzxcxajl().hashCode());
        result = prime * result + ((getCqxxdjbccsajl() == null) ? 0 : getCqxxdjbccsajl().hashCode());
        result = prime * result + ((getCqqzcsajl() == null) ? 0 : getCqqzcsajl().hashCode());
        result = prime * result + ((getXzcfajsl() == null) ? 0 : getXzcfajsl().hashCode());
        result = prime * result + ((getWcfajl() == null) ? 0 : getWcfajl().hashCode());
        result = prime * result + ((getBylal() == null) ? 0 : getBylal().hashCode());
        result = prime * result + ((getZzdcajl() == null) ? 0 : getZzdcajl().hashCode());
        result = prime * result + ((getByxzcfajl() == null) ? 0 : getByxzcfajl().hashCode());
        result = prime * result + ((getCxajl() == null) ? 0 : getCxajl().hashCode());
        result = prime * result + ((getJzlgzhgzhgajl() == null) ? 0 : getJzlgzhgzhgajl().hashCode());
        result = prime * result + ((getLrdjjdl() == null) ? 0 : getLrdjjdl().hashCode());
        result = prime * result + ((getLajdl() == null) ? 0 : getLajdl().hashCode());
        result = prime * result + ((getAjdcjdl() == null) ? 0 : getAjdcjdl().hashCode());
        result = prime * result + ((getScjdjdl() == null) ? 0 : getScjdjdl().hashCode());
        result = prime * result + ((getAjbjjdl() == null) ? 0 : getAjbjjdl().hashCode());
        result = prime * result + ((getSdzxjdl() == null) ? 0 : getSdzxjdl().hashCode());
        result = prime * result + ((getJajdl() == null) ? 0 : getJajdl().hashCode());
        result = prime * result + ((getAjgdjdl() == null) ? 0 : getAjgdjdl().hashCode());
        result = prime * result + ((getFkl() == null) ? 0 : getFkl().hashCode());
        result = prime * result + ((getJgl() == null) ? 0 : getJgl().hashCode());
        result = prime * result + ((getTbppl() == null) ? 0 : getTbppl().hashCode());
        result = prime * result + ((getMswfsdl() == null) ? 0 : getMswfsdl().hashCode());
        result = prime * result + ((getMsffcwl() == null) ? 0 : getMsffcwl().hashCode());
        result = prime * result + ((getZkxkzjl() == null) ? 0 : getZkxkzjl().hashCode());
        result = prime * result + ((getJdzzdjl() == null) ? 0 : getJdzzdjl().hashCode());
        result = prime * result + ((getDxxkzjl() == null) ? 0 : getDxxkzjl().hashCode());
        result = prime * result + ((getXzkzjyhdl() == null) ? 0 : getXzkzjyhdl().hashCode());
        result = prime * result + ((getZltctyl() == null) ? 0 : getZltctyl().hashCode());
        result = prime * result + ((getXzcyl() == null) ? 0 : getXzcyl().hashCode());
        result = prime * result + ((getZlgbl() == null) ? 0 : getZlgbl().hashCode());
        result = prime * result + ((getQtcffsl() == null) ? 0 : getQtcffsl().hashCode());
        result = prime * result + ((getCjsj() == null) ? 0 : getCjsj().hashCode());
        result = prime * result + ((getGxsj() == null) ? 0 : getGxsj().hashCode());
        result = prime * result + ((getNyr() == null) ? 0 : getNyr().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZd() == null) ? 0 : getZd().hashCode());
        result = prime * result + ((getSjjbl() == null) ? 0 : getSjjbl().hashCode());
        result = prime * result + ((getJbtsl() == null) ? 0 : getJbtsl().hashCode());
        result = prime * result + ((getZccfl() == null) ? 0 : getZccfl().hashCode());
        result = prime * result + ((getBycfl() == null) ? 0 : getBycfl().hashCode());
        result = prime * result + ((getYsl() == null) ? 0 : getYsl().hashCode());
        result = prime * result + ((getBcdcl() == null) ? 0 : getBcdcl().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", tsajl=").append(tsajl);
        sb.append(", jbajl=").append(jbajl);
        sb.append(", wsjcl=").append(wsjcl);
        sb.append(", fxczfl=").append(fxczfl);
        sb.append(", mtbgl=").append(mtbgl);
        sb.append(", qtajlyl=").append(qtajlyl);
        sb.append(", ajyjl=").append(ajyjl);
        sb.append(", yzbjcgzrl=").append(yzbjcgzrl);
        sb.append(", bjsysgljzrl=").append(bjsysgljzrl);
        sb.append(", lyjzrl=").append(lyjzrl);
        sb.append(", gjbwzdzrl=").append(gjbwzdzrl);
        sb.append(", sdglfjzrl=").append(sdglfjzrl);
        sb.append(", sdjtjzrl=").append(sdjtjzrl);
        sb.append(", gdyydwyjl=").append(gdyydwyjl);
        sb.append(", gdjtsssbglcl=").append(gdjtsssbglcl);
        sb.append(", ggjtsssbglcl=").append(ggjtsssbglcl);
        sb.append(", gjjtjcl=").append(gjjtjcl);
        sb.append(", gjbjcgzrl=").append(gjbjcgzrl);
        sb.append(", fgssbl=").append(fgssbl);
        sb.append(", gljscyjl=").append(gljscyjl);
        sb.append(", zfjbl=").append(zfjbl);
        sb.append(", ajycl=").append(ajycl);
        sb.append(", xzjgycl=").append(xzjgycl);
        sb.append(", sfjgycl=").append(sfjgycl);
        sb.append(", jcjgycl=").append(jcjgycl);
        sb.append(", jcajl=").append(jcajl);
        sb.append(", jycxajl=").append(jycxajl);
        sb.append(", ptcxajl=").append(ptcxajl);
        sb.append(", tzcxajl=").append(tzcxajl);
        sb.append(", jttlcxajl=").append(jttlcxajl);
        sb.append(", ysqqzzxcxajl=").append(ysqqzzxcxajl);
        sb.append(", cqxxdjbccsajl=").append(cqxxdjbccsajl);
        sb.append(", cqqzcsajl=").append(cqqzcsajl);
        sb.append(", xzcfajsl=").append(xzcfajsl);
        sb.append(", wcfajl=").append(wcfajl);
        sb.append(", bylal=").append(bylal);
        sb.append(", zzdcajl=").append(zzdcajl);
        sb.append(", byxzcfajl=").append(byxzcfajl);
        sb.append(", cxajl=").append(cxajl);
        sb.append(", jzlgzhgzhgajl=").append(jzlgzhgzhgajl);
        sb.append(", lrdjjdl=").append(lrdjjdl);
        sb.append(", lajdl=").append(lajdl);
        sb.append(", ajdcjdl=").append(ajdcjdl);
        sb.append(", scjdjdl=").append(scjdjdl);
        sb.append(", ajbjjdl=").append(ajbjjdl);
        sb.append(", sdzxjdl=").append(sdzxjdl);
        sb.append(", jajdl=").append(jajdl);
        sb.append(", ajgdjdl=").append(ajgdjdl);
        sb.append(", fkl=").append(fkl);
        sb.append(", jgl=").append(jgl);
        sb.append(", tbppl=").append(tbppl);
        sb.append(", mswfsdl=").append(mswfsdl);
        sb.append(", msffcwl=").append(msffcwl);
        sb.append(", zkxkzjl=").append(zkxkzjl);
        sb.append(", jdzzdjl=").append(jdzzdjl);
        sb.append(", dxxkzjl=").append(dxxkzjl);
        sb.append(", xzkzjyhdl=").append(xzkzjyhdl);
        sb.append(", zltctyl=").append(zltctyl);
        sb.append(", xzcyl=").append(xzcyl);
        sb.append(", zlgbl=").append(zlgbl);
        sb.append(", qtcffsl=").append(qtcffsl);
        sb.append(", cjsj=").append(cjsj);
        sb.append(", gxsj=").append(gxsj);
        sb.append(", nyr=").append(nyr);
        sb.append(", zdid=").append(zdid);
        sb.append(", zd=").append(zd);
        sb.append(", sjjbl=").append(sjjbl);
        sb.append(", jbtsl=").append(jbtsl);
        sb.append(", zccfl=").append(zccfl);
        sb.append(", bycfl=").append(bycfl);
        sb.append(", ysl=").append(ysl);
        sb.append(", bcdcl=").append(bcdcl);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}