package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sfj.TblCaseCommonBasic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
* @author drh
* @description 针对表【TBL_CASE_COMMON_BASIC】的数据库操作Mapper
* @createDate 2022-11-02 09:15:46
* @Entity com.bdsoft.caseShare.entity.sfj.TblCaseCommonBasic
*/
@Repository
public interface TblCaseCommonBasicMapper extends BaseMapper<TblCaseCommonBasic> {

    /**
     * 查询指定案件类型（一般/简易）的需要推送司法局的案件信息
     * @param map 查询条件
     * @return List<PunishCaseInfo>
     */
    List<PunishCaseCommonInfo> selectInsertCaseInfo(Map<String,Object> map);

    Long countLegalReview(String caseNum);

    List<PunishCaseCommonInfo> selectInsertErroCaseInfo(Map<String,Object> map);

    void updateHistoryData();
}




