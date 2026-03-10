package com.bdsoft.caseShare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.entity.jtb.TblGxJtbRecords;
import com.bdsoft.caseShare.vo.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author shiwei
 * @description 针对交通部共享需要的基础数据查询
 */
@Repository
public interface JtbQueryMapper extends BaseMapper<TblGxJtbRecords> {
    /**
     * 查询交通部配置
     *
     * @return
     */
    JtbCasePushConfigVo selectJtbConfig();

    /**
     * 获取JTB_CASE_PUSH_LIST的最新非空更新时间
     */
    String getLastUpdateDate();

    /**
     * 获取需要更新的前置机案件及交通部上传信息
     *
     * @param date1
     * @return
     */
    List<PunishJtbCaseFeedback> getFrontList(@Param("date1") String date1);

    /**
     * 根据案件id查询feedback数据
     *
     * @param list
     * @return
     */
    List<PunishJtbCaseFeedback> getByCaseIds(@Param("list") List<String> list);

    /**
     * 根据caseid查询交通部需要的简易案件信息
     *
     * @param list
     * @return
     */
    List<CaseJtbInfoSimpleVo> selectSimpleCaseInfoByIds(@Param("list") List<String> list);

    /**
     * 根据caseid查询交通部需要的普通案件信息
     *
     * @param list
     * @return
     */
    List<CaseJtbInfoCommonDC0002Vo> selectCommonCaseInfoByIds2(@Param("list") List<String> list);

    /**
     * 根据caseid查询交通部需要的普通案件信息
     *
     * @param list
     * @return
     */
    List<CaseJtbInfoCommonDC0003Vo> selectCommonCaseInfoByIds3(@Param("list") List<String> list);

    /**
     * 根据caseid查询交通部需要的普通案件信息
     *
     * @param list
     * @return
     */
    List<CaseJtbInfoCommonDC0004Vo> selectCommonCaseInfoByIds4(@Param("list") List<String> list);

    /**
     * 查询手动拦截推送给交通部的案件
     *
     * @return
     */
    List<PunishNotToJtbCase> selectNotToJtb();

    /**
     * 宽表的执法证号更新处罚案件
     */
    void INIT_ZFZH();

    /**
     * 不同案件ID的记录条数
     */
    List<JtbCountVo> selectCount(@Param("delFlag") String delFlag, @Param("resFlag") String resFlag, @Param("upFlag") String upFlag, @Param("interfaceTypeCode") String interfaceTypeCode);

    /**
     * 更新DC0001成功的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doSuccessFeedback1();

    /**
     * 更新DC0001失败的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doErrorFeedback1();
    /**
     * 更新DC0002成功的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doSuccessFeedback2();

    /**
     * 更新DC0002失败的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doErrorFeedback2();
    /**
     * 更新DC0003成功的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doSuccessFeedback3();

    /**
     * 更新DC0003失败的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doErrorFeedback3();
    /**
     * 更新DC0004成功的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doSuccessFeedback4();

    /**
     * 更新DC0004失败的信息到PUNISH_JTB_CASE_FEEDBACK
     */
    void doErrorFeedback4();
}




