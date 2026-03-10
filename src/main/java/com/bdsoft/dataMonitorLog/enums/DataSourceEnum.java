package com.bdsoft.dataMonitorLog.enums;

/**
 * 数据来源
 * @ClassName: DataSource
 * @Author
 * @Date 2022/12/29
 * @Version 1.0
 */
public enum DataSourceEnum {
    ZFJC_JCJBXX("Gxsjsj.ZFJC_JCJBXX","执法检查_检查基本信息"),
    ZZJG_JBXX("ZFRYXGXXSJ.ZZJG_JBXX","组织机构_基本信息"),
    ZZJG_KHPJ("ZFRYXGXXSJ.ZZJG_KHPJ","组织机构_考核评价"),
    ZZJG_ZFZT("ZFRYXGXXSJ.ZZJG_ZFZT","组织机构_执法主体"),
    ZFRY_JBXX("ZFRYXGXXSJ.ZFRY_JBXX","执法人员_基本信息"),
    ZFRY_JCXX("ZFRYXGXXSJ.ZFRY_JCXX","执法人员_奖惩信息"),
    ZFRY_ZJXX("ZFRYXGXXSJ.ZFRY_ZJXX","执法人员_证件信息"),
    ZFRY_HTXX("ZFRYXGXXSJ.ZFRY_HTXX","执法人员_合同信息"),
    ZFRY_JYXX("ZFRYXGXXSJ.ZFRY_JYXX","执法人员_教育信息"),
    ZFRY_RYGWGX("ZFRYXGXXSJ.ZFRY_RYGWGX","执法人员_人员岗位关系"),
    ZFRY_GWXX("ZFRYXGXXSJ.ZFRY_GWX","执法人员_岗位信"),
    ZFRY_GWJGGX("ZFRYXGXXSJ.ZFRY_GWJ","执法人员_岗位机"),
    ZFRY_KHXX("ZFRYXGXXSJ.ZFRY_KHX","执法人员_考核信"),
    ZFRY_PXKS("ZFRYXGXXSJ.ZFRY_PXK","执法人员_培训考"),
    ZFRY_JTXX("ZFRYXGXXSJ.ZFRY_JTX","执法人员_家庭信"),
    ZFRY_QXJXX("ZFRYXGXXSJ.ZFRY_QXJ","执法人员_请销假"),
    ZFRY_KQXX("ZFRYXGXXSJ.ZFRY_KQX","执法人员_考勤信"),
    ZFRY_JXXX("ZFRYXGXXSJ.ZFRY_JXXX","执法人员_绩效信息"),
    ZFRY_GZXX("ZFRYXGXXSJ.ZFRY_GZXX","执法人员_工资信息"),
    ZFRY_ZWXX("ZFRYXGXXSJ.ZFRY_ZWXX","执法人员_职务信息（履历）"),
    ZFRY_GJXX("ZFRYXGXXSJ.ZFRY_GJXX","执法人员_轨迹信息"),
    ZFZB_ZFCLXX("ZFRYXGXXSJ.ZFZB_ZFCLX","执法装备_执法车辆信息"),
    ZFZB_SXJXX("ZFRYXGXXSJ.ZFZB_SXJXX","执法装备_摄像机信息"),
    ZFZB_GRHJ("ZFRYXGXXSJ.ZFZB_GRHJ","执法装备_个人护具"),
    ZFZB_JCBASB("ZFRYXGXXSJ.ZFZB_JCBAS","执法装备_基础办案设备"),
    ZFZB_ZFGCJLZB("ZFRYXGXXSJ.ZFZB_ZFGCJLZB","执法装备_执法过程记录装备"),
    ZFXW_LAXX("Gxsjsj.ZFXW_LAXX","执法行为_立案信息"),
    ZFXW_DSRXX("Gxsjsj.ZFXW_DSRXX","执法行为_当事人信息"),
    ZFXW_CFJDXX("Gxsjsj.ZFXW_CFJDXX","执法行为_处罚决定信息"),
    ZFXW_ZFZKCLTCCJGXX("Gxsjsj.ZFXW_ZFZKCLTCCJGXX","执法行为_执法暂扣车辆停车场监管信息"),
    ZFXW_TSDJ("Gxsjsj.ZFXW_TSDJ","执法行为_投诉登记"),
    ZFXW_XZCF_DCXX("Gxsjsj.ZFXW_XZCF_DCXX","执法行为_行政处罚_调查信息"),
    ZFXW_XZCFZJXX("Gxsjsj.ZFXW_XZCFZJXX","执法行为_行政处罚证据信息"),
    ZFXW_XZCFSXGZ("Gxsjsj.ZFXW_XZCFSXGZ","执法行为_行政处罚事先告知"),
    ZFXW_TZXX("Gxsjsj.ZFXW_TZXX","执法行为_听证信息"),
    ZFXW_CFZX("Gxsjsj.ZFXW_CFZX","执法行为_处罚执行"),
    ZFXW_ZLZGXX("Gxsjsj.ZFXW_ZLZGXX","执法行为_责令整改信息"),
    ZFXW_JAXX("Gxsjsj.ZFXW_JAXX","执法行为_结案信息"),
    ZFXW_JJXX("Gxsjsj.ZFXW_JJXX","执法行为_救济信息"),
    ZFWS_XZCFJDS("Gxsjsj.ZFWS_XZCFJDS","执法文书_行政处罚决定书"),
    ZFWS_JABG("Gxsjsj.ZFWS_JABG","执法文书_结案报告"),
    ZFWS_XWBL("Gxsjsj.ZFWS_XWBL","执法文书_询问笔录"),
    ZFWS_FSSRJKS("Gxsjsj.ZFWS_FSSRJKS","执法文书_非税收入缴款书"),
    ZFWS_KYCLSP("Gxsjsj.ZFWS_KYCLSP","执法文书_扣押处理审批"),
    ZFWS_KYSP("Gxsjsj.ZFWS_KYSP","执法文书_扣押审批"),
    ZFWS_WSSDHZ("Gxsjsj.ZFWS_WSSDHZ","执法文书_文书送达回证"),
    ZFWS_LASP("Gxsjsj.ZFWS_LASP","执法文书_立案审批"),
    ZFWS_QLGZS("Gxsjsj.ZFWS_QLGZS","执法文书_权利告知书"),
    ZFWS_LQCLTZS("Gxsjsj.ZFWS_LQCLTZS","执法文书_领取车辆通知书"),
    ZFWS_AJCLSP("Gxsjsj.ZFWS_AJCLSP","执法文书_案件处理审批"),
    ZFWS_JLLWS("Gxsjsj.ZFWS_JLLWS","执法文书_记录类文书"),
    ZFWS_CPLWS("Gxsjsj.ZFWS_CPLWS","执法文书_呈批类文书"),
    ZFWS_CGLWS("Gxsjsj.ZFWS_CGLWS","执法文书_催告类文书"),
    ZFWS_QRLWS("Gxsjsj.ZFWS_QRLWS","执法文书_确认类文书"),
    ZFWS_YSLWS("Gxsjsj.ZFWS_YSLWS","执法文书_移送类文书"),
    ZFWS_SQLWS("Gxsjsj.ZFWS_SQLWS","执法文书_申请类文书"),
    ZFWS_WTLWS("Gxsjsj.ZFWS_WTLWS","执法文书_委托类文书"),
    ZFWS_GGLWS("Gxsjsj.ZFWS_GGLWS","执法文书_公告类文书"),
    ZFWS_HLWB("Gxsjsj.ZFWS_HLWB","执法文书_函类文书"),
    ZFWS_WSFP("Gxsjsj.ZFWS_WSFP","执法文书_文书封皮"),
    ZFWS_WSFD("Gxsjsj.ZFWS_WSFD","执法文书_文书封底"),
    XZZQ_XZZQ("Gxsjsj.XZZQ_XZZQ","行政职权_行政职权"),

    ZFJC_JCBLRY("Gxsjsj.ZFJC_JCBLRY","执法检查_检查办理人员"),
    ZFJC_JCNRXX("Gxsjsj.ZFJC_JCNRXX","执法检查_检查内容信息"),
    ZFJC_JCJLXX("Gxsjsj.ZFJC_JCJLXX","执法检查_检查结论信息"),
    ZFJC_JCDXXX("Gxsjsj.ZFJC_JCDXXX","执法检查_检查对象信息"),
    ZFJC_JCMBXX("Gxsjsj.ZFJC_JCMBXX","执法检查_检查模板信息"),
    ZFJC_JCMK_CODE("Gxsjsj.ZFJC_JCMK_CODE","执法检查_检查模块代码"),
    ZFJC_JCX_CODE("Gxsjsj.ZFJC_JCX_CODE","执法检查_检查项代码"),
    ZFJC_JCNR_CODE("Gxsjsj.ZFJC_JCNR_CODE","执法检查_检查内容代码"),
    ZFJC_FYJCJG("Gxsjsj.ZFJC_FYJCJG","执法检查_疫情防控检查结果"),
    ZFJC_FYJC_CODE("Gxsjsj.ZFJC_FYJC_CODE","执法检查_疫情防控检查代码"),
    ZFJC_JCGKXX("Gxsjsj.ZFJC_JCGKXX","执法检查_检查公开信息"),
    ZFJC_JCGJXX("Gxsjsj.ZFJC_JCGJXX","执法检查_检查轨迹信息");




    /**
     * 代码值
     */
    String code;
    /**
     * 表名称
     */
    String name;

    DataSourceEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }
}
