package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法行为_处罚决定信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFXW_CFJDXX")
public class ZfxwCfjdxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 系统名称
     */
    @TableField("SYS_NAME")
    private String sysName;

    /**
     * 系统code
     */
    @TableField("SYS_CODE")
    private String sysCode;

    /**
     * 案件信息ID
     */
    @TableField("AJID")
    private String ajid;

    /**
     * 是否涉刑案件
     */
    @TableField("SFXXAJ")
    private String sfxxaj;

    /**
     * 是否重大案件
     */
    @TableField("SFZDAJ")
    private String sfzdaj;

    /**
     * 是否法制审核
     */
    @TableField("SFFZSH")
    private String sffzsh;

    /**
     * 法制审核日期
     */
    @TableField("FZSHRQ")
    private String fzshrq;

    /**
     * 法制审核意见
     */
    @TableField("FZSHYJ")
    private String fzshyj;

    /**
     * 是否集体讨论
     */
    @TableField("SFJTTL")
    private String sfjttl;

    /**
     * 集体讨论日期
     */
    @TableField("JTTLRQ")
    private String jttlrq;

    /**
     * 集体讨论内容
     */
    @TableField("JTTLNR")
    private String jttlnr;

    /**
     * 集体讨论结论
     */
    @TableField("JTTLJL")
    private String jttljl;

    /**
     * 违法事实
     */
    @TableField("WFSS")
    private String wfss;

    /**
     * 违法依据编码
     */
    @TableField("WFYJBM")
    private String wfyjbm;

    /**
     * 违法依据
     */
    @TableField("WFYJ")
    private String wfyj;

    /**
     * 处罚依据编码
     */
    @TableField("CFYJBM")
    private String cfyjbm;

    /**
     * 处罚依据
     */
    @TableField("CFYJ")
    private String cfyj;

    /**
     * 决定类别
     */
    @TableField("JDLX")
    private String jdlx;

    /**
     * 处罚决定种类（警告、通报批评、罚款、没收违法所得、没收非法财物、暂扣许可证件、降低资质登记、吊销许可证、限制开展生产经营活动、责令停产停业、责令关闭、限制从业、行政拘留、其他）
     */
    @TableField("CFJDZL")
    private String cfjdzl;

    /**
     * 处罚内容（包括罚款金额、没收违法所得、没收非法财物、暂扣许可证或执照时间和行政拘留时间等内容）
     */
    @TableField("CFNR")
    private String cfnr;

    /**
     * 决定日期
     */
    @TableField("JDRQ")
    private String jdrq;

    /**
     * 决定书文号
     */
    @TableField("JDSWH")
    private String jdswh;

    /**
     * 决定书
     */
    @TableField("JDS")
    private String jds;

    /**
     * 送达日期
     */
    @TableField("SDRQ")
    private String sdrq;

    /**
     * 送达方式
     */
    @TableField("SDFS")
    private String sdfs;

    /**
     * 送达回证
     */
    @TableField("SDHZ")
    private String sdhz;

    /**
     * 文件存储路径
     */
    @TableField("WJCCLJ")
    private String wjcclj;

    /**
     * 发现时间（处罚时间）
     */
    @TableField("FXSJ")
    private String fxsj;

    /**
     * 案发位置
     */
    @TableField("AFWZ")
    private String afwz;

    /**
     * 违法行为
     */
    @TableField("WFXW")
    private String wfxw;

    /**
     * 违法情形【是否是违章情形】
     */
    @TableField("WFQX")
    private String wfqx;

    /**
     * 违法行为编码
     */
    @TableField("WFXWBM")
    private String wfxwbm;

    /**
     * 违法情形编码
     */
    @TableField("WFQXBM")
    private String wfqxbm;

    /**
     * 处罚方式
     */
    @TableField("CFFS")
    private String cffs;

    /**
     * 处罚金额
     */
    @TableField("CFJE")
    private String cfje;

    /**
     * 缴款核对方式
     */
    @TableField("JKHDFS")
    private String jkhdfs;

    /**
     * 缴款核对时间
     */
    @TableField("JKHDSJ")
    private String jkhdsj;

    /**
     * 缴款信息发送时间
     */
    @TableField("JKXXFSSJ")
    private String jkxxfssj;

    /**
     * 二次核对时间
     */
    @TableField("ECHDSJ")
    private String echdsj;

    /**
     * 非税发送时间
     */
    @TableField("FSFSSJ")
    private String fsfssj;

    /**
     * 银行到账时间
     */
    @TableField("YHDZSJ")
    private String yhdzsj;

    /**
     * 处罚决定时间
     */
    @TableField("CFJDSJ")
    private String cfjdsj;

    /**
     * 是否处罚决定
     */
    @TableField("SFCFJD")
    private String sfcfjd;

    /**
     * 是否缴款核对
     */
    @TableField("SFJKHD")
    private String sfjkhd;

    /**
     * 案件创建时间
     */
    @TableField("CJSJ")
    private String cjsj;

    /**
     * 案件修改时间
     */
    @TableField("XGSJ")
    private String xgsj;

    /**
     * 创建人员
     */
    @TableField("CJRY")
    private String cjry;

    /**
     * 修改人员
     */
    @TableField("XGRJ")
    private String xgrj;

    /**
     * 数据同步时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;


}
