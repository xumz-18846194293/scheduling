package com.bdsoft.laxxGpsZh.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 执法行为_立案信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-10-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFXW_LAXX")
public class ZfxwLaxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("AJID")
    private String ajid;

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
     * 案件编号
     */
    @TableField("AJBH")
    private String ajbh;

    /**
     * 案件来源编号
     */
    @TableField("AJLYBH")
    private String ajlybh;

    /**
     * 案件来源
     */
    @TableField("AJLY")
    private String ajly;

    /**
     * 案件类型编码
     */
    @TableField("AJLXBM")
    private String ajlxbm;

    /**
     * 案件类型
     */
    @TableField("AJLX")
    private String ajlx;

    /**
     * 投诉单号
     */
    @TableField("TSDH")
    private String tsdh;

    /**
     * 投诉类型编码
     */
    @TableField("TSLXBM")
    private String tslxbm;

    /**
     * 交接单【财务明细表】
     */
    @TableField("JJDCWMXB")
    private String jjdcwmxb;

    /**
     * 当事人名称
     */
    @TableField("DSRMC")
    private String dsrmc;

    /**
     * 检查单号
     */
    @TableField("JCDH")
    private String jcdh;

    /**
     * 检查开始时间
     */
    @TableField("JCKSSJ")
    private String jckssj;

    /**
     * 检查结束时间
     */
    @TableField("JCKJSJ")
    private String jckjsj;

    /**
     * 检查省
     */
    @TableField("JCS_1")
    private String jcs1;

    /**
     * 检查市
     */
    @TableField("JCS_2")
    private String jcs2;

    /**
     * 检查区
     */
    @TableField("JCQ_3")
    private String jcq3;

    /**
     * 检查街道
     */
    @TableField("JCJD_4")
    private String jcjd4;

    /**
     * 具体地址
     */
    @TableField("JCJTDZ")
    private String jcjtdz;

    /**
     * 检查地点经度坐标经度
     */
    @TableField("JCDDJWZBJD")
    private String jcddjwzbjd;

    /**
     * 检查地点经度坐标纬度
     */
    @TableField("JCDDJWZBWD")
    private String jcddjwzbwd;

    /**
     * 最终检查结论
     */
    @TableField("ZZJCJL")
    private String zzjcjl;

    /**
     * 检查结果
     */
    @TableField("JCJG")
    private String jcjg;

    /**
     * 详细地址（执法地点）
     */
    @TableField("XXDZ_ZFDD")
    private String xxdzZfdd;

    /**
     * 行业编码（五大行业）
     */
    @TableField("HYBM")
    private String hybm;

    /**
     * 行业名称
     */
    @TableField("HYMC")
    private String hymc;

    /**
     * 行业类别编码
     */
    @TableField("HYLBBM")
    private String hylbbm;

    /**
     * 行业类别
     */
    @TableField("HYLB")
    private String hylb;

    /**
     * 案件程序类别
     */
    @TableField("AJCXLB")
    private String ajcxlb;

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
     * 违法行为编码
     */
    @TableField("WFXWBM")
    private String wfxwbm;

    /**
     * 违法情形【是否是违章情形】
     */
    @TableField("WFQX")
    private String wfqx;

    /**
     * 违法情形编码
     */
    @TableField("WFQXBM")
    private String wfqxbm;

    /**
     * 职权编号
     */
    @TableField("ZQBH")
    private String zqbh;

    /**
     * 职权名称
     */
    @TableField("ZQMC")
    private String zqmc;

    /**
     * 处罚方式
     */
    @TableField("CFFS")
    private String cffs;

    /**
     * 处罚方式编码
     */
    @TableField("CFFSBM")
    private String cffsbm;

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
     * 归档编号
     */
    @TableField("GDBH")
    private String gdbh;

    /**
     * 案件结果编码
     */
    @TableField("ANJGBH")
    private String anjgbh;

    /**
     * 案件结果(正常、不予立案、销案、处罚结案)
     */
    @TableField("ANJG")
    private String anjg;

    /**
     * 结案时间
     */
    @TableField("JASJ")
    private String jasj;

    /**
     * 处罚决定书时间
     */
    @TableField("CFJDSSJ")
    private String cfjdssj;

    /**
     * 车辆ID
     */
    @TableField("CLID")
    private String clid;

    /**
     * 放车时间（未明确）
     */
    @TableField("FCSJ")
    private String fcsj;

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
     * 案由
     */
    @TableField("AY")
    private String ay;

    /**
     * 支队ID
     */
    @TableField("ZDID")
    private String zdid;

    /**
     * 支队名称
     */
    @TableField("ZDMC")
    private String zdmc;

    /**
     * 大队ID
     */
    @TableField("DDID")
    private String ddid;

    /**
     * 大队名称
     */
    @TableField("DDMC")
    private String ddmc;

    /**
     * 分队ID
     */
    @TableField("FDID")
    private String fdid;

    /**
     * 分队名称
     */
    @TableField("FDMC")
    private String fdmc;

    /**
     * 执法机构编号
     */
    @TableField("ZFJGBH")
    private String zfjgbh;

    /**
     * 执法机构名称
     */
    @TableField("ZFJGMC")
    private String zfjgmc;

    /**
     * 执法机构地址
     */
    @TableField("ZFJGDZ")
    private String zfjgdz;

    /**
     * 执法机构电话
     */
    @TableField("ZFJGDH")
    private String zfjgdh;

    /**
     * 执法机构邮编
     */
    @TableField("ZFJGYB")
    private String zfjgyb;

    /**
     * 执法人员1ID
     */
    @TableField("ZFRY1ID")
    private String zfry1id;

    /**
     * 执法人员1名称
     */
    @TableField("ZFRY1MC")
    private String zfry1mc;

    /**
     * 执法人员2ID
     */
    @TableField("ZFRY2ID")
    private String zfry2id;

    /**
     * 执法人员2名称
     */
    @TableField("ZFRY2MC")
    private String zfry2mc;

    /**
     * 录机超时编码
     */
    @TableField("LJCSBM")
    private String ljcsbm;

    /**
     * 扣押超时编码
     */
    @TableField("KYCSBM")
    private String kycsbm;

    /**
     * 跨区执法编码
     */
    @TableField("KQZFBM")
    private String kqzfbm;

    /**
     * 自由裁量权编码
     */
    @TableField("ZYCLQBM")
    private String zyclqbm;

    /**
     * 听证编码
     */
    @TableField("TZBM")
    private String tzbm;

    /**
     * 听证（不需要听证、达到听证标准、要求听证）
     */
    @TableField("TZ")
    private String tz;

    /**
     * 是否集体讨论
     */
    @TableField("SFJTTL")
    private String sfjttl;

    /**
     * 案件移交编码【移送类文书】
     */
    @TableField("ANYJBM")
    private String anyjbm;

    /**
     * 案件移交
     */
    @TableField("AJYJ")
    private String ajyj;

    /**
     * 扣押内容编码
     */
    @TableField("KYNRBM")
    private String kynrbm;

    /**
     * 受委托组织名称
     */
    @TableField("SWTZZMC")
    private String swtzzmc;

    /**
     * 受委托组织编码
     */
    @TableField("SWTZZBH")
    private String swtzzbh;

    /**
     * 订单单号
     */
    @TableField("DDDH")
    private String dddh;

    /**
     * 出发地区县
     */
    @TableField("CFDQX")
    private String cfdqx;

    /**
     * 出发地街道
     */
    @TableField("CFDJD")
    private String cfdjd;

    /**
     * 目的地区县
     */
    @TableField("MDDQX")
    private String mddqx;

    /**
     * 目的地街道
     */
    @TableField("MDDJD")
    private String mddjd;

    /**
     * 执法部门
     */
    @TableField("ZFBM")
    private String zfbm;

    /**
     * 移送部门
     */
    @TableField("YSBM")
    private String ysbm;

    /**
     * 是否移送司法机关
     */
    @TableField("SFYSSFJG")
    private String sfyssfjg;

    /**
     * 移送、抄送司法机关时间
     */
    @TableField("YSCSSJJG")
    private String yscssjjg;

    /**
     * 案件移送书及相关材料
     */
    @TableField("ANYSWJXGCL")
    private String anyswjxgcl;

    /**
     * 星期
     */
    @TableField("XQ")
    private String xq;

    /**
     * 暂扣车辆地点
     */
    @TableField("ZKCLDD")
    private String zkcldd;

    /**
     * 暂扣车辆日期
     */
    @TableField("ZKCLRQ")
    private String zkclrq;

    /**
     * 暂扣车辆存放地点
     */
    @TableField("ZKCLCFDD")
    private String zkclcfdd;

    /**
     * 暂扣方式编码
     */
    @TableField("KYFSBM")
    private String kyfsbm;

    /**
     * 暂扣方式（扣押、查封、先登）
     */
    @TableField("KYFS")
    private String kyfs;

    /**
     * 是否有暂扣车辆
     */
    @TableField("SFYZKCL")
    private String sfyzkcl;

    /**
     * 是否有暂扣单
     */
    @TableField("SFYZKD")
    private String sfyzkd;

    /**
     * 扣押内容
     */
    @TableField("KYNR")
    private String kynr;

    /**
     * 扣押开始时间
     */
    @TableField("KYKSSJ")
    private String kykssj;

    /**
     * 第一次扣押结束时间
     */
    @TableField("DYCKYSJ")
    private String dyckysj;

    /**
     * 延长扣押开始时间
     */
    @TableField("YCKYKSSJ")
    private String yckykssj;

    /**
     * 延长扣押结束时间
     */
    @TableField("YCKYSJ")
    private String yckysj;

    /**
     * 实际结束时间
     */
    @TableField("SJJSSJ")
    private String sjjssj;

    /**
     * 存放状态
     */
    @TableField("CFZT")
    private String cfzt;

    /**
     * 检查情况
     */
    @TableField("JCQK")
    private String jcqk;

    /**
     * 违章事由
     */
    @TableField("WZSY")
    private String wzsy;

    /**
     * 违章行为
     */
    @TableField("WZXW")
    private String wzxw;

    /**
     * 违章人签字
     */
    @TableField("WZRQZ")
    private String wzrqz;

    /**
     * 违章状态(一般违章、严重违章)
     */
    @TableField("WZZT")
    private String wzzt;

    /**
     * 是否有询问笔录
     */
    @TableField("SFYXWBL")
    private String sfyxwbl;

    /**
     * 是否有先行登记物品
     */
    @TableField("SFYXXDJWP")
    private String sfyxxdjwp;

    /**
     * 是否有通知书
     */
    @TableField("SFYTZS")
    private String sfytzs;

    /**
     * 操作人员编号
     */
    @TableField("OPERATE_ID")
    private String operateId;

    /**
     * 操作时间
     */
    @TableField("OPERATE_DATE")
    private String operateDate;

    /**
     * 交管处出动人数
     */
    @TableField("JGCDRS")
    private String jgcdrs;

    /**
     * 公安出动人数
     */
    @TableField("GACDRS")
    private String gacdrs;

    /**
     * 工商出动人数
     */
    @TableField("GSCDRS")
    private String gscdrs;

    /**
     * 本队出动人数
     */
    @TableField("BDCDRS")
    private String bdcdrs;

    /**
     * 三轮
     */
    @TableField("SL")
    private String sl;

    /**
     * 其他
     */
    @TableField("QT")
    private String qt;

    /**
     * 中队编号
     */
    @TableField("ZDBH")
    private String zdbh;

    /**
     * 中队名称
     */
    @TableField("ZHONGDMC")
    private String zhongdmc;

    /**
     * 法人代表
     */
    @TableField("FRDB")
    private String frdb;

    /**
     * 表单编号
     */
    @TableField("BDBH")
    private String bdbh;

    /**
     * 车辆使用人性质
     */
    @TableField("CLSYRXZ")
    private String clsyrxz;

    /**
     * 先行登记保存内容
     */
    @TableField("XXDJBCNR")
    private String xxdjbcnr;

    /**
     * 是否隐藏
     */
    @TableField("SFYC")
    private String sfyc;

    /**
     * 所属区域
     */
    @TableField("SSQY")
    private String ssqy;

    /**
     * 道路运输证号
     */
    @TableField("DLYSZH")
    private String dlyszh;

    /**
     * 克隆车
     */
    @TableField("KLC")
    private String klc;

    /**
     * 同步标志
     */
    @TableField("TBBZ")
    private String tbbz;

    /**
     * 案件状态
     */
    @TableField("AJZT")
    private String ajzt;

    /**
     * 案件状态编码
     */
    @TableField("AJZTBM")
    private String ajztbm;

    /**
     * 创建时间
     */
    @TableField("CJSJ")
    private String cjsj;

    /**
     * 修改时间
     */
    @TableField("XGSJ")
    private String xgsj;

    /**
     * 基础信息是否修改标识
     */
    @TableField("JCXXSFXGBS")
    private String jcxxsfxgbs;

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
     * 文书编号
     */
    @TableField("WSBH")
    private String wsbh;

    /**
     * 从业资格证号
     */
    @TableField("CYZGZH")
    private String cyzgzh;

    /**
     * 被检查人员
     */
    @TableField("BSCRY")
    private String bscry;

    /**
     * 双人执法(正常、报警)
     */
    @TableField("SRZF")
    private String srzf;

    /**
     * 案件移出监督（正常、报警）
     */
    @TableField("AJYCJD")
    private String ajycjd;

    /**
     * 案件是否需要移出（是，否）
     */
    @TableField("AJSFXYYC")
    private String ajsfxyyc;

    /**
     * 案件创建时间
     */
    @TableField("AJCJSJ")
    private Date ajcjsj;

    /**
     * 案件更新时间
     */
    @TableField("GXSJ")
    private Date gxsj;

    /**
     * 书库同步时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 检查情况编码
     */
    @TableField("JCQKBM")
    private String jcqkbm;

    /**
     * 裁量基准
     */
    @TableField("CLJZ")
    private String cljz;

    /**
     * 裁量基准编码
     */
    @TableField("CLJZBM")
    private String cljzbm;

    /**
     * 立案时间
     */
    @TableField("LASJ")
    private String lasj;

    /**
     * 渣土车
     */
    @TableField("ZTC")
    private String ztc;

    /**
     * 跨省载客黑车
     */
    @TableField("KSZKHC")
    private String kszkhc;

    /**
     * 冷链运输
     */
    @TableField("LLYS")
    private String llys;

    /**
     * 未戴口罩
     */
    @TableField("WDKZ")
    private String wdkz;

    /**
     * 保存地点
     */
    @TableField("BCDD")
    private String bcdd;

    /**
     * 集体讨论日期
     */
    @TableField("JTTLRQ")
    private String jttlrq;

    /**
     * 客运类型编码
     */
    @TableField("KYLXBM")
    private String kylxbm;

    /**
     * 客运类型
     */
    @TableField("KYLX")
    private String kylx;

    /**
     * 保存地点编码
     */
    @TableField("BCDDBM")
    private String bcddbm;

    /**
     * 不予处罚结案日期
     */
    @TableField("BYCFRQ")
    private String bycfrq;

    /**
     * 不予立案日期
     */
    @TableField("BYLARQ")
    private String bylarq;

    /**
     * 听证日期
     */
    @TableField("TZRQ")
    private String tzrq;

    /**
     * 撤销立案日期
     */
    @TableField("CXLARQ")
    private String cxlarq;

    /**
     * 基础信息修改日期
     */
    @TableField("XXXGRQ")
    private String xxxgrq;

    /**
     * 终止调查案件日期
     */
    @TableField("ZZDCRQ")
    private String zzdcrq;

    /**
     * 经责令改正案件日期
     */
    @TableField("ZLZGRQ")
    private String zlzgrq;

    /**
     * 先登处理结果编码
     */
    @TableField("XXDJBM")
    private String xxdjbm;

    /**
     * 先登处理结果
     */
    @TableField("XXDJ")
    private String xxdj;

    /**
     * 是否上传双公示案件
     */
    @TableField("SGSAJSC")
    private String sgsajsc;

    /**
     * 录入时间
     */
    @TableField("LRSJ")
    private String lrsj;

    /**
     * 强制执法日期
     */
    @TableField("QZZFRQ")
    private String qzzfrq;

    /**
     * 归档日期
     */
    @TableField("GDRQ")
    private String gdrq;

    /**
     * 扣满日期
     */
    @TableField("KMRQ")
    private String kmrq;

    /**
     * 暂扣车辆种类编码
     */
    @TableField("KYCLZLBM")
    private String kyclzlbm;

    /**
     * 暂扣车辆种类
     */
    @TableField("KYCLZL")
    private String kyclzl;

    /**
     * 立即代履行日期
     */
    @TableField("LJDLXRQ")
    private String ljdlxrq;

    /**
     * 行政强制编码
     */
    @TableField("XZQZBM")
    private String xzqzbm;

    /**
     * 行政强制
     */
    @TableField("XZQZ")
    private String xzqz;

    /**
     * 暂扣内容编码
     */
    @TableField("ZKNRBM")
    private String zknrbm;

    /**
     * 暂扣内容
     */
    @TableField("ZKNR")
    private String zknr;

    /**
     * 先行登记日期
     */
    @TableField("XXDJRQ")
    private String xxdjrq;

    /**
     * 实施扣押日期
     */
    @TableField("SSKYRQ")
    private String sskyrq;

    /**
     * 实施查封日期
     */
    @TableField("SSCFRQ")
    private String sscfrq;

    /**
     * 强制卸载日期
     */
    @TableField("QZXZRQ")
    private String qzxzrq;

    /**
     * 强制脱离日期
     */
    @TableField("QZTLRQ")
    private String qztlrq;

    /**
     * 强制拆除日期
     */
    @TableField("QZCCRQ")
    private String qzccrq;

    /**
     * 代履行日期
     */
    @TableField("DLXRQ")
    private String dlxrq;

    /**
     * 案件编号(老版)
     */
    @TableField("OLD_AJBH")
    private String oldAjbh;

    /**
     * 案件来源编号
     */
    @TableField("AJLYBM2")
    private String ajlybm2;

    /**
     * 案件来源
     */
    @TableField("AJLY2")
    private String ajly2;

    /**
     * 强制措施种类编码
     */
    @TableField("QZCSZLBM")
    private String qzcszlbm;

    /**
     * 强制措施种类
     */
    @TableField("QZCSZL")
    private String qzcszl;

    /**
     * 强制保存状态编码
     */
    @TableField("QZBCZTBM")
    private String qzbcztbm;

    /**
     * 强制保存状态
     */
    @TableField("QZBCZT")
    private String qzbczt;

    /**
     * 送达编码
     */
    @TableField("SDZTBM")
    private String sdztbm;

    /**
     * 送达
     */
    @TableField("SDZT")
    private String sdzt;

    /**
     * 听证状态编码
     */
    @TableField("TZZTBM")
    private String tzztbm;

    /**
     * 听证状态
     */
    @TableField("TZZT")
    private String tzzt;

    /**
     * 是否疫情执法检查（1-是/0-否）
     */
    @TableField("YQZFJC")
    private String yqzfjc;

    /**
     * 是否不予立案案件
     */
    @TableField("SFBYLA")
    private String sfbyla;

    /**
     * 是否销案案件
     */
    @TableField("SFXA")
    private String sfxa;

    /**
     * 是否终止调查案件
     */
    @TableField("SFZZDC")
    private String sfzzdc;

    /**
     * 是否经责令改正案件
     */
    @TableField("SFJZLZG")
    private String sfjzlzg;

    /**
     * 是否经责令改正后改正合格案件
     */
    @TableField("SFJZLZGHG")
    private String sfjzlzghg;

    /**
     * 是否撤销案件
     */
    @TableField("SFCX")
    private String sfcx;

    /**
     * 是否作出处罚案件
     */
    @TableField("SFZCCF")
    private String sfzccf;

    /**
     * 是否经补充调查后作出处罚案件
     */
    @TableField("SFJBCDCZCCF")
    private String sfjbcdczccf;

    /**
     * 是否采取先行登记保存措施
     */
    @TableField("SFCQXXDJBCCS")
    private String sfcqxxdjbccs;

    /**
     * 是否采取强制措施
     */
    @TableField("SFCQQZCS")
    private String sfcqqzcs;

    /**
     * 所属重点区域
     */
    @TableField("SSZDQY")
    private String sszdqy;

    /**
     * 关联检查案件ID
     */
    @TableField("CHECK_CASE_ID")
    private String checkCaseId;

    /**
     * 检查人员经度坐标经度
     */
    @TableField("JCRYJWZBJD")
    private String jcryjwzbjd;

    /**
     * 检查人员经度坐标纬度
     */
    @TableField("JCRYJWZBWD")
    private String jcryjwzbwd;

    /**
     * 组名称
     */
    @TableField("ZMC")
    private String zmc;

    /**
     * 所属部门（包含组）
     */
    @TableField("DEPT_PATH")
    private String deptPath;

    /**
     * 督察人员1ID
     */
    @TableField("DCRY1_ID")
    private String dcry1Id;

    /**
     * 督察人员1督查组ID
     */
    @TableField("DCRY1_DCZID")
    private String dcry1Dczid;

    /**
     * 督察人员2ID
     */
    @TableField("DCRY2_ID")
    private String dcry2Id;

    /**
     * 督察人员2督查组ID
     */
    @TableField("DCRY2_DCZID")
    private String dcry2Dczid;


}
