package com.bdsoft.caseShare.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.caseShare.entity.wl.PunishWlCaseFeedback;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.common.UpdateErrorVo;
import com.bdsoft.caseShare.service.CaseJtbQueryService;
import com.bdsoft.caseShare.service.CaseWlQueryService;
import com.bdsoft.caseShare.service.PunishWlCaseFeedbackService;
import com.bdsoft.caseShare.service.TPenaltyTemplateService;
import com.bdsoft.caseShare.utils.CaseWlCheckutil;
import com.bdsoft.caseShare.utils.Dateutil;
import com.bdsoft.caseShare.vo.JtbCasePushConfigVo;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 上传给委里作出处罚决定书的结案归档的案件
 *
 * @author shiwei
 */
@RestController
@RequestMapping("/caseShare/wl")
@Slf4j
public class CaseWlPunishController {

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS操作
     */
    @Autowired
    private CaseJtbQueryService caseJtbQueryService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS操作
     */
    @Autowired
    public CaseWlQueryService caseWlQueryService;

    /**
     * GXZFZD的T_PENALTY_TEMPLATE操作
     */
    @Autowired
    public TPenaltyTemplateService tPenaltyTemplateService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS的PUNISH_WL_CASE_FEEDBACK操作
     */
    @Autowired
    public PunishWlCaseFeedbackService punishWlCaseFeedbackService;

    /**
     * 推送数据到前置机
     *
     * @param request
     * @return
     */
    @GetMapping("/toAdd")
    public ResultData toAdd(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("执行委里处罚案件共享-插入新增数据");
        log.setInterfaceNameUrl("/caseShare/wl/toAdd");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            // 查询还未推送到前置机的案件
            QueryWrapper<PunishWlCaseFeedback> queryWrapper = new QueryWrapper<>();
            queryWrapper.isNull("QZJ_STATUS");
            List<PunishWlCaseFeedback> list = punishWlCaseFeedbackService.list(queryWrapper);
            List<String> caseidList = list.stream().map(PunishWlCaseFeedback::getCaseId).collect(Collectors.toList());
            // 根据配置的推送案件数，获取新需要推送的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            if (!CollectionUtil.isEmpty(caseidList) && caseidList.size() > config.getLimitNum()) {
                caseidList = caseidList.subList(0, config.getLimitNum());
            }
            Date now = new Date();
            // 查询需要新增的数据
            List<TPenaltyTemplate> newInsert = caseWlQueryService.selectInsertWl(caseidList);
            Console.log(new Date() + "====T_PENALTY_TEMPLATE待新增记录 " + newInsert.size() + " 条====");

            List<TPenaltyTemplate> insertAll = new ArrayList<>();
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckResultVo checkRes;
            List<CheckResultVo> checkNotPass = new ArrayList<>();

            if (newInsert.size() > 0) {
                for (TPenaltyTemplate tPenaltyTemplate : newInsert) {
                    try {
                        tPenaltyTemplate.setCjsj(now);
                        tPenaltyTemplate.setGxsj(now);
                        tPenaltyTemplate.setDelFlag(2);
                        checkRes = CaseWlCheckutil.checkWl(tPenaltyTemplate);
                        if (checkRes.getCheckFlg()) {
                            tPenaltyTemplateService.saveOrUpdate(tPenaltyTemplate);
                            insertAll.add(tPenaltyTemplate);
                        } else {
                            checkRes.setCaseId(tPenaltyTemplate.getId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(tPenaltyTemplate.getId());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====T_PENALTY_TEMPLATE待新增记录,该条数据插入失败:" + tPenaltyTemplate.getId() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }
            // 保存需要新增的数据
            Console.log(new Date() + "====T_PENALTY_TEMPLATE待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + (newInsert.size()) + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行委里处罚案件共享插入新增数据" + content.toString() + "-以下数据(其中新系统：" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content.toString() + ",无数据校验不通过。");
            }
            // 更新前置机状态
            List<PunishWlCaseFeedback> exList = new ArrayList<>();
            PunishWlCaseFeedback exOne;
            Date updateDate = new Date();
            // 更新成功
            if (insertAll.size() > 0) {
                for (TPenaltyTemplate one : insertAll) {
                    exOne = new PunishWlCaseFeedback();
                    exOne.setCaseId(one.getId());
                    // 已经上传到前置机
                    exOne.setQzjStatus(1);
                    exOne.setUpdateDate(updateDate);
                    exList.add(exOne);
                }
            }
            // 更新失败
            if (insertErrorAll.size() > 0) {
                for (UpdateErrorVo one : insertErrorAll) {
                    exOne = new PunishWlCaseFeedback();
                    exOne.setCaseId(one.getCaseId());
                    // 上传到前置机insert失败
                    exOne.setQzjStatus(2);
                    exOne.setQzjDesc(one.getMessage());
                    exOne.setUpdateDate(updateDate);
                    exList.add(exOne);
                }
            }
            // 校验没通过
            if (checkNotPass.size() > 0) {
                for (CheckResultVo one : checkNotPass) {
                    exOne = new PunishWlCaseFeedback();
                    exOne.setCaseId(one.getCaseId());
                    // 没有上传到前置机-校验没通过
                    exOne.setQzjStatus(2);
                    exOne.setUpdateDate(updateDate);
                    exOne.setQzjDesc(one.getCheckMsg());
                    exList.add(exOne);
                }
            }
            // 更新上传前置机状态
            punishWlCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行委里处罚案件共享-插入新增数据成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("执行委里处罚案件共享-插入新增数据失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行委里处罚案件共享-插入新增数据失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 更新2024-01-01年到上个月月底有处罚决定时间且结案归档的案件到待推送表
     *
     * @return
     */
    @RequestMapping("needPush")
    public ResultData updateToAdd() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行委里处罚案件共享-更新需要推送的案件");
        log.setInterfaceNameUrl("/caseShare/wl/needPush");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            System.out.println("接口开始时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
            Date now = new Date();
            // 处罚决定开始日期
            String startDateStr = "20240101" + "000000";
            // 处罚决定结束日期：上个月末
            String endDateStr = Dateutil.getLastMonthEndDay() + "235959";

            // 查询2024-01-01之后到上个月月底全部已结案归档、有处罚决定时间的案件
            List<PunishWlCaseFeedback> list = caseWlQueryService.getYbjList(startDateStr, endDateStr);
            Console.log(new Date() + "====需要推送给委里的案件" + list.size() + " 条====");

            // 需要更新的案件resList
            if (!CollectionUtil.isEmpty(list)) {
                for (PunishWlCaseFeedback allOne : list) {
                    allOne.setCreateDate(now);
                    allOne.setUpdateDate(now);
                }
            }
            punishWlCaseFeedbackService.saveOrUpdateBatch(list);
            log.setContent("执行委里处罚案件共享-更新需要推送的案件成功");
            log.setDataCount(list.size());
            Console.log(new Date() + "====PUNISH_WL_CASE_FEEDBACK已经更新" + list.size() + " 条====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行委里处罚案件共享-更新需要推送的案件成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("执行委里处罚案件共享-更新需要推送的案件失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行委里处罚案件共享-更新需要推送的案件失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /*
     * 定时任务1：推送给委里的案件至前置机
     * */
    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAddWl");
            log.info("…………开始执行委里处罚案件共享-插入新增数据………" + url);
            Console.log("…………开始执行委里处罚案件共享-插入新增数据………" + url);
            HttpUtil.get(url);
        });
    }

    /*
     * 定时任务2：更新需要推送给委里的案件
     * */
    public void timedTask2() {
        Console.log("……执行委里处罚案件共享—更新需要推送给委里的案件定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("needPushWl");
        Console.log("执行委里处罚案件共享—更新需要推送给委里的案件获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }
}
