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
 * 执法人员信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFRY_JBXX")
public class ZfryJbxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableId("YHID")
    private Integer yhid;

    /**
     * 用户名/登录名
     */
    @TableField("YHM")
    private String yhm;

    /**
     * 昵称
     */
    @TableField("NC")
    private String nc;

    /**
     * 手机号
     */
    @TableField("SJH")
    private String sjh;

    /**
     * 登录口令
     */
    @TableField("DLKL")
    private String dlkl;

    /**
     * 所属机构ID
     */
    @TableField("SSJGID")
    private Integer ssjgid;

    /**
     * 职务岗位ID
     */
    @TableField("ZWGWID")
    private Integer zwgwid;

    /**
     * 启用状态0禁用1启用
     */
    @TableField("QYZT")
    private Integer qyzt;

    /**
     * 头像
     */
    @TableField("TX")
    private String tx;

    /**
     * 执法证号/督查证号
     */
    @TableField("ZFZH")
    private String zfzh;

    /**
     * 人员类型(0执法人员1督察员)
     */
    @TableField("RYLX")
    private Integer rylx;

    /**
     * 岗位级别
     */
    @TableField("GWJB")
    private Integer gwjb;

    /**
     * 招聘批次
     */
    @TableField("ZPPC")
    private String zppc;

    /**
     * 中文姓名
     */
    @TableField("ZWXM")
    private String zwxm;

    /**
     * 性别
     */
    @TableField("XB")
    private String xb;

    /**
     * 身份证
     */
    @TableField("SFZ")
    private String sfz;

    /**
     * 身份证正面
     */
    @TableField("SFZZM")
    private String sfzzm;

    /**
     * 身份证背面
     */
    @TableField("SFZBM")
    private String sfzbm;

    /**
     * 身份证有效期
     */
    @TableField("SFZYXQ")
    private String sfzyxq;

    /**
     * 出生日期
     */
    @TableField("CSRQ")
    private String csrq;

    /**
     * 婚姻状况
     */
    @TableField("HYZK")
    private String hyzk;

    /**
     * 名族
     */
    @TableField("MZ")
    private String mz;

    /**
     * 政治面貌
     */
    @TableField("ZZMM")
    private String zzmm;

    /**
     * 执法门类
     */
    @TableField("ZFML")
    private String zfml;

    /**
     * 入党日期
     */
    @TableField("RDRQ")
    private String rdrq;

    /**
     * 参加工作日期
     */
    @TableField("CJGZRQ")
    private String cjgzrq;

    /**
     * 从事执法日期
     */
    @TableField("CSZFRQ")
    private String cszfrq;

    /**
     * 工龄（月）
     */
    @TableField("GL")
    private String gl;

    /**
     * 是否退伍军人（0否1是）
     */
    @TableField("SFTW")
    private Integer sftw;

    /**
     * 职称
     */
    @TableField("ZC")
    private String zc;

    /**
     * 入职前单位
     */
    @TableField("RZQDW")
    private String rzqdw;

    /**
     * 入职前职务
     */
    @TableField("RZQZW")
    private String rzqzw;

    /**
     * 入职前社保缴纳月份
     */
    @TableField("RZQSBJNYF")
    private String rzqsbjnyf;

    /**
     * 户口
     */
    @TableField("HK")
    private String hk;

    /**
     * 户籍地
     */
    @TableField("HJD")
    private String hjd;

    /**
     * 籍贯
     */
    @TableField("JG")
    private String jg;

    /**
     * 存档编号
     */
    @TableField("CDBH")
    private String cdbh;

    /**
     * 最高学历
     */
    @TableField("ZGXL")
    private String zgxl;

    /**
     * 受委托组织
     */
    @TableField("SWTZZ")
    private String swtzz;

    /**
     * 执法区域
     */
    @TableField("ZFQY")
    private String zfqy;

    /**
     * 特长兴趣
     */
    @TableField("TCXQ")
    private String tcxq;

    /**
     * 办公座机
     */
    @TableField("BGZJ")
    private String bgzj;

    /**
     * 邮箱地址
     */
    @TableField("YXDZ")
    private String yxdz;

    /**
     * 微信号
     */
    @TableField("WXH")
    private String wxh;

    /**
     * 住址
     */
    @TableField("ZZ")
    private String zz;

    /**
     * 工资卡
     */
    @TableField("GZK")
    private String gzk;

    /**
     * 手台呼号
     */
    @TableField("STHH")
    private String sthh;

    /**
     * 疫苗注射日期(yyyy-MM-dd)
     */
    @TableField("YMZSRQ")
    private String ymzsrq;

    /**
     * 疫苗第几针
     */
    @TableField("YMDJZ")
    private String ymdjz;

    /**
     * 核酸检测日期(yyyy-MM-dd)
     */
    @TableField("HSJCRQ")
    private String hsjcrq;

    /**
     * 核酸检测结果(阳性/阴性)
     */
    @TableField("HSJCJG")
    private String hsjcjg;

    /**
     * 入职日期
     */
    @TableField("RZRQ")
    private String rzrq;

    /**
     * 转正日期
     */
    @TableField("ZZRQ")
    private String zzrq;

    /**
     * 停职日期
     */
    @TableField("TZRQ")
    private String tzrq;

    /**
     * 离职日期
     */
    @TableField("LZRQ")
    private String lzrq;

    /**
     * 合同截止日期
     */
    @TableField("HTJZRQ")
    private String htjzrq;

    /**
     * 退休日期
     */
    @TableField("TXRQ")
    private String txrq;

    /**
     * 人员状态
     */
    @TableField("RYZT")
    private String ryzt;

    /**
     * 审核状态(0待审1通过2驳回)
     */
    @TableField("SHZT")
    private Integer shzt;

    /**
     * 签名
     */
    @TableField("QM")
    private String qm;

    /**
     * 审核人ID
     */
    @TableField("SHRID")
    private Integer shrid;

    /**
     * 审核日期
     */
    @TableField("SHRQ")
    private Date shrq;

    /**
     * 创建人ID
     */
    @TableField("CJRID")
    private Integer cjrid;

    /**
     * 创建时间
     */
    @TableField("CJSJ")
    private Date cjsj;

    /**
     * 更新时间
     */
    @TableField("GXJS")
    private Date gxjs;

    private Integer departmentManager;

    private Integer equipmentManager;

    private String mgrPath;

    private String parentPath;

    /**
     * 账户类型：0-普通账户，1-临时账户
     */
    @TableField("ZHLX")
    private Integer zhlx;

    private String originPassword;

    /**
     * 密码更新时间
     */
    @TableField("MMGXSJ")
    private Date mmgxsj;

    /**
     * 紧急联系人
     */
    @TableField("JJLXR")
    private String jjlxr;

    /**
     * 紧急联系人与本人关系
     */
    @TableField("JJLXRYBRGX")
    private String jjlxrybrgx;

    /**
     * 紧急联系人电话
     */
    @TableField("JJLXRDH")
    private String jjlxrdh;

//    /**
//     * 支队ID
//     */
//    @TableField("ZDID")
//    private Integer zdid;


}
