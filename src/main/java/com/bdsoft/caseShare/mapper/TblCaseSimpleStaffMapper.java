package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblCaseSimpleStaffMapper extends BaseMapper<TblCaseSimpleStaff> {
    /**
     * 查询新增的tbl_case_simple_Staff数据
     * @return List<TblCaseSimpleStaff>
     */
    List<TblCaseSimpleStaff> selectInsertSimpleStaffOld();
    /**
     * 查询新增的tbl_case_simple_Staff数据
     * @return List<TblCaseSimpleStaff>
     */
    List<TblCaseSimpleStaff> selectInsertSimpleStaff();
    /**
     * 查询更新的tbl_case_simple_Staff数据
     * @param list
     */
    List<TblCaseSimpleStaff> selectUpdateSimpleStaffOld(List<String> list);

    /**
     * 查询更新的tbl_case_simple_Staff数据
     * @param list
     */
    List<TblCaseSimpleStaff> selectUpdateSimpleStaff(List<String> list);
    /**
     * 批量新增TBL_CASE_SIMPLE_Staff
     * @param list
     */
    void batchInsertSimpleStaff(List<TblCaseSimpleStaff> list);
    /**
     * 批量删除TBL_CASE_SIMPLE_Staff
     * @param list
     */
    void batchDeleteSimpleStaff(List<TblCaseSimpleBasic> list);

}
