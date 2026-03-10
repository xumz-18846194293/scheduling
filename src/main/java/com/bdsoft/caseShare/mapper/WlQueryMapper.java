package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.entity.wl.PunishWlCaseFeedback;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * @author shiwei
 * @description 针对委里处罚案件共享需要的基础数据查询
 */
@Repository
public interface WlQueryMapper {
    /**
     * 查询已办结且处罚决定时间在范围内的案件
     *
     * @param startDate 处罚决定时间起始时间
     * @param endDate   处罚决定时间结束时间
     */
    List<PunishWlCaseFeedback> getYbjList(@Param("startDate") String startDate, @Param("endDate") String endDate);

    /**
     * 查询新增的T_PENALTY_TEMPLATE数据
     *
     * @return List<TPenaltyTemplate>
     */
    List<TPenaltyTemplate> selectInsertWlCase(@Param("list") List<String> list);
}




