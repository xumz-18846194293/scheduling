package com.bdsoft.dataTransformation.punish.entity;

import java.math.BigDecimal;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 处罚案件信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("PUNISH_CASE_INFO")
public class PunishCaseInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 案件ID
     */
    @TableField("case_id")
    private Integer case_id;

    /**
     * 案件编号
     */
    @TableId("case_num")
    private String case_num;

    /**
     * 案件来源编号
     */
    @TableField("case_source_code")
    private String case_source_code;

    /**
     * 案件来源
     */
    @TableField("case_source")
    private String case_source;

    /**
     * 案件类型编码
     */
    @TableField("case_type_code")
    private String case_type_code;

    /**
     * 案件类型
     */
    @TableField("case_type")
    private String case_type;

    /**
     * 投诉单号
     */
    @TableField("complaint_num")
    private String complaint_num;

    /**
     * 投诉类型编码
     */
    @TableField("complaint_type_code")
    private String complaint_type_code;

    /**
     * 交接单
     */
    @TableField("handover_num")
    private String handover_num;

    /**
     * 检查单号
     */
    @TableField("check_num")
    private String check_num;

    /**
     * 检查开始时间
     */
    @TableField("check_start_time")
    private String check_start_time;

    /**
     * 检查结束时间
     */
    @TableField("check_end_time")
    private String check_end_time;

    /**
     * 检查省
     */
    @TableField("check_province")
    private String check_province;

    /**
     * 检查市
     */
    @TableField("check_city")
    private String check_city;

    /**
     * 检查区
     */
    @TableField("check_area")
    private String check_area;

    /**
     * 检查街道
     */
    @TableField("check_street")
    private String check_street ;

    /**
     * 详细地址
     */
    @TableField("address")
    private String address;

    /**
     * 行业编码
     */
    @TableField("industry_code")
    private String industry_code;

    /**
     * 行业名称
     */
    @TableField("industry_name")
    private String industry_name;

    /**
     * 行业类别编码
     */
    @TableField("industry_type_code")
    private String industry_type_code;

    /**
     * 行业类别
     */
    @TableField("industry_type")
    private String industry_type;

    /**
     * 处罚时间
     */
    @TableField("punish_time")
    private String punish_time;

    /**
     * 案发位置
     */
    @TableField("case_address")
    private String case_address;

    /**
     * 违法行为
     */
    @TableField("Illegal_activities")
    private String Illegal_activities;

    /**
     * 违法情形
     */
    @TableField("Illegal_situation")
    private String Illegal_situation;

    /**
     * 违法行为编码(确认后)
     */
    @TableField("Illegal_activities_code")
    private String Illegal_activities_code;

    /**
     * 违法情形编码(确认后)
     */
    @TableField("Illegal_situation_code")
    private String Illegal_situation_code;

    /**
     * 职权编号
     */
    @TableField("powers_num")
    private String powers_num;

    /**
     * 职权名称
     */
    @TableField("powers_name")
    private String powers_name;

    /**
     * 处罚方式
     */
    @TableField("punish_way")
    private String punish_way;

    /**
     * 处罚金额
     */
    @TableField("punis_money")
    private Integer punis_money;

    /**
     * 缴款核对方式
     */
    @TableField("payment_check_type")
    private String payment_check_type;

    /**
     * 缴款核对时间
     */
    @TableField("payment_check_time")
    private String payment_check_time;

    /**
     * 缴款信息发送时间
     */
    @TableField("payment_send_time")
    private String payment_send_time;

    /**
     * 归档编号
     */
    @TableField("file_num")
    private String file_num;

    /**
     * 结案时间
     */
    @TableField("case_close_time")
    private String case_close_time;

    /**
     * 处罚决定书时间
     */
    @TableField("punish_decision_word_time")
    private String punish_decision_word_time;

    /**
     * 录入时间
     */
    @TableField("input_time")
    private String input_time;

    /**
     * 放车时间（未明确）
     */
    @TableField("release_car_time")
    private String release_car_time;

    /**
     * 非税发送时间
     */
    @TableField("un_tax_time")
    private String un_tax_time;

    /**
     * 银行到账时间
     */
    @TableField("arrival_time")
    private String arrival_time;

    /**
     * 处罚决定时间
     */
    @TableField("punish_decision_time")
    private String punish_decision_time;

    /**
     * 执法机构ID
     */
    @TableField("enforce_organ_id")
    private String enforce_organ_id;

    /**
     * 执法机构名称
     */
    @TableField("enforce_organ_name")
    private String enforce_organ_name;

    /**
     * 执法大队ID
     */
    @TableField("enforce_organ1_id")
    private String enforce_organ1_id;

    /**
     * 执法大队名称
     */
    @TableField("enforce_organ1_name")
    private String enforce_organ1_name;

    /**
     * 执法分队ID
     */
    @TableField("enforce_organ2_id")
    private String enforce_organ2_id;

    /**
     * 执法分队名称
     */
    @TableField("enforce_organ2_name")
    private String enforce_organ2_name;

    /**
     * 当事人类型编码
     */
    @TableField("party_type_code")
    private String party_type_code;

    /**
     * 当事人类型
     */
    @TableField("party_type")
    private String party_type;

    /**
     * 当时人信息（json）
     */
    @TableField("party_info")
    private String party_info;

    /**
     * 录机超时编码
     */
    @TableField("recorder_code")
    private String recorder_code;

    /**
     * 扣押超时编码
     */
    @TableField("withhold_code")
    private String withhold_code;

    /**
     * 跨区执法编码
     */
    @TableField("cross_code")
    private String cross_code;

    /**
     * 自由裁量权编码
     */
    @TableField("free_code")
    private String free_code;

    /**
     * 听证编码
     */
    @TableField("hear_code")
    private String hear_code;

    /**
     * 听证
     */
    @TableField("hear")
    private String hear;

    /**
     * 是否集体讨论
     */
    @TableField("is_discuss")
    private String is_discuss;

    /**
     * 案件移交编码【移送类文书】
     */
    @TableField("case_handover_num")
    private String case_handover_num;

    /**
     * 案件移交
     */
    @TableField("case_handover")
    private String case_handover;

    /**
     * 基础信息是否修改标识
     */
    @TableField("info_change_code")
    private String info_change_code;

    /**
     * 暂扣方式编码
     */
    @TableField("withhold_type_code")
    private String withhold_type_code;

    /**
     * 暂扣方式
     */
    @TableField("withhold_type")
    private String withhold_type;

    /**
     * 扣押内容编码
     */
    @TableField("withhold_content_code")
    private String withhold_content_code;

    /**
     * 扣押内容
     */
    @TableField("withhold_content")
    private String withhold_content;

    /**
     * 扣押开始时间
     */
    @TableField("withhold_start_time")
    private String withhold_start_time;

    /**
     * 第一次扣押结束时间
     */
    @TableField("withhold_end_time")
    private String withhold_end_time;

    /**
     * 延长扣押开始时间
     */
    @TableField("extend_start_time")
    private String extend_start_time;

    /**
     * 延长扣押结束时间
     */
    @TableField("extend_end_time")
    private String extend_end_time;

    /**
     * 实际结束时间
     */
    @TableField("actual_end_time")
    private String actual_end_time;

    /**
     * 存放状态
     */
    @TableField("is_delete")
    private String is_delete;

    /**
     * 最终检查结论(1合格，2不合格)
     */
    @TableField("conclusion")
    private String conclusion;

    /**
     * 检查结果(1：合格；2：不合格)
     */
    @TableField("check_result")
    private String check_result;

    /**
     * 案件结果
     */
    @TableField("case_result")
    private String case_result;

    /**
     * 案由
     */
    @TableField("case_reason")
    private String case_reason;

    /**
     * 车辆类型编码
     */
    @TableField("car_type_clone_code")
    private String car_type_clone_code;

    /**
     * 车辆类型
     */
    @TableField("car_type_clone")
    private String car_type_clone;

    /**
     * 检查区域
     */
    @TableField("car_check_area")
    private String car_check_area;

    /**
     * 出发地
     */
    @TableField("car_start_area")
    private String car_start_area;

    /**
     * 目的地
     */
    @TableField("car_end_area")
    private String car_end_area;

    /**
     * 停车场
     */
    @TableField("car_park")
    private String car_park;

    /**
     * 执法人员ID
     */
    @TableField("enforce_people_id")
    private String enforce_people_id;

    /**
     * 执法人员
     */
    @TableField("enforce_people_name")
    private String enforce_people_name;

    /**
     * 车辆检查地点
     */
    @TableField("car_check_address")
    private String car_check_address;

    /**
     * 车辆出发地点
     */
    @TableField("car_start_address")
    private String car_start_address;

    /**
     * 车辆目的地点
     */
    @TableField("car_end_address")
    private String car_end_address;

    /**
     * 渣土车编码
     */
    @TableField("car_type_muck_code")
    private String car_type_muck_code;

    /**
     * 渣土车
     */
    @TableField("car_type_muck")
    private String car_type_muck;

    /**
     * 是否不予立案(1:是;2:否)
     */
    @TableField("is_nofilling")
    private String is_nofilling;

    /**
     * 是否销案
     */
    @TableField("is_cancelCase")
    private String is_cancelCase;

    /**
     * 违章行为x
     */
    @TableField("wzxwx")
    private String wzxwx;

    /**
     * 违章行为
     */
    @TableField("wzxw")
    private String wzxw;

    /**
     * 执法机构编号
     */
    @TableField("org_id")
    private String orgId;

    /**
     * 执法机构名称
     */
    @TableField("org_name")
    private String orgName;

    /**
     * 检查情况
     */
    @TableField("jcqk")
    private String jcqk;

    /**
     * 违章事由
     */
    @TableField("wzsy")
    private String wzsy;

    /**
     * 是否有询问笔录(1-是/0-否)
     */
    @TableField("sfyxwbl")
    private String sfyxwbl;

    /**
     * 是否有先行登记物品(1-是/0-否)
     */
    @TableField("sfyxxdjwp")
    private String sfyxxdjwp;

    /**
     * 是否有通知书(1-是/0-否)
     */
    @TableField("sfytzs")
    private String sfytzs;

    /**
     * 操作人员编号
     */
    @TableField("operate_id")
    private String operateId;

    /**
     * 操作时间
     */
    @TableField("operate_date")
    private String operateDate;

    /**
     * 交管处出动人数
     */
    @TableField("jgcdrs")
    private String jgcdrs;

    /**
     * 公安出动人数
     */
    @TableField("gacdrs")
    private String gacdrs;

    /**
     * 工商出动人数
     */
    @TableField("gscdrs")
    private String gscdrs;

    /**
     * 本队出动人数
     */
    @TableField("bdcdrs")
    private String bdcdrs;

    /**
     * 三轮
     */
    @TableField("sl")
    private String sl;

    /**
     * 其他
     */
    @TableField("qt")
    private String qt;

    /**
     * 中队编号
     */
    @TableField("zdbh")
    private String zdbh;

    /**
     * 中队名称
     */
    @TableField("zhongdmc")
    private String zhongdmc;

    /**
     * 法人代表
     */
    @TableField("frdb")
    private String frdb;

    /**
     * 表单编号
     */
    @TableField("bdbh")
    private String bdbh;

    /**
     * 车辆使用人性质
     */
    @TableField("clsyrxz")
    private String clsyrxz;

    /**
     * 先行登记保存内容
     */
    @TableField("xxdjbcnr")
    private String xxdjbcnr;

    /**
     * 是否隐藏(1-是/0-否)
     */
    @TableField("sfyc")
    private String sfyc;

    /**
     * 所属区域
     */
    @TableField("ssqy")
    private String ssqy;

    /**
     * 道路运输证号
     */
    @TableField("dlyszh")
    private String dlyszh;

    /**
     * 同步标志
     */
    @TableField("tbbz")
    private String tbbz;

    /**
     * 案件状态
     */
    @TableField("ajzt")
    private String ajzt;

    /**
     * 案件状态_新 (准确版)
     */
    @TableField("ajzt_new")
    private String ajzt_new;

    /**
     * 案件阶段
     */
    @TableField("ajjd")
    private String ajjd;

    /**
     * 创建时间
     */
    @TableField("cjsj")
    private String cjsj;

    /**
     * 修改时间
     */
    @TableField("xgsj")
    private String xgsj;

    /**
     * 违章人签字
     */
    @TableField("wzrqz")
    private String wzrqz;

    /**
     * 案件状态编码
     */
    @TableField("ajztbm")
    private String ajztbm;

    /**
     * 处罚方式编码
     */
    @TableField("punish_way_code")
    private String punish_way_code;

    /**
     * 案件结果编码
     */
    @TableField("case_result_code")
    private String case_result_code;

    /**
     * 系统code
     */
    @TableField("sys_code")
    private String sysCode;

    /**
     * 系统名称
     */
    @TableField("sys_name")
    private String sys_name;

    /**
     * 立案时间
     */
    @TableField("register_time")
    private String register_time;

    /**
     * 裁量标准
     */
    @TableField("clbz")
    private String clbz;

    /**
     * 强制日期
     */
    @TableField("mandatory_time")
    private String mandatory_time;

    /**
     * 归档日期
     */
    @TableField("archive_time")
    private String archive_time;

    /**
     * 是否结案(1:是;2:否)
     */
    @TableField("is_caseClosed")
    private String is_caseClosed;

    /**
     * 是否未结案(1:是;2:否)
     */
    @TableField("is_noCaseClosed")
    private String is_noCaseClosed;

    /**
     * 是否强制案件
     */
    @TableField("is_compulsoryCase")
    private String is_compulsoryCase;

    /**
     * 是否扣押期满(1:是;2:否)
     */
    @TableField("is_seizureTime")
    private String is_seizureTime;

    /**
     * 是否不予处罚结案(1:是;2:否)
     */
    @TableField("is_penaltyCaseClosed")
    private String is_penaltyCaseClosed;

    /**
     * 是否撤销立案(1:是;2:否)
     */
    @TableField("is_revokeCase")
    private String is_revokeCase;

    /**
     * 是否复议(1:是;2:否)
     */
    @TableField("is_reconsideration")
    private String is_reconsideration;

    /**
     * 跨省载客黑车编码
     */
    @TableField("car_type_black_code")
    private String car_type_black_code;

    /**
     * 跨省载客黑车
     */
    @TableField("car_type_black")
    private String car_type_black;

    /**
     * 冷链运输编码
     */
    @TableField("car_type_cold_code")
    private String car_type_cold_code;

    /**
     * 冷链运输
     */
    @TableField("car_type_cold")
    private String car_type_cold;

    /**
     * 行政强制代码
     */
    @TableField("handle_method_code")
    private String handle_method_code;

    /**
     * 行政强制
     */
    @TableField("handle_method")
    private String handle_method;

    /**
     * 扣押期满
     */
    @TableField("seizure_time")
    private String seizure_time;

    /**
     * 先行登记时间
     */
    @TableField("first_register_time")
    private String first_register_time;

    /**
     * 实施扣押时间
     */
    @TableField("implement_seize_time")
    private String implement_seize_time;

    /**
     * 实施查封时间
     */
    @TableField("implement_seized_time")
    private String implement_seized_time;

    /**
     * 强制卸载时间
     */
    @TableField("mandatory_uninstall_time")
    private String mandatory_uninstall_time;

    /**
     * 强制脱离时间
     */
    @TableField("mandatory_detach_time")
    private String mandatory_detach_time;

    /**
     * 强制拆除时间
     */
    @TableField("mandatory_remove_time")
    private String mandatory_remove_time;

    /**
     * 代履行时间
     */
    @TableField("substitute_time")
    private String substitute_time;

    /**
     * 立即代履行时间
     */
    @TableField("immediately_substitute_time")
    private String immediately_substitute_time;

    /**
     * 裁量基准编号
     */
    @TableField("discretion_datum_num")
    private String discretion_datum_num;

    /**
     * 暂扣日期
     */
    @TableField("suspended_time")
    private String suspended_time;

    /**
     * 暂扣车种类
     */
    @TableField("car_suspended_type")
    private String car_suspended_type;

    /**
     * 复议编码
     */
    @TableField("reconsideration_code")
    private String reconsideration_code;

    /**
     * 复议
     */
    @TableField("reconsideration")
    private String reconsideration;

    /**
     * 暂扣内容
     */
    @TableField("suspended_content")
    private String suspended_content;

    /**
     * 处罚措施
     */
    @TableField("penalties")
    private String penalties;

    /**
     * 不予处罚时间
     */
    @TableField("penaltyCase_time")
    private String penaltyCase_time;

    /**
     * 不予立案时间
     */
    @TableField("nofilling_time")
    private String nofilling_time;

    /**
     * 撤销立案时间
     */
    @TableField("revokeCase_time")
    private String revokeCase_time;

    /**
     * 销案日期
     */
    @TableField("cancelCase_time")
    private String cancelCase_time;

    /**
     * 听证日期
     */
    @TableField("hear_time")
    private String hear_time;

    /**
     * 复议日期
     */
    @TableField("reconsideration_time")
    private String reconsideration_time;

    /**
     * 集体讨论时间
     */
    @TableField("discuss_time")
    private String discuss_time;

    /**
     * 基础信息是否修改标识
     */
    @TableField("infoChange_time")
    private String infoChange_time;

    /**
     * 保存地点编码
     */
    @TableField("BCDDBM")
    private String BCDDBM;

    /**
     * 保存地点
     */
    @TableField("BCDD")
    private String BCDD;

    /**
     * 客运类型编码
     */
    @TableField("KYLXBM")
    private String KYLXBM;

    /**
     * 客运类型
     */
    @TableField("KYLX")
    private String KYLX;

    /**
     * 强制措施种类编码
     */
    @TableField("QZCSZLBM")
    private String QZCSZLBM;

    /**
     * 强制措施种类
     */
    @TableField("QZCSZL")
    private String QZCSZL;

    /**
     * 强制保存状态编码
     */
    @TableField("QZBCZTBM")
    private String QZBCZTBM;

    /**
     * 强制保存状态
     */
    @TableField("QZBCZT")
    private String QZBCZT;

    /**
     * 权利告知
     */
    @TableField("QLGZ")
    private String QLGZ;

    /**
     * 缴款书送达
     */
    @TableField("JKSSD")
    private String JKSSD;

    /**
     * 先登7日未处理
     */
    @TableField("XDQRWCL")
    private String XDQRWCL;

    /**
     * 办案期限提示
     */
    @TableField("BAQXTS")
    private String BAQXTS;

    /**
     * 先登保存结果编码
     */
    @TableField("XDBCJGBM")
    private String XDBCJGBM;

    /**
     * 先登保存结果
     */
    @TableField("XDBCJG")
    private String XDBCJG;

    /**
     * 驾驶员所属地
     */
    @TableField("JSRSSD")
    private String JSRSSD;

    /**
     * 强制执法
     */
    @TableField("enforcement")
    private String enforcement;

    /**
     * 双公示上传
     */
    @TableField("double_publicity_upload")
    private String double_publicity_upload;

    /**
     * 未戴口罩
     */
    @TableField("WDKZ")
    private String WDKZ;

    /**
     * 终止调查案件日期
     */
    @TableField("survey_stop_time")
    private String survey_stop_time;

    /**
     * 经责令改正案件日期
     */
    @TableField("correct_update_time")
    private String correct_update_time;

    /**
     * 终止调查案件
     */
    @TableField("survey_stop")
    private String survey_stop;

    /**
     * 经责令改正案件
     */
    @TableField("correct_update")
    private String correct_update;

    /**
     * 案件编号（旧版）
     */
    @TableField("OLD_AJBH")
    private String OLD_AJBH;

    /**
     * 从业资格证号
     */
    @TableField("cyzgzh")
    private String cyzgzh;

    /**
     * 非公标(1:是;2:否)
     */
    @TableField("FGB")
    private String FGB;

    /**
     * 公道口(1:是;2否)
     */
    @TableField("GDK")
    private String GDK;

    /**
     * 占掘路(1:是;2否)
     */
    @TableField("ZJL")
    private String ZJL;

    /**
     * 穿跨埋(1:是;2否)
     */
    @TableField("CKM")
    private String CKM;

    /**
     * 井盖(1:是;2否)
     */
    @TableField("JG")
    private String JG;

    /**
     * 二级案件来源编号
     */
    @TableField("case_source_code2")
    private String case_source_code2;

    /**
     * 二级案件来源
     */
    @TableField("case_source2")
    private String case_source2;

    /**
     * 送达编码
     */
    @TableField("SDZTBM")
    private String SDZTBM;

    /**
     * 送达
     */
    @TableField("SDZT")
    private String SDZT;

    /**
     * 检查情况编码
     */
    @TableField("jcqkbm")
    private String jcqkbm;

    /**
     * 是否疫情执法检查(1-是/0-否)
     */
    @TableField("YQZFJC")
    private String YQZFJC;

    /**
     * 是否疫情执法检查名称(1-是/0-否)
     */
    @TableField("YQZFJCMC")
    private String YQZFJCMC;

    /**
     * 暂扣车种类
     */
    @TableField("car_suspended_type_code")
    private String car_suspended_type_code;

    /**
     * 暂扣内容
     */
    @TableField("suspended_content_code")
    private String suspended_content_code;

    /**
     * 是否不予立案案件(1-是/0-否)
     */
    @TableField("SFBYLA")
    private String SFBYLA;

    /**
     * 是否销案案件(1-是/0-否)
     */
    @TableField("SFXA")
    private String SFXA;

    /**
     * 是否终止调查案件(1-是/0-否)
     */
    @TableField("SFZZDC")
    private String SFZZDC;

    /**
     * 是否经责令改正案件(1-是/0-否)
     */
    @TableField("SFJZLZG")
    private String SFJZLZG;

    /**
     * 是否经责令改正后改正合格案件(1-是/0-否)
     */
    @TableField("SFJZLZGHG")
    private String SFJZLZGHG;

    /**
     * 是否撤销案件(1-是/0-否)
     */
    @TableField("SFCX")
    private String SFCX;

    /**
     * 是否作出处罚案件(1-是/0-否)
     */
    @TableField("SFZCCF")
    private String SFZCCF;

    /**
     * 是否经补充调查后作出处罚案件(1-是/0-否)
     */
    @TableField("SFJBCDCZCCF")
    private String SFJBCDCZCCF;

    /**
     * 执法人员1ID
     */
    @TableField("enforce_people1_id")
    private String enforce_people1_id;

    /**
     * 执法人员1名称
     */
    @TableField("enforce_people1_name")
    private String enforce_people1_name;

    /**
     * 执法人员2ID
     */
    @TableField("enforce_people2_id")
    private String enforce_people2_id;

    /**
     * 执法人员2名称
     */
    @TableField("enforce_people2_name")
    private String enforce_people2_name;

    /**
     * 是否采取先行登记保存措施(1-是/0-否)
     */
    @TableField("SFCQXXDJBCCS")
    private String SFCQXXDJBCCS;

    /**
     * 是否采取强制措施(1-是/0-否)
     */
    @TableField("SFCQQZCS")
    private String SFCQQZCS;

    /**
     * 听证状态编码
     */
    @TableField("hear_status_code")
    private String hear_status_code;

    /**
     * 听证状态
     */
    @TableField("hear_status")
    private String hear_status;

    /**
     * 所属重点区域
     */
    @TableField("SSZDQY")
    private String SSZDQY;

    /**
     * 检查地点经纬度经度
     */
    @TableField("JCDDJWZBJD")
    private String JCDDJWZBJD;

    /**
     * 检查地点经纬度纬度
     */
    @TableField("JCDDJWZBWD")
    private String JCDDJWZBWD;

    /**
     * 违法行为编码（新）
     */
    @TableField("NEW_WFXW_CODE")
    private String NEW_WFXW_CODE;

    /**
     * 违法情形编码（新）
     */
    @TableField("NEW_WFQX_CODE")
    private String NEW_WFQX_CODE;

    /**
     * 督察员所属机构ID
     */
    @TableField("DCYSSJGID")
    private String DCYSSJGID;

    /**
     * 检查案件ID
     */
    @TableField("CHECK_CASE_ID")
    private String CHECK_CASE_ID;

    /**
     * 裁量基准编码
     */
    @TableField("clbzbm")
    private String clbzbm;

    /**
     * 组名称
     */
    @TableField("ZMC")
    private String ZMC;

    /**
     * 最新组名称
     */
    @TableField("NEW_ZMC")
    private String NEW_ZMC;

    /**
     * 机构路径
     */
    @TableField("DEPT_PATH")
    private String DEPT_PATH;

    /**
     * 上传经信局
     */
    @TableField("SCJXJ")
    private String SCJXJ;

    /**
     * 执法人员1编号
     */
    @TableField("enforce_people1_code")
    private String enforce_people1_code;

    /**
     * 执法人员2编号
     */
    @TableField("enforce_people2_code")
    private String enforce_people2_code;

    /**
     * 文书编号
     */
    @TableField("WSBH")
    private String WSBH;

    @TableField("CASE_ID_GX")
    private String CASE_ID_GX;

    /**
     * 案件是否推送“互联网+监管”系
统(1 是 0 否)
     */
    @TableField("IS_INTERNET")
    private Integer IS_INTERNET;

    @TableField("OTHER_ITEM")
    private Integer OTHER_ITEM;

    @TableField("CFYJ_CODE")
    private Integer CFYJ_CODE;

    @TableField("CFSYFLFG")
    private String CFSYFLFG;

    /**
     * 案件是否推送经信局系统(1 是 0
否)
     */
    @TableField("IS_BUREAU")
    private Integer IS_BUREAU;

    /**
     * 案件是否已经推送到“互联网+监
管”系统(1 是 0 否)
     */
    @TableField("IS_INTERENT_TRUE_FALSE")
    private Integer IS_INTERENT_TRUE_FALSE;

    /**
     * 案件是否已经推送到经信局系统
(1 是 0 否)
     */
    @TableField("IS_BUREAU_TRUE_FALSE")
    private Integer IS_BUREAU_TRUE_FALSE;

    /**
     * 是否移动端办理案件(1 是 0 否)
     */
    @TableField("IS_MOBILE")
    private Integer IS_MOBILE;

    /**
     * 移动端设备号
     */
    @TableField("MOBILE_NO")
    private String MOBILE_NO;

    /**
     * 经度
     */
    @TableField("LONGITUDE")
    private String LONGITUDE;

    /**
     * 纬度
     */
    @TableField("LATITUDE")
    private String LATITUDE;

    @TableField("WFSYFLFG")
    private String WFSYFLFG;

    @TableField("CFT")
    private String CFT;

    @TableField("CFK")
    private String CFK;

    @TableField("CFX")
    private String CFX;

    @TableField("WFT")
    private String WFT;

    @TableField("WFK")
    private String WFK;

    @TableField("WFX")
    private String WFX;

    @TableField("IS_COLLECTIVE_DISCUSSION")
    private String IS_COLLECTIVE_DISCUSSION;

    @TableField("COLLECTIVE_DISCUSSION_DATE")
    private String COLLECTIVE_DISCUSSION_DATE;

    @TableField("COLLECTIVE_DISCUSS_HOST_NAME")
    private String COLLECTIVE_DISCUSS_HOST_NAME;

    @TableField("COLLECTIVE_DISCUSS_ATTENDER")
    private String COLLECTIVE_DISCUSS_ATTENDER;

    @TableField("INFORMINGBOOK_DELIVERY_DATE")
    private String INFORMINGBOOK_DELIVERY_DATE;

    @TableField("STARTDATE_LIMIT_PRODUCE")
    private String STARTDATE_LIMIT_PRODUCE;

    @TableField("ENDDATE_LIMIT_PRODUCE")
    private String ENDDATE_LIMIT_PRODUCE;

    @TableField("ORDER_CLOSURE_DETAIL")
    private String ORDER_CLOSURE_DETAIL;

    @TableField("IS_TRANSFORMATION")
    private String IS_TRANSFORMATION;

    @TableField("xzqz")
    private String xzqz;

    @TableField("WFYJ_CODE")
    private String WFYJ_CODE;

    @TableField("CFGSQX_CF")
    private String CFGSQX_CF;

    @TableField("MSFF_MONEY")
    private BigDecimal MSFF_MONEY;

    @TableField("WFXWFL_CF")
    private String WFXWFL_CF;

    @TableField("SDGSQX_CF")
    private String SDGSQX_CF;

    @TableField("NEED_TO_BUREAU")
    private String NEED_TO_BUREAU;

    @TableField("WAREHOUSING_TIME")
    private DateTime WAREHOUSING_TIME;

    @TableField("CFDX")
    private String CFDX;

    @TableField("SPECIAL_TYPE_CODE")
    private String SPECIAL_TYPE_CODE;

    @TableField("QTLXBM")
    private String QTLXBM;

    @TableField("GXSJ")
    private String GXSJ;

    @TableField("PLATFORM_NAME")
    private String PLATFORM_NAME;

    @TableField("MODULE_NAME")
    private String MODULE_NAME;

    @TableField("IS_LEGAL_REVIEW")
    private String IS_LEGAL_REVIEW;//新增字段是否法制审核（1是，0否）


    @TableField("ZGHGSJ")
    private String zghgsj;//责改合格时间

    @TableField("PPJYSJ")
    private String ppjysj;//批评教育时间

    @TableField("YTSJ")
    private String ytsj;//约谈时间

    @TableField("AJYSSJ")
    private String ajyssj;//案件移送时间
}
