package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.mapper.TXyRecordsPunishSjtwMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface ExtractQuerySgsFrontService {
    /**
     * 查询前置机需要更新的案件的信息
     * @param gxsjBegin gxsj开始
     * @param zdList 总队下的单位nodeid
     * @param allowDaysOfSgs 处罚决定时间距今天的天数
     */
    List<PunishSgsCaseFeedback> getFrontList(String gxsjBegin, List<String> zdList, int allowDaysOfSgs);
}
