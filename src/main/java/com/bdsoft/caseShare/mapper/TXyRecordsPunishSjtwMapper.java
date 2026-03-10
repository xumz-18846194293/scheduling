package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.vo.SgsErrorFeedbackVo;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * @author shiwei
 */
@Repository
public interface TXyRecordsPunishSjtwMapper extends BaseMapper<TXyRecordsPunishSjtw> {
    /**
     * 老处罚系统：查询新增的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsCaseOld(Map<String, Object> map);

    /**
     * 老处罚系统：查询最新的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsCaseOld();

    /**
     * 网约车系统：查询新增的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsCaseWyc(Map<String, Object> map);

    /**
     * 网约车：查询最新的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsCaseWyc();

    /**
     * 轨道：查询新增的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsCaseGd(Map<String, Object> map);

    /**
     * 轨道：查询最新的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectUpdateSgsCaseGd();

    /**
     * 新系统：查询新增的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
    List<TXyRecordsPunishSjtw> selectInsertSgsCase();

    /**
     * 新系统：查询最新的T_XY_RECORDS_PUNISH_SJTW数据
     *
     * @return List<TXyRecordsPunishSjtw>
     */
//    List<TXyRecordsPunishSjtw> selectUpdateSgsCase();

    /**
     * 批量新增T_XY_RECORDS_PUNISH_SJTW
     *
     * @param list 数据
     */
    void batchInsert(List<TXyRecordsPunishSjtw> list);

    /**
     * 批量更新T_XY_RECORDS_PUNISH_SJTW
     *
     * @param list
     */
    void batchUpdate(List<TXyRecordsPunishSjtw> list);

    /**
     * 获取PUNISH_SGS_CASE_FEEDBACK的最新非空更新时间
     */
    String getLastUpdateDate();

    /**
     * 获取需要更新的前置机案件及双公示上传信息
     *
     * @param date1
     * @return
     */
    List<ZfxwLaxx> getFrontList(@Param("date1") String date1);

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

    List<SgsErrorFeedbackVo> getErrorInfo(List<String> list);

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
    String selectGxzfzdSgsId(@Param("caseNum") String caseNum);

    /**
     * 查询案件在punish_not_to_sgs_case表信息
     * @param caseNum
     * @return
     */
    String selectPunishNotToSgsCase(@Param("caseNum") String caseNum);
}
