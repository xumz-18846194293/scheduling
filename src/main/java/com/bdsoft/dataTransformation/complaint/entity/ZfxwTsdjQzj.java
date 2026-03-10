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
@TableName(value ="ZFXW_TSDJ")
@Data
public class ZfxwTsdjQzj implements Serializable {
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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}