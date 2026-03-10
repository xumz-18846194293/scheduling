package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.vo.*;

import java.util.List;

/**
 * 交通部案件信息查询service
 */
public interface CaseJtbQueryService {
    /**
     * 查询推送交通部的配置参数
     *
     * @return
     */
    JtbCasePushConfigVo selectJtbConfig();

    /**
     * 根据案件id查询feedback数据
     *
     * @param list
     * @return
     */
    List<PunishJtbCaseFeedback> getByCaseIds(List<String> list);

    /**
     * 根据案件ID查询简易案件推送需要的信息
     *
     * @return List<CaseInfoVo>
     */
    List<CaseJtbInfoSimpleVo> getCaseSimpleInfo(List<String> caseidList);

    /**
     * 根据案件ID查询一般案件推送需要的信息DC0002
     *
     * @param caseidList 案件ID
     * @return List<CaseJtbInfoCommonDC0002Vo>
     */
    List<CaseJtbInfoCommonDC0002Vo> getCaseCommonInfo2(List<String> caseidList);

    /**
     * 根据案件ID查询一般案件推送需要的信息DC0003
     *
     * @param caseidList 案件ID
     * @return List<CaseJtbInfoCommonDC0003Vo>
     */
    List<CaseJtbInfoCommonDC0003Vo> getCaseCommonInfo3(List<String> caseidList);

    /**
     * 根据案件ID查询一般案件推送需要的信息DC0004
     *
     * @param caseidList 案件ID
     * @return List<CaseJtbInfoCommonDC0004Vo>
     */
    List<CaseJtbInfoCommonDC0004Vo> getCaseCommonInfo4(List<String> caseidList);

    /**
     * 手动拦截的案件中找出指定范围的
     *
     * @param list
     * @return
     */
    List<PunishNotToJtbCase> getNotToJtb(List<String> list);

    /**
     * 宽表的执法证号更新处罚案件
     */
    void INIT_ZFZH();

    /**
     * 获取JTB_CASE_PUSH_LIST的最新非空更新时间
     */
    String getLastUpdateDate();

    /**
     * 将反馈信息更新到PUNISH_JTB_CASE_FEEDBACK
     */
    void doFeedback();
}
