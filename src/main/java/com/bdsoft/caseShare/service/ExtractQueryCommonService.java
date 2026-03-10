package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface ExtractQueryCommonService {
    /**
     * 查询TBL_CASE_COMMON_BASIC新增的案件主要信息
     * @return List<PunishCaseInfo>
     */
    List<PunishCaseCommonInfo> selectInsertCaseInfo();

    /**
     * @description: 查询推送司法局的错误数据
     * @author 徐明志
     * @date 2025/3/4 11:04
     * @version 1.0
     */
    List<PunishCaseCommonInfo> selectInsertErroCaseInfo(String erroMsg);
}
