package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.model.sfj.PunishCaseSimpleInfo;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface ExtractQuerySimpleService {
    /**
     * 查询TBL_CASE_SIMPLE_BASIC新增的案件主要信息
     * @return List<PunishCaseSimpleInfo>
     */
    List<PunishCaseSimpleInfo> selectInsertCaseInfo();
    /**
     * 查询TBL_CASE_SIMPLE_BASIC新增的案件
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectInsertSimpleBasic();
    /**
     * 查询TBL_CASE_SIMPLE_BASIC需更新的案件
     * @param caseIds
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectUpdateSimpleBasic(List<String> caseIds);
    /**
     * 查询TBL_CASE_SIMPLE_POWER新增的案件
     * @return List<TblCaseSimplePower>
     */
    List<TblCaseSimplePower> selectInsertSimplePower();
    /**
     * 查询TBL_CASE_SIMPLE_POWER需更新的案件
     * @param caseIds
     * @return List<TblCaseSimplePower>
     */
    List<TblCaseSimplePower> selectUpdateSimplePower(List<String> caseIds);
    /**
     * 查询TBL_CASE_SIMPLE_STAFF新增的案件
     * @return List<TblCaseSimpleStaff>
     */
    List<TblCaseSimpleStaff> selectInsertSimpleStaff();
    /**
     * 查询TBL_CASE_SIMPLE_STAFF需更新的案件
     * @param caseIds
     * @return List<TblCaseSimpleStaff>
     */
    List<TblCaseSimpleStaff> selectUpdateSimpleStaff(List<String> caseIds);
}
