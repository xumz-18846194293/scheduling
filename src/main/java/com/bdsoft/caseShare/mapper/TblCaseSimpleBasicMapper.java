package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.model.sfj.PunishCaseSimpleInfo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface TblCaseSimpleBasicMapper extends BaseMapper<TblCaseSimpleBasic> {
    /**
     * 查询简易的需要推送司法局的案件信息
     * @param map 查询条件
     * @return List<PunishCaseSimpleInfo>
     */
    List<PunishCaseSimpleInfo> selectInsertCaseInfo(Map<String,Object> map);
    /**
     * 根据接收状态查询tbl_case_simple_basic表的数据
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectSimpleBasicError();
    /**
     * 查询新增的tbl_case_simple_basic数据
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectInsertSimpleBasicOld();
    /**
     * 查询新增的tbl_case_simple_basic数据
     * @return List<TblCaseSimpleBasic>
     */
    List<TblCaseSimpleBasic> selectInsertSimpleBasic();
    /**
     * 查询更新的tbl_case_simple_basic数据
     * @param list
     */
    List<TblCaseSimpleBasic> selectUpdateSimpleBasicOld(List<String> list);

    /**
     * 查询更新的tbl_case_simple_basic数据
     * @param list
     */
    List<TblCaseSimpleBasic> selectUpdateSimpleBasic(List <String> list);
    /**
     * 批量新增TBL_CASE_SIMPLE_BASIC
     * @param list
     */
    void batchInsertSimpleBasic(List<TblCaseSimpleBasic> list);
    /**
     * 批量更新TBL_CASE_SIMPLE_BASIC
     * @param list
     */
    void batchUpdateSimpleBasic(List<TblCaseSimpleBasic> list);
}
