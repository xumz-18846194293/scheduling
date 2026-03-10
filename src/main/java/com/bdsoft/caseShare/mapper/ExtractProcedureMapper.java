package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb;
import org.springframework.stereotype.Repository;

@Repository
public interface ExtractProcedureMapper extends BaseMapper<DpSjzyNzbb> {
    // 一般案件:老系统
    void extractProc_sync_COMMON_BASIC_OLD();
    void extractProc_sync_COMMON_POWER_OLD();
    void extractProc_sync_COMMON_STAFF_OLD();
    void extractProc_sync_COMMON_INSPECTION_OLD();
    void extractProc_sync_COMMON_COMPLAIN_OLD();
    void extractProc_sync_COMMON_REPORT_OLD();
    void extractProc_sync_COMMON_ELSE_OLD();

    // 一般案件:新系统
    void extractProc_sync_COMMON_BASIC();
    void extractProc_sync_COMMON_COMPLAIN();
    void extractProc_sync_COMMON_ELSE();
    void extractProc_sync_COMMON_INSPECTION();
    void extractProc_sync_COMMON_POWER();
    void extractProc_sync_COMMON_REPORT();
    void extractProc_sync_COMMON_STAFF();
    void extractProc_sync_COMMON_ASSIGN();
    void extractProc_sync_COMMON_PARALLEL();
    void extractProc_sync_COMMON__MEDIA_EXPOSURE();
    void extractProc_sync_COMMON__SUPERIOR();

    // 简易案件:老系统
    void extractProc_sync_SIMPLE_BASIC_OLD();
    void extractProc_sync_SIMPLE_POWER_OLD();
    void extractProc_sync_SIMPLE_STAFF_OLD();
    // 简易案件:新系统
    void extractProc_sync_SIMPLE_BASIC();
    void extractProc_sync_SIMPLE_POWER();
    void extractProc_sync_SIMPLE_STAFF();

    // 双公示案件:老系统
    void extractProc_sync_shuanggongshi_OLD();
    // 双公示案件:新系统
    void extractProc_sync_shuanggongshi();

}
