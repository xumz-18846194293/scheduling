package com.bdsoft.dataTransformation.inspect.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCJBXX")
public class ZfjcJcjbxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("ID")
    private String ID;

    /**
     * 系统名称
     */
    @TableField("SYS_NAME")
    private String SYS_NAME;

    /**
     * 系统code
     */
    @TableField("SYS_CODE")
    private String SYS_CODE;

    /**
     * 检查单号
     */
    @TableField("JCDH")
    private String JCDH;

    /**
     * 检查单名称
     */
    @TableField("JCDMC")
    private String JCDMC;

    /**
     * 行政执法部门
     */
    @TableField("XZZFBM")
    private String XZZFBM;

    /**
     * 行政执法主体
     */
    @TableField("XZZFZT")
    private String XZZFZT;

    /**
     * 行政检查单模板编号
     */
    @TableField("XZJCDMBBH")
    private String XZJCDMBBH;

    /**
     * 行政检查对象类型
     */
    @TableField("XZJCDXLX")
    private String XZJCDXLX;

    /**
     * 检查类别
     */
    @TableField("JCLB")
    private String JCLB;

    /**
     * 检查方式
     */
    @TableField("JCFS")
    private String JCFS;

    /**
     * 双随机任务号
     */
    @TableField("SSJSWH")
    private String SSJSWH;

    /**
     * 双随机子任务号
     */
    @TableField("SSJZRWH")
    private String SSJZRWH;

    /**
     * 检查日期
     */
    @TableField("JCRQ")
    private String JCRQ;

    /**
     * 检查开始时间
     */
    @TableField("JCKSSJ")
    private String JCKSSJ;

    /**
     * 检查结束时间
     */
    @TableField("JCJSSJ")
    private String JCJSSJ;

    /**
     * 检查地点
     */
    @TableField("JCDD")
    private String JCDD;

    /**
     * 记录人
     */
    @TableField("JLR")
    private String JLR;

    /**
     * 执法人员的签名
     */
    @TableField("ZFRYQM")
    private String ZFRYQM;

    /**
     * 被检查人签名
     */
    @TableField("BJCRQM")
    private String BJCRQM;

    /**
     * 案件创建时间
     */
    @TableField("CJSJ")
    private String CJSJ;

    /**
     * 案件修改时间
     */
    @TableField("XGSJ")
    private String XGSJ;

    /**
     * 创建人员
     */
    @TableField("CJRY")
    private String CJRY;

    /**
     * 修改人员
     */
    @TableField("XGRJ")
    private String XGRJ;

    /**
     * 数据同步时间
     */
    @TableField("CREATE_TIME")
    private Date CREATE_TIME;

    /**
     * 检查案件ID
     */
    @TableId("CASE_ID")
    private String CASE_ID;

    /**
     * 检查单模板ID
     */
    @TableField("LISTID")
    private String LISTID;

    /**
     * 所属行业编码
     */
    @TableField("HYBM")
    private String HYBM;

    /**
     * 所属行业
     */
    @TableField("HY")
    private String HY;

    /**
     * 检查形式
     */
    @TableField("JCXS")
    private String JCXS;

    /**
     * 所属支队ID
     */
    @TableField("ZDID")
    private String ZDID;

    /**
     * 所属支队名称
     */
    @TableField("ZDMC")
    private String ZDMC;

    /**
     * 检查类型
     */
    @TableField("JCLX")
    private String JCLX;

    /**
     * 行政检查结果
     */
    @TableField("XZJCJG")
    private String XZJCJG;

    /**
     * 检查类型名称
     */
    @TableField("JCLXMC")
    private String JCLXMC;

    /**
     * 行政检查结果名称
     */
    @TableField("XZJCJGMC")
    private String XZJCJGMC;

    /**
     * 是否疫情执法检查
     */
    @TableField("YQZFJC")
    private String YQZFJC;

    /**
     * 是否疫情执法检查名称
     */
    @TableField("YQZFJCMC")
    private String YQZFJCMC;

    /**
     * 上传司法局结果
     */
    @TableField("SCSFJJG")
    private String SCSFJJG;

    /**
     * 大队ID
     */
    @TableField("DDID")
    private String DDID;

    /**
     * 大队名称
     */
    @TableField("DDMC")
    private String DDMC;

    /**
     * 分队ID
     */
    @TableField("FDID")
    private String FDID;

    /**
     * 分队名称
     */
    @TableField("FDMC")
    private String FDMC;

    /**
     * 行业版块
     */
    @TableField("HYBK")
    private String HYBK;

    /**
     * 行业板块编码
     */
    @TableField("HYBKBM")
    private String HYBKBM;

    /**
     * 是否处罚
     */
    @TableField("SFCF")
    private String SFCF;

    /**
     * 是否处罚名称
     */
    @TableField("SFCFMC")
    private String SFCFMC;

    /**
     * 所属区域
     */
    @TableField("SSQY")
    private String SSQY;

    /**
     * 所属重点区域
     */
    @TableField("SSZDQY")
    private String SSZDQY;

    /**
     * 责令整改类型
     */
    @TableField("ZLZGLX")
    private String ZLZGLX;

    /**
     * 责令整改类型
     */
    @TableField("ZLZGLXMC")
    private String ZLZGLXMC;

    /**
     * 行政检查内容检查结果不符合标准的现场整改情况
     */
    @TableField("ZLZGJG")
    private String ZLZGJG;

    /**
     * 行政检查内容检查结果不符合标准的现场整改情况
     */
    @TableField("ZLZGJGMC")
    private String ZLZGJGMC;

    /**
     * 限期责令整改复查结果
     */
    @TableField("ZGFCJG")
    private String ZGFCJG;

    /**
     * 限期责令整改复查结果
     */
    @TableField("ZGFCJGMC")
    private String ZGFCJGMC;

    /**
     * 执法人员信息
     */
    @TableField("ZFRY_INFO")
    private String ZFRY_INFO;

    /**
     * 检查对象名称
     */
    @TableField("JCDXMC")
    private String JCDXMC;

    /**
     * 组名称
     */
    @TableField("ZMC")
    private String ZMC;

    /**
     * 新组名称
     */
    @TableField("NEW_ZMC")
    private String NEW_ZMC;

    /**
     * 所属机构路径
     */
    @TableField("DEPT_PATH")
    private String DEPT_PATH;

    /**
     * 车辆牌号
     */
    @TableField("CLPH")
    private String CLPH;

    /**
     * 转换后的所属行业编码
     */
    @TableField("FIT_HY")
    private String FIT_HY;

    /**
     * 转换后的所属行业
     */
    @TableField("FIT_HYBM")
    private String FIT_HYBM;

    /**
     * 新系统督察组ID
     */
    @TableField("ZID")
    private String ZID;

    @TableField("WAREHOUSING_TIME")
    private Date WAREHOUSING_TIME;

    @TableField("JCZGJG")
    private String JCZGJG;

    @TableField("JCZGFQRQ")
    private Date JCZGFQRQ;

    @TableField("JCZGNR")
    private String JCZGNR;

    @TableField("JCZGFHRQ")
    private Date JCZGFHRQ;

    @TableField("JCZGSM")
    private String JCZGSM;

    @TableField("QTLXBM")
    private String QTLXBM;

    @TableField("SPECIAL_TYPE_CODE")
    private String SPECIAL_TYPE_CODE;

    /**是否上传企安安
     * 0否1是
     * */
    @TableField("IS_QAA")
    private String isQaa;


    /**是否应当上传企安安
     * 0否1是
     * */
    @TableField("IS_SHOULD_QAA")
    private String isShouldQaa;

    /**
     * 是否上传市场监管局
     */
    @TableField("SCSCJGJJG")
    private String scscjgjjg;

}
