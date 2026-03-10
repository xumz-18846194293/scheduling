package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;

import java.util.List;

/**
 * 交通部案件信息service
 */
public interface CaseJtbGxsjsjService {
    /**
     * 查询前置机需要更新的案件的信息
     * @param updateTimeBegin updateTime开始
     */
    List<PunishJtbCaseFeedback> getFrontList(String updateTimeBegin);
}
