package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.model.sfj.OneSimpleCase;

import java.util.List;
/**
 * @author shiwei
 * @description 共享数据源简易案件service
 */
public interface TblCaseSimpleService {
    /**
     * 查询TBL_CASE_SIMPLE_BASIC上传失败的案件
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectErrorSimple();
    /**
     * 插入自增的简易案件
     * @param basic
     * @param power
     * @param staff
     */
    void insertSimpleCase(List<TblCaseSimpleBasic> basic,List<TblCaseSimplePower> power,List<TblCaseSimpleStaff> staff);
    /**
     * 查询上传失败的简易案件
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectSimpleCaseError();
    /**
     * 更新上传失败的简易案件
     * @param basic
     * @param power
     * @param staff
     */
    void updateSimpleCaseError(List<TblCaseSimpleBasic> basic,List<TblCaseSimplePower> power,List<TblCaseSimpleStaff> staff);

    /**
     * 插入一个完整的简易案件
     */
    void insertOneSimpleCase(OneSimpleCase one);
}
