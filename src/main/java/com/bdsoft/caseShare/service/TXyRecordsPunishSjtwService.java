package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.vo.SgsErrorFeedbackVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface TXyRecordsPunishSjtwService extends IService<TXyRecordsPunishSjtw> {

    void insert(TXyRecordsPunishSjtw tXyRecordsPunishSjtw) throws Exception;

    /**
     * 根据id查询
     *
     * @return
     */
    List<TXyRecordsPunishSjtw> getByCaseIds(List<String> list);

    List<SgsErrorFeedbackVo> getErrorInfo(List<String> list);
}
