package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;

import java.util.List;

/**
 * @author shiwei
 * @description 针对表【PUNISH_JTB_CASE_FEEDBACK(立案信息-双公示相关补充表)】的数据库操作Service
 * @createDate 2022-10-25 14:12:27
 */
public interface PunishJtbCaseFeedbackService extends IService<PunishJtbCaseFeedback> {

    /**
     * 根据案件ID获取feedback信息
     *
     * @return
     */
    List<PunishJtbCaseFeedback> getList(List<String> list);

    /**
     * 获取简易案件新需要推送的案件ID
     *
     * @return
     */
    List<String> getToAdd1(int limitNum);

    /**
     * 获取简易案件新需要推送的案件ID-推送失败需要重新推送的
     *
     * @return
     */
    List<String> getReToAdd1(int limitNum);

    /**
     * 获取一般案件DC0002新需要推送的案件ID
     *
     * @return
     */
    List<String> getToAdd2(int limitNum);

    /**
     * 获取一般案件新需要推送的案件ID-推送失败需要重新推送的
     *
     * @return
     */
    List<String> getReToAdd2(int limitNum);

    /**
     * 获取一般案件DC0003新需要推送的案件ID
     *
     * @return
     */
    List<String> getToAdd3(int limitNum);

    /**
     * 获取一般案件新需要推送的案件ID-推送失败需要重新推送的
     *
     * @return
     */
    List<String> getReToAdd3(int limitNum);

    /**
     * 获取一般案件DC0004新需要推送的案件ID
     *
     * @return
     */
    List<String> getToAdd4(int limitNum);

    /**
     * 获取一般案件新需要推送的案件ID-推送失败需要重新推送的
     *
     * @return
     */
    List<String> getReToAdd4(int limitNum);

    /**
     * 获取一般案件DC0005新需要推送的案件ID
     *
     * @return
     */
    List<String> getToAdd5(int limitNum);
}
