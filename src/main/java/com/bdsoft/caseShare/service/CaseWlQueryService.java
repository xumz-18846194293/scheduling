package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.wl.PunishWlCaseFeedback;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;

import java.util.List;

/**
 * 委里案件信息查询service
 */
public interface CaseWlQueryService {

    /**
     * 查询已办结且处罚决定时间在范围内的案件
     *
     * @param startDate 处罚决定时间起始时间
     * @param endDate   处罚决定时间结束时间
     * @return
     */
    List<PunishWlCaseFeedback> getYbjList(String startDate, String endDate);

    /**
     * 查询T_PENALTY_TEMPLATE新增的案件
     *
     * @return List<TPenaltyTemplate>
     */
    List<TPenaltyTemplate> selectInsertWl(List<String> list);
}
