package com.bdsoft.caseShare.entity.sgs;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author shiwei
 * @description 双公示案件信息表
 * @TableName PUNISH_CASE_INFO_EX
 */
@TableName(value ="T_XY_RECORDS_PUNISH_SJTW")
@Data
public class TXyRecordsPunishSjtw implements Serializable {
    /**
     * 主键,案件ID
     */
    @TableId
    private String id;
    /**
     * 行政相对人名称
     */
    private String cfXdrMc;
    /**
     * 行政相对人类别
     */
    private String cfXdrLb;
    /**
     * 行政相对人代码_1(统一社会信用代码)
     */
    private String cfXdrShxym;
    /**
     * 行政相对人代码_2 (工商注册号)
     */
    private String cfXdrGszc;
    /**
     * 行政相对人代码_3(组织机构代码)
     */
    private String cfXdrZzjg;
    /**
     * 行政相对人代码_4(税务登记号)
     */
    private String cfXdrSwdj;
    /**
     * 法定代表人
     */
    private String cfFrdb;
    /**
     * 行政处罚决定书文号
     */
    private String cfWsh;
    /**
     * 处罚决定日期
     */
    private Date cfJdrq;
    /**
     * 处罚机关
     */
    private String cfCfjg;
    /**
     * 备注
     */
    private String bz;
    /**
     * 证件号码
     */
    private String cfXdrZjhm;
    /**
     * 违法行为类型
     */
    private String cfWfxw;
    /**
     * 行政相对人代码_5(事业单位证书号)
     */
    private String cfXdrSydw;
    /**
     * 行政相对人代码_6(社会组织登记证号)
     */
    private String cfXdrShzz;
    /**
     * 法定代表人证件类型
     */
    private String cfFrZjlx;
    /**
     * 法定代表人证件号码
     */
    private String cfFrZjhm;
    /**
     * 证件类型
     */
    private String cfXdrZjlx;
    /**
     * 处罚类别
     */
    private String cfCflb;
    /**
     * 处罚金额(万元)
     */
    private BigDecimal cfNrFk;
    /**
     * 没收违法所得、没收非法财物的金额（万元）
     */
    private BigDecimal cfNrWfff;
    /**
     * 暂扣或吊销证照名称及编号
     */
    private String cfNrZkdx;
    /**
     * 处罚有效期
     */
    private Date cfYxq;
    /**
     * 公示截止期
     */
    private Date cfGsjzq;
    /**
     * 处罚机关统一社会信用代码
     */
    private String cfCfjgdm;
    /**
     * 数据来源单位
     */
    private String cfSjly;
    /**
     * 数据来源单位统一社会信用代码
     */
    private String cfSjlydm;
    /**
     * 数据入库时间
     */
    private Date createTime;
    /**
     * 数据修改时间
     */
    private Date updateTime;
    /**
     * 删除标记;0：有效，1：删除
     */
    private String isDel;
    /**
     * 主体类型:0：法人，1：自然人
     */
    private String dataFlag;
    /**
     * 操作备注
     */
    private String optMemo;
    /**
     * 违法事实
     */
    private String cfSy;
    /**
     * 处罚依据
     */
    private String cfYj;
    /**
     * 处罚内容
     */
    private String cfNr;
    /**
     * 违法行为分类
     */
    private String cfWfxwfl;
    /**
     * 处罚公示期限
     */
    private String cfCfgsqx;
    /**
     * 可申请缩短公示期
     */
    private String cfKsqsdgsq;
    /**
     * 校验码
     */
    private String cfJym;
    /**
     * 上传标志（0：代表需要上传的数据，1：代表已经上传的数据）
     */
    private String isFlag;
    /**
     * 数据上报时间
     */
    private Date upTime;
}