package com.bdsoft.bigScreenExtract.sjzy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 大屏-数据资源-年指标表
 * @TableName DP_SJZY_NZBB
 */
@TableName(value ="DP_SJZY_NZBB")
@Data
public class DpSjzyNzbb implements Serializable {
    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 数据汇聚数据源数目
     */
    private Integer sjhjsjysm;

    /**
     * 数据汇聚数据总量
     */
    private Integer sjhjsjzl;

    /**
     * 信息资源数据资源数目
     */
    private Integer xxzysjzysm;

    /**
     * 信息资源数据项数目
     */
    private Integer xxzysjxsm;

    /**
     * 数据共享系统数目
     */
    private Integer sjgxxtsm;

    /**
     * 数据共享数据项数目
     */
    private Integer sjgxsjxsm;

    /**
     * 数据共享总量
     */
    private Integer sjgxzl;

    /**
     * 内部系统系统数量
     */
    private Integer nbxtxtsl;

    /**
     * 内部系统数据源数量
     */
    private Integer nbxtsjysl;

    /**
     * 内部系统数据条数
     */
    private Integer nbxtsjts;

    /**
     * 外部系统系统数量
     */
    private Integer wbxtxtsl;


    /**
     * 外部系统数据源数量
     */
    private Integer wbxtsjysl;

    /**
     * 外部系统数据条数
     */
    private Integer wbxtsjts;

    /**
     * 市大数据平台数据项
     */
    private Integer sdsjptsjx;

    /**
     * 市大数据平台数据条数
     */
    private Integer sdsjptsjts;

    /**
     * 市司法局数据项
     */
    private Integer ssfjsjx;

    /**
     * 市司法局数据条数
     */
    private Integer ssfjsjts;

    /**
     * 双公示平台数据项
     */
    private Integer sgsptsjx;

    /**
     * 双公示平台数据条数
     */
    private Integer sgsptsjts;

    /**
     * 交委信息公示数据项
     */
    private Integer jwxxgssjx;

    /**
     * 交委信息公示数据条数
     */
    private Integer jwxxgssjts;

    /**
     * 数据汇聚数据总量较昨日增量
     */
    private Integer sjhjsjzljzrzl;

    /**
     * 数据共享总量较昨日增量
     */
    private Integer sjgxzljzrzl;

    /**
     * 内部系统数据条数较昨日增量
     */
    private Integer nbxtsjtsjzrzl;

    /**
     * 外部系统数据条数较昨日增量
     */
    private Integer wbxtsjtsjzrzl;

    /**
     * 市大数据平台数据条数较昨日增量
     */
    private Integer sdsjptsjtsjzrzl;

    /**
     * 市司法局数据条数较昨日增量
     */
    private Integer ssfjsjtsjzrzl;

    /**
     * 双公示平台数据条数较昨日增量
     */
    private Integer sgsptsjtsjzrzl;

    /**
     * 交委信息公示数据条数较昨日增量
     */
    private Integer jwxxgssjtsjzrzl;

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
     * 内部系统
     */
    private String nbxt;

    /**
     * 外部系统
     */
    private String wbxt;

    /**
     * 支撑数据库
     */
    private String zcsjk;

    /**
     * 分析指标库
     */
    private String fxzbk;

    /**
     * 分析主题库
     */
    private String fxztk;

    /**
     * 对外共享库
     */
    private String dwgxk;

    /**
     * 对内共享库
     */
    private String dngxk;

    /**
     * 基础数据库
     */
    private String jcsjk;

    /**
     * 业务数据库
     */
    private String ywsjk;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}