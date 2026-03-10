package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonStaff;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author drh
* @description 针对表【TBL_CASE_COMMON_STAFF】的数据库操作Mapper
* @createDate 2022-11-02 09:19:07
* @Entity com.bdsoft.caseShare.entity.sfj.TblCaseCommonStaff
*/
@Repository
public interface TblCaseCommonStaffMapper extends BaseMapper<TblCaseCommonStaff> {
    /**
     * 批量新增TBL_CASE_common_staff
     * @param list
     */
    void batchInsertCommonStaff(List<TblCaseCommonStaff> list);
}




