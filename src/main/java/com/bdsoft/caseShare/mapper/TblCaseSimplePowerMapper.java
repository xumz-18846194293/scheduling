package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author shiwei
 */
@Repository
public interface TblCaseSimplePowerMapper extends BaseMapper<TblCaseSimplePower> {
    /**
     * 查询新增的tbl_case_simple_power数据
     * @return List<TblCaseSimplePower>
     */
    List<TblCaseSimplePower> selectInsertSimplePowerOld();
    /**
     * 查询新增的tbl_case_simple_power数据
     * @return List<TblCaseSimplePower>
     */
    List<TblCaseSimplePower> selectInsertSimplePower();
    /**
     * 查询更新的tbl_case_simple_power数据
     * @param list
     */
    List<TblCaseSimplePower> selectUpdateSimplePowerOld(List<String> list);

    /**
     * 查询更新的tbl_case_simple_power数据
     * @param list
     */
    List<TblCaseSimplePower> selectUpdateSimplePower(List<String> list);
    /**
     * 批量新增TBL_CASE_SIMPLE_POWER
     * @param list
     */
    void batchInsertSimplePower(List<TblCaseSimplePower> list);
    /**
     * 批量删除TBL_CASE_SIMPLE_POWER
     */
    void batchDeleteSimplePower(List<TblCaseSimpleBasic> list);
}
