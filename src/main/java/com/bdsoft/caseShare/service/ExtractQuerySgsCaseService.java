package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;

import java.util.List;

/**
 * @author shiwei
 * @description 业务数据源service
 */
public interface ExtractQuerySgsCaseService {
    /**
     * 老处罚：查询T_XY_RECORDS_PUNISH_SJTW新增的案件
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsOld(Integer days);

    /**
     * 老处罚：查询T_XY_RECORDS_PUNISH_SJTW更新的案件数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsOld();


    /**
     * 网约车：查询T_XY_RECORDS_PUNISH_SJTW新增的案件
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsWyc(Integer days);

    /**
     * 网约车：查询T_XY_RECORDS_PUNISH_SJTW更新的案件数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsWyc();

    /**
     * 轨道：查询T_XY_RECORDS_PUNISH_SJTW新增的案件
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsGd(Integer days);

    /**
     * 轨道：查询T_XY_RECORDS_PUNISH_SJTW更新的案件数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsGd();


    /**
     * 新系统：查询T_XY_RECORDS_PUNISH_SJTW新增的案件
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgs();

    /**
     * 获取PUNISH_SGS_CASE_FEEDBACK的最新非空更新时间
     */
    String getLastUpdateDate();

    /**
     * 根据案件id查询feedback数据
     *
     * @param list
     * @return
     */
    List<PunishSgsCaseFeedback> getByCaseIds(List<String> list);

    /**
     * 查询前置机上还没有更新委里反馈状态或者委里显示还未取走的案件
     *
     * @return
     */
    List<PunishSgsCaseFeedback> getNotWlStatusList();

    /**
     * 查询前置机上还没有更新双公示反馈状态的案件
     *
     * @return
     */
    List<PunishSgsCaseFeedback> getNotSgsStatusList();

    /**
     * 获取组织机构中总队119下的机构nodeid(跟支队一个层级)
     * @return
     */
    List<String> getZdNodeIdList();

    /**
     * 查询案件在GXZFZD的双公示表信息
     * @param caseNum
     * @return
     */
    String selectGxzfzdSgsId(String caseNum);

    /**
     * 查询案件在punish_not_to_sgs_case表信息
     * @param caseNum
     * @return
     */
    String selectPunishNotToSgsCase(String caseNum);
}
