package com.bdsoft.caseShare.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedbackHis;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.common.UpdateErrorVo;
import com.bdsoft.caseShare.service.*;
import com.bdsoft.caseShare.utils.CaseSgsCheckutil;
import com.bdsoft.caseShare.vo.SgsErrorFeedbackVo;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.service.ISysConfigService;
import com.bdsoft.system.service.ISysLogService;
import com.bdsoft.util.ApplicationContextUtil;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.ResultEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 上传双公示
 *
 * @author shiwei
 */
@RestController
@RequestMapping("/caseShare/sgs")
@Slf4j
public class CaseSjtwPunishController {

    @Autowired
    public ISysLogService iSysLogService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS操作
     */
    @Resource
    public ExtractQuerySgsCaseService extractQuerySgsCaseService;

    /**
     * GXZFZD的T_XY_RECORDS_PUNISH_SJTW操作
     */
    @Resource
    public TXyRecordsPunishSjtwService tXyRecordsPunishSjtwService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS的PUNISH_SGS_CASE_FEEDBACK操作
     */
    @Resource
    public PunishSgsCaseFeedbackService punishSgsCaseFeedbackService;

    @Resource
    public PunishSgsCaseFeedbackHisService punishSgsCaseFeedbackHisService;

    /**
     * 接口未配置时，默认推送自然日天数
     */
    @Value("${allowDaysOfSgs}")
    private Integer allowDaysOfSgs;

    /**
     * GXSJSJ操作
     */
    @Autowired
    private ExtractQuerySgsFrontService extractQuerySgsFrontService;

    /**
     * 推送数据到前置机
     *
     * @param
     * @return
     */
    @GetMapping("/toAdd")
    public ResultData toAdd() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行双公示案件共享-插入新增数据");
        log.setInterfaceNameUrl("/caseShare/sgs/toAdd");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            // 查询需要新增的数据
//            // 老处罚系统
//            List<TXyRecordsPunishSjtw> oldInsert = extractQuerySgsCaseService.selectInsertSgsOld(allowDaysOfSgs);
//            Console.log(new Date() + "====T_XY_RECORDS_PUNISH_SJTW待新增记录,老处罚系统 " + oldInsert.size() + " 条====");
//            // 网约车系统
//            List<TXyRecordsPunishSjtw> wycInsert = extractQuerySgsCaseService.selectInsertSgsWyc(allowDaysOfSgs);
//            Console.log(new Date() + "====T_XY_RECORDS_PUNISH_SJTW待新增记录,网约车系统 " + wycInsert.size() + " 条====");
//            // 轨道系统
//            List<TXyRecordsPunishSjtw> gdInsert = extractQuerySgsCaseService.selectInsertSgsGd(allowDaysOfSgs);
//            Console.log(new Date() + "====T_XY_RECORDS_PUNISH_SJTW待新增记录,轨道系统 " + gdInsert.size() + " 条====");
            // 新系统
            List<TXyRecordsPunishSjtw> newInsert = extractQuerySgsCaseService.selectInsertSgs();
            Console.log(new Date() + "====T_XY_RECORDS_PUNISH_SJTW待新增记录,协同办案系统 " + newInsert.size() + " 条====");

            List<TXyRecordsPunishSjtw> insertAll = new ArrayList<>();
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckResultVo checkRes;
//            List<CheckResultVo> checkNotPassOld = new ArrayList<>();
            List<CheckResultVo> checkNotPassGd = new ArrayList<>();
            List<CheckResultVo> checkNotPassWyc = new ArrayList<>();
            List<CheckResultVo> checkNotPassNew = new ArrayList<>();
            List<CheckResultVo> checkNotPass = new ArrayList<>();
//            if (oldInsert.size() > 0) {
//                for (TXyRecordsPunishSjtw tXyRecordsPunishSjtw : oldInsert) {
//                    try {
//                        tXyRecordsPunishSjtw = CaseSgsCheckutil.transformCfCflb(tXyRecordsPunishSjtw);
//                        checkRes = CaseSgsCheckutil.checkSgs(tXyRecordsPunishSjtw);
//                        if (checkRes.getCheckFlg()) {
//                            tXyRecordsPunishSjtwService.insert(tXyRecordsPunishSjtw);
//                            insertAll.add(tXyRecordsPunishSjtw);
//                        } else {
//                            checkRes.setCaseId(tXyRecordsPunishSjtw.getId());
//                            checkNotPassOld.add(checkRes);
//                        }
//                    } catch (Exception e) {
//                        updateErrorVo = new UpdateErrorVo();
//                        updateErrorVo.setCaseId(tXyRecordsPunishSjtw.getId());
//                        updateErrorVo.setMessage(e.getMessage());
//                        insertErrorAll.add(updateErrorVo);
//                        Console.log(new Date() + "=====T_XY_RECORDS_PUNISH_SJTW待新增记录,老处罚系统的该条数据插入失败:" + tXyRecordsPunishSjtw.getId() + "====");
//                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
//                        throw new Exception(e);
//                    }
//                }
//
//            }
//            if (wycInsert.size() > 0) {
//                for (TXyRecordsPunishSjtw tXyRecordsPunishSjtw : wycInsert) {
//                    try {
//                        tXyRecordsPunishSjtw = CaseSgsCheckutil.transformCfCflb(tXyRecordsPunishSjtw);
//                        checkRes = CaseSgsCheckutil.checkSgs(tXyRecordsPunishSjtw);
//                        if (checkRes.getCheckFlg()) {
//                            tXyRecordsPunishSjtwService.insert(tXyRecordsPunishSjtw);
//                            insertAll.add(tXyRecordsPunishSjtw);
//                        } else {
//                            checkRes.setCaseId(tXyRecordsPunishSjtw.getId());
//                            checkNotPassWyc.add(checkRes);
//                        }
//                    } catch (Exception e) {
//                        updateErrorVo = new UpdateErrorVo();
//                        updateErrorVo.setCaseId(tXyRecordsPunishSjtw.getId());
//                        updateErrorVo.setMessage(e.getMessage());
//                        insertErrorAll.add(updateErrorVo);
//                        Console.log(new Date() + "=====T_XY_RECORDS_PUNISH_SJTW待新增记录,网约车系统的该条数据插入失败:" + tXyRecordsPunishSjtw.getId() + "====");
//                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
//                        throw new Exception(e);
//                    }
//                }
//            }
//            if (gdInsert.size() > 0) {
//                for (TXyRecordsPunishSjtw tXyRecordsPunishSjtw : gdInsert) {
//                    try {
//                        tXyRecordsPunishSjtw = CaseSgsCheckutil.transformCfCflb(tXyRecordsPunishSjtw);
//                        checkRes = CaseSgsCheckutil.checkSgs(tXyRecordsPunishSjtw);
//                        if (checkRes.getCheckFlg()) {
//                            tXyRecordsPunishSjtwService.insert(tXyRecordsPunishSjtw);
//                            insertAll.add(tXyRecordsPunishSjtw);
//                        } else {
//                            checkRes.setCaseId(tXyRecordsPunishSjtw.getId());
//                            checkNotPassGd.add(checkRes);
//                        }
//                    } catch (Exception e) {
//                        updateErrorVo = new UpdateErrorVo();
//                        updateErrorVo.setCaseId(tXyRecordsPunishSjtw.getId());
//                        updateErrorVo.setMessage(e.getMessage());
//                        insertErrorAll.add(updateErrorVo);
//                        Console.log(new Date() + "=====T_XY_RECORDS_PUNISH_SJTW待新增记录,轨道系统的该条数据插入失败:" + tXyRecordsPunishSjtw.getId() + "====");
//                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
//                        throw new Exception(e);
//                    }
//                }
//            }
            if (newInsert.size() > 0) {
                for (TXyRecordsPunishSjtw tXyRecordsPunishSjtw : newInsert) {
                    try {
                        tXyRecordsPunishSjtw = CaseSgsCheckutil.transformCfCflb(tXyRecordsPunishSjtw);
                        checkRes = CaseSgsCheckutil.checkSgs(tXyRecordsPunishSjtw);
                        if (checkRes.getCheckFlg()) {
                            tXyRecordsPunishSjtwService.saveOrUpdate(tXyRecordsPunishSjtw);
                            insertAll.add(tXyRecordsPunishSjtw);
                        } else {
                            checkRes.setCaseId(tXyRecordsPunishSjtw.getId());
                            checkNotPassNew.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(tXyRecordsPunishSjtw.getId());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====T_XY_RECORDS_PUNISH_SJTW待新增记录,新系统的该条数据插入失败:" + tXyRecordsPunishSjtw.getId() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }
            /*// 保存需要新增的数据
            tXyRecordsPunishSjtwService.insertSimpleCase(insertAll);*/
            Console.log(new Date() + "====T_XY_RECORDS_PUNISH_SJTW待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + (newInsert.size()) + "条,其中新系统：" + newInsert.size() + "条,");
            if (checkNotPassWyc.size() > 0 || checkNotPassGd.size() > 0 || checkNotPassNew.size() > 0) {
//                checkNotPass.addAll(checkNotPassOld);
//                checkNotPass.addAll(checkNotPassWyc);
//                checkNotPass.addAll(checkNotPassGd);
                checkNotPass.addAll(checkNotPassNew);
                log.setContent("执行双公示案件共享" + content.toString() + "-以下数据(其中网约车系统：" + checkNotPassWyc.size() + "条,其中轨道系统：" + checkNotPassGd.size() + "条,其中新系统：" + checkNotPassNew.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content.toString() + ",无数据校验不通过。");
            }
            // 更新前置机状态
            List<PunishSgsCaseFeedback> exList = new ArrayList<>();
            PunishSgsCaseFeedback exOne;
            Date updateDate = new Date();
            // 更新成功
            if (insertAll.size() > 0) {
                for (TXyRecordsPunishSjtw one : insertAll) {
                    exOne = new PunishSgsCaseFeedback();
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
                    exOne = new PunishSgsCaseFeedback();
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
                for (CheckResultVo one : checkNotPassNew) {
                    exOne = new PunishSgsCaseFeedback();
                    exOne.setCaseId(one.getCaseId());
                    // 没有上传到前置机-校验没通过
                    exOne.setQzjStatus(2);
                    exOne.setUpdateDate(updateDate);
                    exOne.setQzjDesc(one.getCheckMsg());
                    exList.add(exOne);
                }
            }
            // 更新上传双公示状态
            punishSgsCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行双公示案件共享-插入新增数据成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("执行双公示案件共享-插入新增数据失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行双公示案件共享-插入新增数据失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 更新是否需要推送标识到分析研判库
     *
     * @return
     */
    @RequestMapping("needPush")
    public ResultData updateToAdd(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("执行双公示案件共享-更新need_push状态");
        log.setInterfaceNameUrl("/caseShare/sgs/needPush");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        List<PunishSgsCaseFeedback> frontList = new ArrayList<>();
        List<PunishSgsCaseFeedbackHis> hisList = new ArrayList<>();
        try {
            System.out.println("接口开始时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
            // 如果请求参数有配置天数
            String daysStr = request.getParameter("days");
            if (!StrUtil.isEmptyIfStr(daysStr)) {
                Integer days = Integer.parseInt(daysStr);
                log.setContent("启用url携带的参数days==" + days + "====");
                allowDaysOfSgs = days;
            } else {
                log.setContent("启用系统配置的参数参数allowDaysOfSgs==" + allowDaysOfSgs + "====");
            }
            // 推送处罚决定日期在xxx之后的案件
            LocalDate nowLocalDate = LocalDate.now();
            LocalDate startDate = nowLocalDate.plusDays(allowDaysOfSgs);
            log.setContent("执行双公示案件共享-插入新增数据(days=" + allowDaysOfSgs + "自然日)，当前日期" + nowLocalDate + "，处罚决定日期在" + startDate + "之后");
            if (!(allowDaysOfSgs != null && allowDaysOfSgs < 0)) {
                throw new Exception("执行双公示案件共享-插入新增数据，天数配置有误，allowDaysOfSgs==" + allowDaysOfSgs + "====");
            }
            Date now = new Date();
            //获取上一次同步的最新时间PUNISH_SGS_CASE_FEEDBACK
            String lastUpdateDate = extractQuerySgsCaseService.getLastUpdateDate();
            if (StrUtil.isEmpty(lastUpdateDate)) {
                lastUpdateDate = "2024-02-01 00:00:00";
            } else {
                lastUpdateDate = lastUpdateDate.substring(0, lastUpdateDate.indexOf("."));
            }
            log.setType("服务器实时对接，上次数据更新时间：" + lastUpdateDate);
            // 查找总队下的机构
            List<String> zdList = extractQuerySgsCaseService.getZdNodeIdList();
            Console.log(new Date() + "====总队下的机构nodeid：" + zdList.stream().collect(Collectors.joining(",")) + "====");
            // 查询zfxwlaxx表的Gxsj在lastUpdateDate之后的案件
            frontList = extractQuerySgsFrontService.getFrontList(lastUpdateDate, zdList, allowDaysOfSgs);
            Console.log(new Date() + "====ZFXW_LAXX待更新双公示上传信息案件" + frontList.size() + " 条====");
            List<String> caseList = frontList.stream().map(PunishSgsCaseFeedback::getCaseId).collect(Collectors.toList());
            // 查询feedback中已经有记录的案件
            List<PunishSgsCaseFeedback> hasList = new ArrayList<>();
            if (!CollectionUtil.isEmpty(caseList)) {
                // 分批处理，每批1000条
                int batchSize = 1000;
                hasList = new ArrayList<>();
                for (int i = 0; i < caseList.size(); i += batchSize) {
                    int endIndex = Math.min(i + batchSize, caseList.size());
                    List<String> subList = caseList.subList(i, endIndex);
                    List<PunishSgsCaseFeedback> batchResult = extractQuerySgsCaseService.getByCaseIds(subList);
                    if (batchResult != null) {
                        hasList.addAll(batchResult);
                    }
                }
            }
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK已经有记录的案件" + hasList.size() + " 条====");
            // 需要更新的案件resList
            if (!CollectionUtil.isEmpty(frontList)) {
                for (PunishSgsCaseFeedback frontOne : frontList) {
                    frontOne.setCreateDate(now);
                    frontOne.setUpdateDate(now);
                    if (!CollectionUtil.isEmpty(hasList)) {
                        for (PunishSgsCaseFeedback hasOne : hasList) {
                            if (frontOne.getCaseId().equals(hasOne.getCaseId())) {
                                frontOne.setCreateDate(hasOne.getCreateDate());
                            }
                        }
                    }
                }
            }
            if (!CollectionUtil.isEmpty(hasList)) {
                for (PunishSgsCaseFeedback hasOne : hasList) {
                    PunishSgsCaseFeedbackHis his = new PunishSgsCaseFeedbackHis();
                    BeanUtils.copyProperties(hasOne, his);
                    his.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                    hisList.add(his);
                }
            }
            punishSgsCaseFeedbackService.saveOrUpdateBatch(frontList);
            punishSgsCaseFeedbackHisService.saveOrUpdateBatch(hisList);
            log.setContent("执行双公示案件共享-更新need_push状态成功");
            log.setDataCount(frontList.size());
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK已经更新" + frontList.size() + " 条====");
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK_HIS已经更新" + hisList.size() + " 条====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行双公示案件共享-更新need_push状态成功");
        } catch (Exception e) {
            e.printStackTrace();
            for (PunishSgsCaseFeedback one : frontList) {
                Console.log(one.getCaseId());
                Console.log(JSONUtil.toJsonStr(one));
            }
            for (PunishSgsCaseFeedbackHis one : hisList) {
                Console.log(one.getId());
                Console.log(JSONUtil.toJsonStr(one));
            }
            log.setContent("执行双公示案件共享-更新need_push状态失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行双公示案件共享-更新need_push状态失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 更新反馈结果到分析研判库
     */
    @RequestMapping("feedback")
    public ResultData updateFeedBack() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行双公示案件共享-更新双公示反馈状态");
        log.setInterfaceNameUrl("/caseShare/sgs/feedback");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            System.out.println("接口开始时间=" + DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"));
            Date now = new Date();
            //PUNISH_SGS_CASE_FEEDBACK待更新委里反馈信息wlStatus
            List<PunishSgsCaseFeedback> needUpdateListWl = extractQuerySgsCaseService.getNotWlStatusList();
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK待更新委里反馈信息的案件" + needUpdateListWl.size() + " 条====");
            //PUNISH_SGS_CASE_FEEDBACK待更新经信局反馈信息sgsStatus
            List<PunishSgsCaseFeedback> needUpdateListSgs = extractQuerySgsCaseService.getNotSgsStatusList();
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK待更新经信局反馈信息的案件" + needUpdateListSgs.size() + " 条====");
            // 查询这些案件在前置机的状态
            List<String> caseListWl = needUpdateListWl.stream().map(PunishSgsCaseFeedback::getCaseId).collect(Collectors.toList());
            List<String> caseListSgs = needUpdateListSgs.stream().map(PunishSgsCaseFeedback::getCaseId).collect(Collectors.toList());
            List<TXyRecordsPunishSjtw> gxzfzdList = tXyRecordsPunishSjtwService.getByCaseIds(caseListWl);
            // 查询前置机反馈表中记录
            List<SgsErrorFeedbackVo> errorList = tXyRecordsPunishSjtwService.getErrorInfo(caseListSgs);

            // 需要更新的案件resList
            if (!CollectionUtil.isEmpty(needUpdateListWl)) {
                for (PunishSgsCaseFeedback needOne : needUpdateListWl) {
                    if (!CollectionUtil.isEmpty(gxzfzdList)) {
                        for (TXyRecordsPunishSjtw gxzfzdOne : gxzfzdList) {
                            if (needOne.getCaseId().equals(gxzfzdOne.getId())) {
                                if ("1".equals(gxzfzdOne.getIsFlag())) {
                                    needOne.setWlStatus(1);
                                } else {
                                    needOne.setWlStatus(2);
                                }
                            }
                        }
                    }
                }
            }
            if (!CollectionUtil.isEmpty(needUpdateListSgs)) {
                for (PunishSgsCaseFeedback needOne : needUpdateListSgs) {
                    if (!CollectionUtil.isEmpty(errorList)) {
                        for (SgsErrorFeedbackVo errorOne : errorList) {
                            if (needOne.getCfWsh().replace("【", "〔").replace("】", "〕").equals(errorOne.getCfWsh())) {
                                needOne.setSgsStatus(2);
                                needOne.setSgsDesc(errorOne.getErrorMeg());
                            } else {
                                needOne.setSgsStatus(1);
                            }
                        }
                    }
                }
            }
            punishSgsCaseFeedbackService.saveOrUpdateBatch(needUpdateListWl);
            punishSgsCaseFeedbackService.saveOrUpdateBatch(needUpdateListSgs);
            log.setContent("执行双公示案件共享-更新经信局委里反馈状态成功，合计" + (needUpdateListWl.size() + needUpdateListSgs.size()) + "条,其中，更新委里反馈信息" + needUpdateListWl.size() + "条，更新经信局反馈信息" + needUpdateListSgs.size() + "条");
            log.setDataCount(needUpdateListWl.size() + needUpdateListSgs.size());
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK已经更新委里反馈信息" + needUpdateListWl.size() + " 条====");
            Console.log(new Date() + "====PUNISH_SGS_CASE_FEEDBACK已经更新经信局反馈信息" + needUpdateListSgs.size() + " 条====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行双公示案件共享-更新经信局委里反馈状态成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("执行双公示案件共享-更新经信局委里反馈状态失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行双公示案件共享-更新经信局委里反馈状态失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /*
     * 定时任务1：双公示案件推送至前置机
     * */
    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAddSgs");
            log.info("…………开始执行双公示案件共享-插入新增数据………" + url);
            Console.log("…………开始执行双公示案件共享-插入新增数据………" + url);
            HttpUtil.get(url);
        });
    }

    /*
     * 定时任务2：从前置机获取执法行为-立案信息表中的Sgsajsc，更新需要上传到双公示的标识到分析研判库
     * */
    public void timedTask2() {
        Console.log("……执行双公示案件共享—获取是否上传标识定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("needPush");
        Console.log("执行双公示案件共享—获取是否上传标识获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }

    /*
     * 定时任务3：从前置机获取双公示案件上传后的反馈字段is_flag，更新反馈状态到分析研判库
     * */
    public void timedTask3() {
        Console.log("……执行双公示案件共享—更新双公示反馈状态到分析研判库定时任务调用…………" + DateUtil.now());

        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");
        String url = myiSysConfigService.getValueforName("feedback");
        Console.log("执行双公示案件共享—更新双公示反馈状态到分析研判库获取接口链接==" + url);
        String result1 = HttpUtil.get(url);
    }
}
