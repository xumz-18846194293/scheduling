package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonAssign;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
* @author drh
* @description 针对表【TBL_CASE_COMMON_ASSIGN】的数据库操作Mapper
* @createDate 2022-11-02 09:16:28
* @Entity com.bdsoft.caseShare.entity.sfj.TblCaseCommonAssign
*/
@Mapper
public interface TblCaseCommonAssignMapper extends BaseMapper<TblCaseCommonAssign> {

    List<Map> getsByGxsjsj(String id);
}




