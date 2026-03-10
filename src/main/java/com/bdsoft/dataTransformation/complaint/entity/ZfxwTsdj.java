package com.bdsoft.dataTransformation.complaint.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 执法行为_投诉登记
 * @TableName ZFXW_TSDJ
 */
@TableName(value ="ZFXW_TSDJ_ALL")
@Data
public class ZfxwTsdj implements Serializable {
    /**
     * 系统名称
     */
    private String sysName;

    /**
     * 系统code
     */
    private String sysCode;

    /**
     * 工单号
     */
    private String gdh;

    /**
     * 登记材料流水号
     */
    private String djcllsh;

    /**
     * 检查编号
     */
    private String jcbh;

    /**
     * 登记日期
     */
    private String djrq;

    /**
     * 投诉来源编码
     */
    private String tslybm;

    /**
     * 投诉来源
     */
    private String tsly;

    /**
     * 投诉人姓名
     */
    private String tsrxm;

    /**
     * 投诉人单位
     */
    private String tsrdw;

    /**
     * 投诉人地址
     */
    private String tsrdz;

    /**
     * 投诉人电话
     */
    private String tsrdh;

    /**
     * 邮政编码
     */
    private String yzbm;

    /**
     * 投诉时间
     */
    private String tssj;

    /**
     * 区县地址
     */
    private String qxdz;

    /**
     * 公司
     */
    private String gs;

    /**
     * 公司立户号
     */
    private String gslhh;

    /**
     * 公司所属区县
     */
    private String gsssqx;

    /**
     * 车号
     */
    private String ch;

    /**
     * 违章行为
     */
    private String wzxw;

    /**
     * 处理意见
     */
    private String clyj;

    /**
     * 处理意见详细
     */
    private String clyjxx;

    /**
     * 发送单位类型
     */
    private String fsdwlx;

    /**
     * 发送单位详细
     */
    private String fsdwxq;

    /**
     * 收件人
     */
    private String sjr;

    /**
     * 收件日期
     */
    private String sjrq;

    /**
     * 处理结果
     */
    private String cljg;

    /**
     * 经办人
     */
    private String jbr;

    /**
     * 处理时间
     */
    private String clsj;

    /**
     * 案件状态编码
     */
    private String ztbm;

    /**
     * 案件状态
     */
    private String zt;

    /**
     * 转处罚状态编码
     */
    private String zcfztbm;

    /**
     * 转处罚状态
     */
    private String zcfzt;

    /**
     * 登记部门
     */
    private String djbm;

    /**
     * 登记时间
     */
    private String djsj;

    /**
     * 登记人
     */
    private String djr;

    /**
     * 操作人员编号
     */
    private Integer czrybh;

    /**
     * 操作时间
     */
    private String czsj;

    /**
     * 是否删除
     */
    private Integer sfsc;

    /**
     * 上车地点
     */
    private String scdd;

    /**
     * 上车区县
     */
    private String scqx;

    /**
     * 下车地点
     */
    private String xcdd;

    /**
     * 下车区县
     */
    private String xcqx;

    /**
     * 案件类别
     */
    private String ajlb;

    /**
     * 行业类别编码
     */
    private String hylbbm;

    /**
     * 行业类别
     */
    private String hylb;

    /**
     * 投诉标识
     */
    private String tsbs;

    /**
     * 事件发生时间
     */
    private String sjfssj;

    /**
     * 上车时间
     */
    private String scsj;

    /**
     * 单位编号
     */
    private String dwbh;

    /**
     * 单位名称
     */
    private String dwmc;

    /**
     * 单位车辆指标数
     */
    private String clzbs;

    /**
     * 是否联系投诉人:1-是 2-否
     */
    private String sflxtsr;

    /**
     * 是否解决:1-是 3-否
     */
    private String sfjj;

    /**
     * 是否满意:1-是 4-否
     */
    private String sfmy;

    /**
     * 执法考核标记
     */
    private String assessMarkStatus;

    /**
     * 不纳入考核理由
     */
    private String cancelAssessReason;

    /**
     * 支队ID
     */
    private String zdid;

    /**
     * 支队名称
     */
    private String zdmc;

    /**
     * 所属区域
     */
    private String ssqy;

    /**
     * 投诉类别
     */
    private String tslb;

    /**
     * 投诉类别编码
     */
    private String tslbbm;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 投诉举报内容
     */
    private String content;

    /**
     * 
     */
    private String sszdqy;

    /**
     * 
     */
    private String hybkbm;

    /**
     * 
     */
    private String hybk;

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
        ZfxwTsdj other = (ZfxwTsdj) that;
        return (this.getSysName() == null ? other.getSysName() == null : this.getSysName().equals(other.getSysName()))
            && (this.getSysCode() == null ? other.getSysCode() == null : this.getSysCode().equals(other.getSysCode()))
            && (this.getGdh() == null ? other.getGdh() == null : this.getGdh().equals(other.getGdh()))
            && (this.getDjcllsh() == null ? other.getDjcllsh() == null : this.getDjcllsh().equals(other.getDjcllsh()))
            && (this.getJcbh() == null ? other.getJcbh() == null : this.getJcbh().equals(other.getJcbh()))
            && (this.getDjrq() == null ? other.getDjrq() == null : this.getDjrq().equals(other.getDjrq()))
            && (this.getTslybm() == null ? other.getTslybm() == null : this.getTslybm().equals(other.getTslybm()))
            && (this.getTsly() == null ? other.getTsly() == null : this.getTsly().equals(other.getTsly()))
            && (this.getTsrxm() == null ? other.getTsrxm() == null : this.getTsrxm().equals(other.getTsrxm()))
            && (this.getTsrdw() == null ? other.getTsrdw() == null : this.getTsrdw().equals(other.getTsrdw()))
            && (this.getTsrdz() == null ? other.getTsrdz() == null : this.getTsrdz().equals(other.getTsrdz()))
            && (this.getTsrdh() == null ? other.getTsrdh() == null : this.getTsrdh().equals(other.getTsrdh()))
            && (this.getYzbm() == null ? other.getYzbm() == null : this.getYzbm().equals(other.getYzbm()))
            && (this.getTssj() == null ? other.getTssj() == null : this.getTssj().equals(other.getTssj()))
            && (this.getQxdz() == null ? other.getQxdz() == null : this.getQxdz().equals(other.getQxdz()))
            && (this.getGs() == null ? other.getGs() == null : this.getGs().equals(other.getGs()))
            && (this.getGslhh() == null ? other.getGslhh() == null : this.getGslhh().equals(other.getGslhh()))
            && (this.getGsssqx() == null ? other.getGsssqx() == null : this.getGsssqx().equals(other.getGsssqx()))
            && (this.getCh() == null ? other.getCh() == null : this.getCh().equals(other.getCh()))
            && (this.getWzxw() == null ? other.getWzxw() == null : this.getWzxw().equals(other.getWzxw()))
            && (this.getClyj() == null ? other.getClyj() == null : this.getClyj().equals(other.getClyj()))
            && (this.getClyjxx() == null ? other.getClyjxx() == null : this.getClyjxx().equals(other.getClyjxx()))
            && (this.getFsdwlx() == null ? other.getFsdwlx() == null : this.getFsdwlx().equals(other.getFsdwlx()))
            && (this.getFsdwxq() == null ? other.getFsdwxq() == null : this.getFsdwxq().equals(other.getFsdwxq()))
            && (this.getSjr() == null ? other.getSjr() == null : this.getSjr().equals(other.getSjr()))
            && (this.getSjrq() == null ? other.getSjrq() == null : this.getSjrq().equals(other.getSjrq()))
            && (this.getCljg() == null ? other.getCljg() == null : this.getCljg().equals(other.getCljg()))
            && (this.getJbr() == null ? other.getJbr() == null : this.getJbr().equals(other.getJbr()))
            && (this.getClsj() == null ? other.getClsj() == null : this.getClsj().equals(other.getClsj()))
            && (this.getZtbm() == null ? other.getZtbm() == null : this.getZtbm().equals(other.getZtbm()))
            && (this.getZt() == null ? other.getZt() == null : this.getZt().equals(other.getZt()))
            && (this.getZcfztbm() == null ? other.getZcfztbm() == null : this.getZcfztbm().equals(other.getZcfztbm()))
            && (this.getZcfzt() == null ? other.getZcfzt() == null : this.getZcfzt().equals(other.getZcfzt()))
            && (this.getDjbm() == null ? other.getDjbm() == null : this.getDjbm().equals(other.getDjbm()))
            && (this.getDjsj() == null ? other.getDjsj() == null : this.getDjsj().equals(other.getDjsj()))
            && (this.getDjr() == null ? other.getDjr() == null : this.getDjr().equals(other.getDjr()))
            && (this.getCzrybh() == null ? other.getCzrybh() == null : this.getCzrybh().equals(other.getCzrybh()))
            && (this.getCzsj() == null ? other.getCzsj() == null : this.getCzsj().equals(other.getCzsj()))
            && (this.getSfsc() == null ? other.getSfsc() == null : this.getSfsc().equals(other.getSfsc()))
            && (this.getScdd() == null ? other.getScdd() == null : this.getScdd().equals(other.getScdd()))
            && (this.getScqx() == null ? other.getScqx() == null : this.getScqx().equals(other.getScqx()))
            && (this.getXcdd() == null ? other.getXcdd() == null : this.getXcdd().equals(other.getXcdd()))
            && (this.getXcqx() == null ? other.getXcqx() == null : this.getXcqx().equals(other.getXcqx()))
            && (this.getAjlb() == null ? other.getAjlb() == null : this.getAjlb().equals(other.getAjlb()))
            && (this.getHylbbm() == null ? other.getHylbbm() == null : this.getHylbbm().equals(other.getHylbbm()))
            && (this.getHylb() == null ? other.getHylb() == null : this.getHylb().equals(other.getHylb()))
            && (this.getTsbs() == null ? other.getTsbs() == null : this.getTsbs().equals(other.getTsbs()))
            && (this.getSjfssj() == null ? other.getSjfssj() == null : this.getSjfssj().equals(other.getSjfssj()))
            && (this.getScsj() == null ? other.getScsj() == null : this.getScsj().equals(other.getScsj()))
            && (this.getDwbh() == null ? other.getDwbh() == null : this.getDwbh().equals(other.getDwbh()))
            && (this.getDwmc() == null ? other.getDwmc() == null : this.getDwmc().equals(other.getDwmc()))
            && (this.getClzbs() == null ? other.getClzbs() == null : this.getClzbs().equals(other.getClzbs()))
            && (this.getSflxtsr() == null ? other.getSflxtsr() == null : this.getSflxtsr().equals(other.getSflxtsr()))
            && (this.getSfjj() == null ? other.getSfjj() == null : this.getSfjj().equals(other.getSfjj()))
            && (this.getSfmy() == null ? other.getSfmy() == null : this.getSfmy().equals(other.getSfmy()))
            && (this.getAssessMarkStatus() == null ? other.getAssessMarkStatus() == null : this.getAssessMarkStatus().equals(other.getAssessMarkStatus()))
            && (this.getCancelAssessReason() == null ? other.getCancelAssessReason() == null : this.getCancelAssessReason().equals(other.getCancelAssessReason()))
            && (this.getZdid() == null ? other.getZdid() == null : this.getZdid().equals(other.getZdid()))
            && (this.getZdmc() == null ? other.getZdmc() == null : this.getZdmc().equals(other.getZdmc()))
            && (this.getSsqy() == null ? other.getSsqy() == null : this.getSsqy().equals(other.getSsqy()))
            && (this.getTslb() == null ? other.getTslb() == null : this.getTslb().equals(other.getTslb()))
            && (this.getTslbbm() == null ? other.getTslbbm() == null : this.getTslbbm().equals(other.getTslbbm()))
            && (this.getCreateTime() == null ? other.getCreateTime() == null : this.getCreateTime().equals(other.getCreateTime()))
            && (this.getContent() == null ? other.getContent() == null : this.getContent().equals(other.getContent()))
            && (this.getSszdqy() == null ? other.getSszdqy() == null : this.getSszdqy().equals(other.getSszdqy()))
            && (this.getHybkbm() == null ? other.getHybkbm() == null : this.getHybkbm().equals(other.getHybkbm()))
            && (this.getHybk() == null ? other.getHybk() == null : this.getHybk().equals(other.getHybk()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getSysName() == null) ? 0 : getSysName().hashCode());
        result = prime * result + ((getSysCode() == null) ? 0 : getSysCode().hashCode());
        result = prime * result + ((getGdh() == null) ? 0 : getGdh().hashCode());
        result = prime * result + ((getDjcllsh() == null) ? 0 : getDjcllsh().hashCode());
        result = prime * result + ((getJcbh() == null) ? 0 : getJcbh().hashCode());
        result = prime * result + ((getDjrq() == null) ? 0 : getDjrq().hashCode());
        result = prime * result + ((getTslybm() == null) ? 0 : getTslybm().hashCode());
        result = prime * result + ((getTsly() == null) ? 0 : getTsly().hashCode());
        result = prime * result + ((getTsrxm() == null) ? 0 : getTsrxm().hashCode());
        result = prime * result + ((getTsrdw() == null) ? 0 : getTsrdw().hashCode());
        result = prime * result + ((getTsrdz() == null) ? 0 : getTsrdz().hashCode());
        result = prime * result + ((getTsrdh() == null) ? 0 : getTsrdh().hashCode());
        result = prime * result + ((getYzbm() == null) ? 0 : getYzbm().hashCode());
        result = prime * result + ((getTssj() == null) ? 0 : getTssj().hashCode());
        result = prime * result + ((getQxdz() == null) ? 0 : getQxdz().hashCode());
        result = prime * result + ((getGs() == null) ? 0 : getGs().hashCode());
        result = prime * result + ((getGslhh() == null) ? 0 : getGslhh().hashCode());
        result = prime * result + ((getGsssqx() == null) ? 0 : getGsssqx().hashCode());
        result = prime * result + ((getCh() == null) ? 0 : getCh().hashCode());
        result = prime * result + ((getWzxw() == null) ? 0 : getWzxw().hashCode());
        result = prime * result + ((getClyj() == null) ? 0 : getClyj().hashCode());
        result = prime * result + ((getClyjxx() == null) ? 0 : getClyjxx().hashCode());
        result = prime * result + ((getFsdwlx() == null) ? 0 : getFsdwlx().hashCode());
        result = prime * result + ((getFsdwxq() == null) ? 0 : getFsdwxq().hashCode());
        result = prime * result + ((getSjr() == null) ? 0 : getSjr().hashCode());
        result = prime * result + ((getSjrq() == null) ? 0 : getSjrq().hashCode());
        result = prime * result + ((getCljg() == null) ? 0 : getCljg().hashCode());
        result = prime * result + ((getJbr() == null) ? 0 : getJbr().hashCode());
        result = prime * result + ((getClsj() == null) ? 0 : getClsj().hashCode());
        result = prime * result + ((getZtbm() == null) ? 0 : getZtbm().hashCode());
        result = prime * result + ((getZt() == null) ? 0 : getZt().hashCode());
        result = prime * result + ((getZcfztbm() == null) ? 0 : getZcfztbm().hashCode());
        result = prime * result + ((getZcfzt() == null) ? 0 : getZcfzt().hashCode());
        result = prime * result + ((getDjbm() == null) ? 0 : getDjbm().hashCode());
        result = prime * result + ((getDjsj() == null) ? 0 : getDjsj().hashCode());
        result = prime * result + ((getDjr() == null) ? 0 : getDjr().hashCode());
        result = prime * result + ((getCzrybh() == null) ? 0 : getCzrybh().hashCode());
        result = prime * result + ((getCzsj() == null) ? 0 : getCzsj().hashCode());
        result = prime * result + ((getSfsc() == null) ? 0 : getSfsc().hashCode());
        result = prime * result + ((getScdd() == null) ? 0 : getScdd().hashCode());
        result = prime * result + ((getScqx() == null) ? 0 : getScqx().hashCode());
        result = prime * result + ((getXcdd() == null) ? 0 : getXcdd().hashCode());
        result = prime * result + ((getXcqx() == null) ? 0 : getXcqx().hashCode());
        result = prime * result + ((getAjlb() == null) ? 0 : getAjlb().hashCode());
        result = prime * result + ((getHylbbm() == null) ? 0 : getHylbbm().hashCode());
        result = prime * result + ((getHylb() == null) ? 0 : getHylb().hashCode());
        result = prime * result + ((getTsbs() == null) ? 0 : getTsbs().hashCode());
        result = prime * result + ((getSjfssj() == null) ? 0 : getSjfssj().hashCode());
        result = prime * result + ((getScsj() == null) ? 0 : getScsj().hashCode());
        result = prime * result + ((getDwbh() == null) ? 0 : getDwbh().hashCode());
        result = prime * result + ((getDwmc() == null) ? 0 : getDwmc().hashCode());
        result = prime * result + ((getClzbs() == null) ? 0 : getClzbs().hashCode());
        result = prime * result + ((getSflxtsr() == null) ? 0 : getSflxtsr().hashCode());
        result = prime * result + ((getSfjj() == null) ? 0 : getSfjj().hashCode());
        result = prime * result + ((getSfmy() == null) ? 0 : getSfmy().hashCode());
        result = prime * result + ((getAssessMarkStatus() == null) ? 0 : getAssessMarkStatus().hashCode());
        result = prime * result + ((getCancelAssessReason() == null) ? 0 : getCancelAssessReason().hashCode());
        result = prime * result + ((getZdid() == null) ? 0 : getZdid().hashCode());
        result = prime * result + ((getZdmc() == null) ? 0 : getZdmc().hashCode());
        result = prime * result + ((getSsqy() == null) ? 0 : getSsqy().hashCode());
        result = prime * result + ((getTslb() == null) ? 0 : getTslb().hashCode());
        result = prime * result + ((getTslbbm() == null) ? 0 : getTslbbm().hashCode());
        result = prime * result + ((getCreateTime() == null) ? 0 : getCreateTime().hashCode());
        result = prime * result + ((getContent() == null) ? 0 : getContent().hashCode());
        result = prime * result + ((getSszdqy() == null) ? 0 : getSszdqy().hashCode());
        result = prime * result + ((getHybkbm() == null) ? 0 : getHybkbm().hashCode());
        result = prime * result + ((getHybk() == null) ? 0 : getHybk().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", sysName=").append(sysName);
        sb.append(", sysCode=").append(sysCode);
        sb.append(", gdh=").append(gdh);
        sb.append(", djcllsh=").append(djcllsh);
        sb.append(", jcbh=").append(jcbh);
        sb.append(", djrq=").append(djrq);
        sb.append(", tslybm=").append(tslybm);
        sb.append(", tsly=").append(tsly);
        sb.append(", tsrxm=").append(tsrxm);
        sb.append(", tsrdw=").append(tsrdw);
        sb.append(", tsrdz=").append(tsrdz);
        sb.append(", tsrdh=").append(tsrdh);
        sb.append(", yzbm=").append(yzbm);
        sb.append(", tssj=").append(tssj);
        sb.append(", qxdz=").append(qxdz);
        sb.append(", gs=").append(gs);
        sb.append(", gslhh=").append(gslhh);
        sb.append(", gsssqx=").append(gsssqx);
        sb.append(", ch=").append(ch);
        sb.append(", wzxw=").append(wzxw);
        sb.append(", clyj=").append(clyj);
        sb.append(", clyjxx=").append(clyjxx);
        sb.append(", fsdwlx=").append(fsdwlx);
        sb.append(", fsdwxq=").append(fsdwxq);
        sb.append(", sjr=").append(sjr);
        sb.append(", sjrq=").append(sjrq);
        sb.append(", cljg=").append(cljg);
        sb.append(", jbr=").append(jbr);
        sb.append(", clsj=").append(clsj);
        sb.append(", ztbm=").append(ztbm);
        sb.append(", zt=").append(zt);
        sb.append(", zcfztbm=").append(zcfztbm);
        sb.append(", zcfzt=").append(zcfzt);
        sb.append(", djbm=").append(djbm);
        sb.append(", djsj=").append(djsj);
        sb.append(", djr=").append(djr);
        sb.append(", czrybh=").append(czrybh);
        sb.append(", czsj=").append(czsj);
        sb.append(", sfsc=").append(sfsc);
        sb.append(", scdd=").append(scdd);
        sb.append(", scqx=").append(scqx);
        sb.append(", xcdd=").append(xcdd);
        sb.append(", xcqx=").append(xcqx);
        sb.append(", ajlb=").append(ajlb);
        sb.append(", hylbbm=").append(hylbbm);
        sb.append(", hylb=").append(hylb);
        sb.append(", tsbs=").append(tsbs);
        sb.append(", sjfssj=").append(sjfssj);
        sb.append(", scsj=").append(scsj);
        sb.append(", dwbh=").append(dwbh);
        sb.append(", dwmc=").append(dwmc);
        sb.append(", clzbs=").append(clzbs);
        sb.append(", sflxtsr=").append(sflxtsr);
        sb.append(", sfjj=").append(sfjj);
        sb.append(", sfmy=").append(sfmy);
        sb.append(", assessMarkStatus=").append(assessMarkStatus);
        sb.append(", cancelAssessReason=").append(cancelAssessReason);
        sb.append(", zdid=").append(zdid);
        sb.append(", zdmc=").append(zdmc);
        sb.append(", ssqy=").append(ssqy);
        sb.append(", tslb=").append(tslb);
        sb.append(", tslbbm=").append(tslbbm);
        sb.append(", createTime=").append(createTime);
        sb.append(", content=").append(content);
        sb.append(", sszdqy=").append(sszdqy);
        sb.append(", hybkbm=").append(hybkbm);
        sb.append(", hybk=").append(hybk);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}