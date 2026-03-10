package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedbackHis;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author shiwei
* @description 针对表【PUNISH_CASE_INFO_EX(立案信息补充表)】的数据库操作Mapper
* @createDate 2022-10-25 14:12:27
* @Entity com.bdsoft.caseShare.entity.PunishCaseInfoEx
*/
@Repository
public interface PunishSgsCaseFeedbackHisMapper extends BaseMapper<PunishSgsCaseFeedbackHis> {
    /**
     * 新增案件
     * @param list
     */
    void batchInsert(List<PunishSgsCaseFeedbackHis> list);
    /**
     * 更新update_time
     */
    void batchUpdateUpdateTime(List<PunishSgsCaseFeedbackHis> list);
}




