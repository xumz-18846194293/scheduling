package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonComplain;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
* @author drh
* @description 针对表【TBL_CASE_COMMON_COMPLAIN】的数据库操作Mapper
* @createDate 2022-11-02 09:16:48
* @Entity com.bdsoft.caseShare.entity.sfj.TblCaseCommonComplain
*/
@Mapper
public interface TblCaseCommonComplainMapper extends BaseMapper<TblCaseCommonComplain> {

    List<Map> getsByGxsjsj(String tsdh);

    List<Map> queryComplainWorkOrder(String caseCode);
}




