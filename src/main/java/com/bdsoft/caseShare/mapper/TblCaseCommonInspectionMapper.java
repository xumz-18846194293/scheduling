package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonInspection;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
* @author drh
* @description 针对表【TBL_CASE_COMMON_INSPECTION】的数据库操作Mapper
* @createDate 2022-11-02 09:18:05
* @Entity com.bdsoft.caseShare.entity.sfj.TblCaseCommonInspection
*/
@Mapper
public interface TblCaseCommonInspectionMapper extends BaseMapper<TblCaseCommonInspection> {

    List<Map> getxcjcByGxsjsj(String id);
}




