package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * <p>
 *
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-10
 */
@EqualsAndHashCode(callSuper = false)
@TableName("ZFXW_LAXXB")
@Data
public class ZfxwLaxxb {

    @TableField("SSZDQY")
    private String SSZDQY;

    @TableField("NEW_WFXW_CODE")
    private String NEW_WFXW_CODE;

    @TableField("NEW_WFQX_CODE")
    private String NEW_WFQX_CODE;

    @TableField("Illegal_activities_code")
    private String Illegal_activities_code;

    @TableField("YQZFJC")
    private String YQZFJC;

    @TableField("enforce_people1_name")
    private String enforce_people1_name;

    @TableField("enforce_people_id")
    private String enforce_people_id;
    @TableField("discretion_datum_num")
    private String discretion_datum_num;
    @TableField("extend_end_time")
    private String extend_end_time;

    @TableField("QZCSZL")
    private String QZCSZL;
    @TableField("check_num")
    private String check_num;

    @TableField("SFJZLZGHG")
    private String SFJZLZGHG;

    @TableField("is_revokeCase")
    private String is_revokeCase;

    @TableField("WSBH")
    private String WSBH;
    @TableField("enforce_organ_name")
    private String enforce_organ_name;

    @TableField("is_noCaseClosed")
    private String is_noCaseClosed;
    @TableField("suspended_time")
    private String suspended_time;

    @TableField("is_seizureTime")
    private String is_seizureTime;
    @TableField("is_reconsideration")
    private String is_reconsideration;
    @TableField("cross_code")
    private String cross_code;
    @TableField("sys_name")
    private String sys_name;

    @TableField("XDQRWCL")
    private String XDQRWCL;
    @TableField("reconsideration_time")
    private String reconsideration_time;

    @TableField("CFSYFLFG")
    private String CFSYFLFG;
    @TableField("car_type_muck_code")
    private String car_type_muck_code;
    @TableField("mandatory_remove_time")
    private String mandatory_remove_time;
    @TableField("handle_method_code")
    private String handle_method_code;
    @TableField("recorder_code")
    private String recorder_code;
    @TableField("car_suspended_type")
    private String car_suspended_type;
    @TableField("case_type_code")
    private String case_type_code;
    @TableField("qt")
    private Integer qt;
    @TableField("case_source_code2")
    private String case_source_code2;
    @TableField("bdbh")
    private String bdbh;
    @TableField("car_type_black_code")
    private String car_type_black_code;

    @TableField("XDBCJG")
    private String XDBCJG;

    @TableField("JCDDJWZBWD")
    private String JCDDJWZBWD;

    @TableField("SFCX")
    private String SFCX;
    @TableField("punish_way_code")
    private String punish_way_code;
    @TableField("sfyxxdjwp")
    private String sfyxxdjwp;

    @TableField("revokeCase_time")
    private String revokeCase_time;
    @TableField("check_start_time")
    private String check_start_time;
    @TableField("car_end_area")
    private String car_end_area;
    @TableField("punish_way")
    private String punish_way;
    @TableField("payment_check_type")
    private String payment_check_type;

    @TableField("CLPH")
    private String CLPH;
    @TableField("zhongdmc")
    private String zhongdmc;

    @TableField("KYLXBM")
    private String KYLXBM;
    @TableField("mandatory_uninstall_time")
    private String mandatory_uninstall_time;
    @TableField("check_province")
    private String check_province;

    @TableField("CFK")
    private String CFK;
    @TableField("car_type_muck")
    private String car_type_muck;

    @TableField("CFT")
    private String CFT;

    @TableField("CFX")
    private String CFX;
    @TableField("sl")
    private Integer sl;

    @TableField("SFXA")
    private String SFXA;

    @TableField("Illegal_activities")
    private String Illegal_activities;
    @TableField("first_register_time")
    private String first_register_time;
    @TableField("industry_name")
    private String industry_name;
    @TableField("address")
    private String address;
    @TableField("operate_date")
    private String operate_date;
    @TableField("party_type")
    private String party_type;
    @TableField("discuss_time")
    private String discuss_time;
    @TableField("xxdjbcnr")
    private String xxdjbcnr;

    @TableField("QLGZ")
    private String QLGZ;
    @TableField("file_num")
    private String file_num;
    @TableField("is_delete")
    private String is_delete;
    @TableField("car_end_address")
    private String car_end_address;
    @TableField("sfytzs")
    private String sfytzs;
    @TableField("check_street")
    private String check_street;
    @TableField("check_area")
    private String check_area;
    @TableField("frdb")
    private String frdb;
    @TableField("car_type_clone")
    private String car_type_clone;
    @TableField("case_result_code")
    private String case_result_code;
    @TableField("sys_code")
    private String sys_code;
    @TableField("penalties")
    private String penalties;
    @TableField("input_time")
    private String input_time;

    @TableField("SDGSQX_CF")
    private String SDGSQX_CF;
    @TableField("powers_num")
    private String powers_num;
    @TableField("withhold_type_code")
    private String withhold_type_code;
    @TableField("reconsideration")
    private String reconsideration;

    @TableField("QZCSZLBM")
    private String QZCSZLBM;
    @TableField("survey_stop")
    private String survey_stop;
    @TableField("case_result")
    private String case_result;
    @TableField("wzrqz")
    private String wzrqz;

    @TableField("BCDD")
    private String BCDD;
    @TableField("dlyszh")
    private String dlyszh;

    @TableField("NEW_ZMC")
    private String NEW_ZMC;
    @TableField("hear_time")
    private String hear_time;
    @TableField("SFYC")
    private String SFYC;
    @TableField("enforcement")
    private String enforcement;

    @TableField("cancelCase_time")
    private String cancelCase_time;
    @TableField("payment_check_time")
    private String payment_check_time;
    @TableField("clbz")
    private String clbz;
    @TableField("handle_method")
    private String handle_method;
    @TableField("seizure_time")
    private String seizure_time;
    @TableField("case_source_code")
    private String case_source_code;
    @TableField("case_reason")
    private String case_reason;
    @TableId("case_num")
    private String case_num;
    @TableField("withhold_code")
    private String withhold_code;

    @TableField("JCDDJWZBJD")
    private String JCDDJWZBJD;

    @TableField("LATITUDE")
    private String LATITUDE;
    @TableField("wzsy")
    private String wzsy;
    @TableField("ssqy")
    private String ssqy;

    @TableField("IS_INTERENT_TRUE_FALSE")
    private String IS_INTERENT_TRUE_FALSE;
    @TableField("is_discuss")
    private String is_discuss;
    @TableField("zdbh")
    private String zdbh;
    @TableField("industry_type_code")
    private String industry_type_code;
    @TableField("industry_type")
    private String industry_type;
    @TableField("conclusion")
    private String conclusion;
    @TableField("cjsj")
    private String cjsj;
    @TableField("withhold_start_time")
    private String withhold_start_time;
    @TableField("case_source")
    private String case_source;
    @TableField("WFYJ_CODE")
    private String WFYJ_CODE;
    @TableField("extend_start_time")
    private String extend_start_time;

//    @TableField("WFYJ_CODE")
//    private String wfyjCode;

    @TableField("WDKZ")
    private String WDKZ;
    @TableField("survey_stop_time")
    private String survey_stop_time;

    @TableField("SCJXJ")
    private String SCJXJ;
    @TableField("arrival_time")
    private String arrival_time;

    @TableField("BCDDBM")
    private String BCDDBM;

    @TableField("SFJZLZG")
    private String SFJZLZG;
    @TableField("case_type")
    private String case_type;
    @TableField("party_info")
    private String party_info;
    @TableField("case_handover_num")
    private String case_handover_num;
    @TableField("implement_seized_time")
    private String implement_seized_time;

    @TableField("XDBCJGBM")
    private String XDBCJGBM;
    @TableField("withhold_content_code")
    private String withhold_content_code;
    @TableField("complaint_type_code")
    private String complaint_type_code;

    @TableField("penaltyCase_time")
    private String penaltyCase_time;
    @TableField("suspended_content")
    private String suspended_content;
    @TableField("substitute_time")
    private String substitute_time;
    @TableField("car_start_area")
    private String car_start_area;
    @TableField("gscdrs")
    private Integer gscdrs;

    @TableField("is_cancelCase")
    private String is_cancelCase;
    @TableField("case_source2")
    private String case_source2;
    @TableField("ajzt")
    private String ajzt;

    // 新增两个字段存储案件状态和案件阶段
    @TableField("ajzt_new")
    private String ajzt_new;
    @TableField("ajjd")
    private String ajjd;

    @TableField("payment_send_time")
    private String payment_send_time;
    @TableField("enforce_people2_name")
    private String enforce_people2_name;
    @TableField("car_type_black")
    private String car_type_black;

    @TableField("COLLECTIVE_DISCUSS_HOST_NAME")
    private String COLLECTIVE_DISCUSS_HOST_NAME;
    @TableField("wzxw")
    private String wzxw;

    @TableField("SFJBCDCZCCF")
    private String SFJBCDCZCCF;
    @TableField("actual_end_time")
    private String actual_end_time;
    @TableField("correct_update_time")
    private String correct_update_time;
    @TableField("car_type_cold")
    private String car_type_cold;

    @TableField("Illegal_situation_code")
    private String Illegal_situation_code;
    @TableField("jcqk")
    private String jcqk;

    @TableField("COLLECTIVE_DISCUSS_ATTENDER")
    private String COLLECTIVE_DISCUSS_ATTENDER;

    @TableField("MOBILE_NO")
    private String MOBILE_NO;
    @TableField("reconsideration_code")
    private String reconsideration_code;
    @TableField("un_tax_time")
    private String un_tax_time;

    @TableField("SFZZDC")
    private String SFZZDC;
    @TableField("car_start_address")
    private String car_start_address;

    @TableField("JKSSD")
    private String JKSSD;
    @TableField("is_nofilling")
    private String is_nofilling;

    @TableField("Illegal_situation")
    private String Illegal_situation;
    @TableField("ajztbm")
    private String ajztbm;

    @TableField("infoChange_time")
    private String infoChange_time;
    @TableField("punish_time")
    private String punish_time;
    @TableField("cyzgzh")
    private String cyzgzh;

    @TableField("WFXWFL_CF")
    private String WFXWFL_CF;

    @TableField("SFBYLA")
    private String SFBYLA;

    @TableField("IS_BUREAU")
    private Integer IS_BUREAU;
    @TableField("immediately_substitute_time")
    private String immediately_substitute_time;
    @TableField("hear_code")
    private String hear_code;

    @TableField("IS_COLLECTIVE_DISCUSSION")
    private Integer IS_COLLECTIVE_DISCUSSION;
    @TableField("bdcdrs")
    private Integer bdcdrs;
    @TableField("correct_update")
    private String correct_update;
    @TableField("wzxwx")
    private String wzxwx;
    @TableField("check_city")
    private String check_city;
    @TableField("enforce_organ1_id")
    private String enforce_organ1_id;
    @TableField("enforce_people_name")
    private String enforce_people_name;
    @TableField("sfyxwbl")
    private String sfyxwbl;
    @TableField("withhold_type")
    private String withhold_type;

    @TableField("DEPT_PATH")
    private String DEPT_PATH;
    @TableField("car_type_clone_code")
    private String car_type_clone_code;

    @TableField("KYLX")
    private String KYLX;

    @TableField("COLLECTIVE_DISCUSSION_DATE")
    private String COLLECTIVE_DISCUSSION_DATE;
    @TableField("org_name")
    private String org_name;

    @TableField("WFK")
    private String WFK;

    @TableField("OLD_AJBH")
    private String OLD_AJBH;

    @TableField("YQZFJCMC")
    private String YQZFJCMC;

    @TableField("WFT")
    private String WFT;
    @TableField("withhold_content")
    private String withhold_content;

    @TableField("WFX")
    private String WFX;
    @TableField("punis_money")
    private BigDecimal punis_money;
    @TableField("check_end_time")
    private String check_end_time;
    @TableField("tbbz")
    private Integer tbbz;

    @TableField("ZMC")
    private String ZMC;
    @TableField("gacdrs")
    private Integer gacdrs;
    @TableField("enforce_people2_id")
    private String enforce_people2_id;
    @TableField("car_type_cold_code")
    private String car_type_cold_code;
    @TableField("punish_decision_time")
    private String punish_decision_time;
    @TableField("car_suspended_type_code")
    private String car_suspended_type_code;

    @TableField("QZBCZTBM")
    private String QZBCZTBM;

    @TableField("IS_MOBILE")
    private Integer IS_MOBILE;
    @TableField("industry_code")
    private String industry_code;
    @TableField("archive_time")
    private String archive_time;
    @TableField("operate_id")
    private Integer operate_id;
    @TableField("case_id")
    private String case_id;
    @TableField("case_address")
    private String case_address;
    @TableField("info_change_code")
    private String info_change_code;
    @TableField("clbzbm")
    private String clbzbm;
    @TableField("party_type_code")
    private String party_type_code;
    @TableField("car_check_address")
    private String car_check_address;
    @TableField("handover_num")
    private String handover_num;
    @TableField("enforce_organ_id")
    private String enforce_organ_id;
    @TableField("powers_name")
    private String powers_name;

    @TableField("INFORMINGBOOK_DELIVERY_DATE")
    private String INFORMINGBOOK_DELIVERY_DATE;
    @TableField("jgcdrs")
    private Integer jgcdrs;

    @TableField("IS_INTERNET")
    private Integer IS_INTERNET;

    @TableField("CHECK_CASE_ID")
    private String CHECK_CASE_ID;
    @TableField("enforce_organ2_id")
    private String enforce_organ2_id;
    @TableField("implement_seize_time")
    private String implement_seize_time;

    @TableField("QZBCZT")
    private String QZBCZT;

    @TableField("is_compulsoryCase")
    private String is_compulsoryCase;
    @TableField("org_id")
    private String org_id;
    @TableField("enforce_organ2_name")
    private String enforce_organ2_name;

    @TableField("SFZCCF")
    private String SFZCCF;
    @TableField("xgsj")
    private String xgsj;

    @TableField("CFYJ_CODE")
    private String CFYJ_CODE;
    @TableField("double_publicity_upload")
    private String double_publicity_upload;
    @TableField("free_code")
    private String free_code;

    @TableField("is_caseClosed")
    private String is_caseClosed;
    @TableField("case_handover")
    private String case_handover;
    @TableField("nofilling_time")
    private String nofilling_time;

    @TableField("LONGITUDE")
    private String LONGITUDE;
    @TableField("suspended_content_code")
    private String suspended_content_code;
    @TableField("register_time")
    private String register_time;
    @TableField("enforce_organ1_name")
    private String enforce_organ1_name;
    @TableField("check_result")
    private String check_result;
    @TableField("enforce_people1_id")
    private String enforce_people1_id;
    @TableField("withhold_end_time")
    private String withhold_end_time;
    @TableField("car_check_area")
    private String car_check_area;
    @TableField("mandatory_time")
    private String mandatory_time;

    @TableField("CFGSQX_CF")
    private String CFGSQX_CF;
    @TableField("hear")
    private String hear;

    @TableField("WFSYFLFG")
    private String WFSYFLFG;
    @TableField("mandatory_detach_time")
    private String mandatory_detach_time;
    @TableField("clsyrxz")
    private Integer clsyrxz;
    @TableField("complaint_num")
    private String complaint_num;

    @TableField("JSRSSD")
    private String JSRSSD;

    @TableField("is_penaltyCaseClosed")
    private String is_penaltyCaseClosed;
    @TableField("release_car_time")
    private String release_car_time;
    @TableField("case_close_time")
    private String case_close_time;

    @TableField("IS_BUREAU_TRUE_FALSE")
    private Integer IS_BUREAU_TRUE_FALSE;
    @TableField("punish_decision_word_time")
    private String punish_decision_word_time;

    @TableField("BAQXTS")
    private String BAQXTS;

    @TableField("MSFF_MONEY")
    private BigDecimal MSFF_MONEY;

    @TableField("SPECIAL_TYPE_CODE")
    private String SPECIAL_TYPE_CODE;

    @TableField("CREATE_TIME")
    private String CREATE_TIME;

    @TableField("GXSJ")
    private String GXSJ;

    @TableField("PLATFORM_NAME")
    private String PLATFORM_NAME;

    @TableField("MODULE_NAME")
    private String MODULE_NAME;

    @TableField("IS_LEGAL_REVIEW")
    private String isLegalReview;//新增字段是否法制审核（1是，0否）

    @TableField("ZGHGSJ")
    private String zghgsj;//责改合格时间

    @TableField("PPJYSJ")
    private String ppjysj;//批评教育时间

    @TableField("YTSJ")
    private String ytsj;//约谈时间

    @TableField("AJYSSJ")
    private String ajyssj;//案件移送时间

}


