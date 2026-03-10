package com.bdsoft.caseShare.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.caseShare.entity.jtb.JtbYsb;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.entity.jtb.TblGxJtbRecords;
import com.bdsoft.caseShare.model.common.UpdateErrorVo;
import com.bdsoft.caseShare.model.jtb.*;
import com.bdsoft.caseShare.service.*;
import com.bdsoft.caseShare.utils.*;
import com.bdsoft.caseShare.vo.*;
import com.bdsoft.dataTransformation.codeTable.entity.WfxwWfqx;
import com.bdsoft.laxxGpsZh.entity.ZfxwLaxx;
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

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/caseShare/jtb")
@Slf4j
public class CaseJtbController {
    @Autowired
    public ISysLogService iSysLogService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS操作
     */
    @Autowired
    private CaseJtbQueryService caseJtbQueryService;

    /**
     * Gxsjsj操作
     */
    @Autowired
    private CaseJtbGxsjsjService caseJtbGxsjsjService;

    /**
     * AP_DEV_JTW_DATA_ANALYSIS的PUNISH_JTB_CASE_FEEDBACK操作
     */
    @Autowired
    private PunishJtbCaseFeedbackService punishJtbCaseFeedbackService;

    /**
     * GXZFZD的TBL_GX_JTB_RECORDS操作
     */
    @Autowired
    private TblGxJtbRecordsService tblGxJtbRecordsService;

    @Resource
    private JtbYsbService jtbYsbService;

    @Resource
    private ZfxwLaxx1Service zfxwLaxx1Service;

    @Resource
    private WfxwWfqx1Service wfxwWfqx1Service;

    /**
     * 更新需要推送的记录到分析研判库
     *
     * @return
     */
    @RequestMapping("needPush")
    public ResultData updateToAdd() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享-同步需要推送的案件");
        log.setInterfaceNameUrl("/caseShare/jtb/needPush");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            Console.log(new Date() + "====接口开始时间====");
            Date now = new Date();
            //获取上一次同步的最新时间PUNISH_JTB_CASE_FEEDBACK
            String lastUpdateDate = caseJtbQueryService.getLastUpdateDate();
            if (StrUtil.isEmpty(lastUpdateDate)) {
                lastUpdateDate = "2023-12-01 00:00:00";
            } else {
//                lastUpdateDate = lastUpdateDate.substring(0, lastUpdateDate.indexOf("."));
            }
            Console.log("====服务器实时对接，上次数据更新时间：" + lastUpdateDate + "====");
            // 查询jtb_case_push_list表的update_time在lastUpdateDate之后的案件
            List<PunishJtbCaseFeedback> frontList1 = caseJtbGxsjsjService.getFrontList(lastUpdateDate);
            Console.log(new Date() + "====JTB_CASE_PUSH_LIST待更新交通部上传信息案件" + frontList1.size() + " 条====");
            // 查询feedback中已经有记录的案件
            List<PunishJtbCaseFeedback> hasList = punishJtbCaseFeedbackService.list();
            List<PunishJtbCaseFeedback> frontList = new ArrayList();
            List<PunishJtbCaseFeedback> frontHasList = new ArrayList();
            if (!CollectionUtil.isEmpty(frontList1) && !CollectionUtil.isEmpty(hasList)) {
                for (PunishJtbCaseFeedback obj2 : frontList1) {
                    if (hasList.stream().anyMatch(obj1 -> obj1.getCaseId().equals(obj2.getCaseId()))) {
                        frontHasList.add(obj2);
                    } else {
                        frontList.add(obj2);
                    }
                }
            }
            Console.log(new Date() + "====JTB_CASE_PUSH_LIST待更新交通部上传信息案件（需要过滤的案件）" + frontHasList.size() + " 条====");
            Console.log(new Date() + "====JTB_CASE_PUSH_LIST待更新交通部上传信息案件（过滤已经同步的案件）" + frontList.size() + " 条====");
//            if (hasList.size() > 0) {
//                throw new Exception("待新增PUNISH_JTB_CASE_FEEDBACK的案件存在已经同步过的：" + hasList.toString());
//            }
            // 需要更新的案件resList
            if (!CollectionUtil.isEmpty(frontList)) {
                for (PunishJtbCaseFeedback frontOne : frontList) {
                    frontOne.setCreateDate(now);
                    frontOne.setUpdateDate(now);
                }
            }
            punishJtbCaseFeedbackService.saveBatch(frontList);
            // 执法证号更新
            caseJtbQueryService.INIT_ZFZH();
            log.setDataCount(frontList.size());
            Console.log(new Date() + "====PUNISH_JTB_CASE_FEEDBACK已经更新" + frontList.size() + " 条====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-同步需要推送的案件成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setContent("执行交通部案件共享-同步需要推送的案件失败：" + e.getMessage());
            log.setCode(ResultEnum.FAIL.getCode());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-同步需要推送的案件失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 简易案件DC0001推送至前置机
     * (符合简易程序的案件办理结果信息)
     *
     * @return
     */
    @GetMapping("/toAdd1")
    public ResultData toAdd1() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toAdd1");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-推送新的简易案件DC0001到前置机");
            // 根据配置的推送案件数，获取新需要推送的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getToAdd1(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoSimpleVo> list = caseJtbQueryService.getCaseSimpleInfo(caseIdList);

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            SimpleCase simpleCaseOne;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoSimpleVo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setIllegalActivitiesCode(jtbWfxwInfoVo.getJtbWfxwbm());
                        one.setIllegalActivities(jtbWfxwInfoVo.getJtbWfxw());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理立案依据wftk，处罚依据cftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getWftk())) {
                            one.setLayj(wfxwWfqx.getWftk());
                        }
                        if (StrUtil.isNotBlank(wfxwWfqx.getCftk())) {
                            one.setCfYj(wfxwWfqx.getCftk());
                        }
                        // 如果从案件本身职权，交通部编码对应的名称获取到的都是空，使用
                        if (StrUtil.isBlankIfStr(one.getIllegalActivities())) {
                            one.setIllegalActivities(wfxwWfqx.getPowerName());
                        }
                        // 组装DC0001的data
                        simpleCaseOne = CaseJtbSimpleCheckutil.getSimpleCase(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(simpleCaseOne.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0001");
                            insertOne.setInterfaceType("简易案件");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(simpleCaseOne));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-推送新的简易案件DC0001到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0001QzjStatus(1);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc(one.getMessage());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc(one.getCheckMsg());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc("手动拦截：" + one.getReason());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-推送新的简易案件DC0001到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-推送新的简易案件DC0001到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-推送新的简易案件DC0001到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 简易案件DC0001推送至前置机-更新
     * (符合简易程序的案件办理结果信息)
     *
     * @return
     */
    @GetMapping("/toReAdd1")
    public ResultData toReAdd1() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toReAdd1");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-更新推送失败的简易案件DC0001到前置机");
            // 根据配置的推送案件数，获取交通部反馈失败的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getReToAdd1(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoSimpleVo> list = caseJtbQueryService.getCaseSimpleInfo(caseIdList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0001前置机案件数:" + list.size() + "条====");

            // 查询这些案件已经推送过的记录
            List<TblGxJtbRecords> needDelList = tblGxJtbRecordsService.getByIds(caseIdList, "DC0001");
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0001删除前置机案件数:" + needDelList.size() + "条====");

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            SimpleCase simpleCaseOne;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoSimpleVo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setIllegalActivitiesCode(jtbWfxwInfoVo.getJtbWfxwbm());
                        one.setIllegalActivities(jtbWfxwInfoVo.getJtbWfxw());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理立案依据wftk，处罚依据cftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getWftk())) {
                            one.setLayj(wfxwWfqx.getWftk());
                        }
                        if (StrUtil.isNotBlank(wfxwWfqx.getCftk())) {
                            one.setCfYj(wfxwWfqx.getCftk());
                        }
                        // 如果从案件本身职权，交通部编码对应的名称获取到的都是空，使用
                        if (StrUtil.isBlankIfStr(one.getIllegalActivities())) {
                            one.setIllegalActivities(wfxwWfqx.getPowerName());
                        }
                        // 组装DC0001的data
                        simpleCaseOne = CaseJtbSimpleCheckutil.getSimpleCase(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(simpleCaseOne.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0001");
                            insertOne.setInterfaceType("简易案件");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(simpleCaseOne));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            for (TblGxJtbRecords delOne : needDelList) {
                                if (insertOne.getCaseId().equals(delOne.getCaseId())) {
                                    delOne.setDelFlag("1");
                                    tblGxJtbRecordsService.updateById(delOne);
                                }
                            }
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-更新推送失败的简易案件DC0001到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0001QzjStatus(1);
                                exOne.setDc0001JtbStatus(null);
                                exOne.setDc0001JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc(one.getMessage());
                                exOne.setDc0001JtbStatus(null);
                                exOne.setDc0001JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc(one.getCheckMsg());
                                exOne.setDc0001JtbStatus(null);
                                exOne.setDc0001JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0001QzjStatus(2);
                                exOne.setDc0001QzjDesc("手动拦截：" + one.getReason());
                                exOne.setDc0001JtbStatus(null);
                                exOne.setDc0001JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0001成功案件数:" + insertAll.size() + "条====");

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-更新推送失败的简易案件DC0001到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-更新推送失败的简易案件DC0001到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-更新推送失败的简易案件DC0001到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件推送至前置机DC0002
     * (已完成立案办理操作的案件信息数)
     *
     * @return
     */
    @GetMapping("/toAdd2")
    public ResultData toAdd2() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toAdd2");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-推送新的一般案件DC0002到前置机");
            // 根据配置的推送案件数，获取新需要推送的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getToAdd2(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0002Vo> list = caseJtbQueryService.getCaseCommonInfo2(caseIdList);

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseLaxx2 commonCaseLaxx2;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0002Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setIllegalActivitiesCode(jtbWfxwInfoVo.getJtbWfxwbm());
                        one.setIllegalActivities(jtbWfxwInfoVo.getJtbWfxw());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理立案依据wftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getWftk())) {
                            one.setLayj(wfxwWfqx.getWftk());
                        }
                        // 如果从案件本身职权，交通部编码对应的名称获取到的都是空，使用
                        if (StrUtil.isBlankIfStr(one.getIllegalActivities())) {
                            one.setIllegalActivities(wfxwWfqx.getPowerName());
                        }
                        // 组装DC0002的data
                        commonCaseLaxx2 = CaseJtbCommonCheckutil2.getCommonCase2(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseLaxx2.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0002");
                            insertOne.setInterfaceType("普通案件-立案信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseLaxx2));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-推送新的一般案件DC0002到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0002QzjStatus(1);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc(one.getMessage());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc(one.getCheckMsg());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc("手动拦截：" + one.getReason());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-推送新的一般案件DC0002到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-推送新的一般案件DC0002到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-推送新的一般案件DC0002到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件DC0002推送至前置机-更新
     * (符合简易程序的案件办理结果信息)
     *
     * @return
     */
    @GetMapping("/toReAdd2")
    public ResultData toReAdd2() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toReAdd2");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0002到前置机");
            // 根据配置的推送案件数，获取交通部反馈失败的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getReToAdd2(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0002Vo> list = caseJtbQueryService.getCaseCommonInfo2(caseIdList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0002前置机案件数:" + list.size() + "条====");

            // 查询这些案件已经推送过的记录
            List<TblGxJtbRecords> needDelList = tblGxJtbRecordsService.getByIds(caseIdList, "DC0002");
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0002删除前置机案件数:" + needDelList.size() + "条====");

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseLaxx2 commonCaseLaxx2;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0002Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setIllegalActivitiesCode(jtbWfxwInfoVo.getJtbWfxwbm());
                        one.setIllegalActivities(jtbWfxwInfoVo.getJtbWfxw());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理立案依据wftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getWftk())) {
                            one.setLayj(wfxwWfqx.getWftk());
                        }
                        // 如果从案件本身职权，交通部编码对应的名称获取到的都是空，使用
                        if (StrUtil.isBlankIfStr(one.getIllegalActivities())) {
                            one.setIllegalActivities(wfxwWfqx.getPowerName());
                        }
                        // 组装DC0002的data
                        commonCaseLaxx2 = CaseJtbCommonCheckutil2.getCommonCase2(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseLaxx2.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0002");
                            insertOne.setInterfaceType("普通案件-立案信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseLaxx2));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            for (TblGxJtbRecords delOne : needDelList) {
                                if (insertOne.getCaseId().equals(delOne.getCaseId())) {
                                    delOne.setDelFlag("1");
                                    tblGxJtbRecordsService.updateById(delOne);
                                }
                            }
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0002到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0002QzjStatus(1);
                                exOne.setDc0002JtbStatus(null);
                                exOne.setDc0002JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc(one.getMessage());
                                exOne.setDc0002JtbStatus(null);
                                exOne.setDc0002JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc(one.getCheckMsg());
                                exOne.setDc0002JtbStatus(null);
                                exOne.setDc0002JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0002QzjStatus(2);
                                exOne.setDc0002QzjDesc("手动拦截：" + one.getReason());
                                exOne.setDc0002JtbStatus(null);
                                exOne.setDc0002JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0002成功案件数:" + insertAll.size() + "条====");

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0002到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0002到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0002到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件推送至前置机DC0003
     * (已经出具案件处罚决定的案件信息)
     *
     * @return
     */
    @GetMapping("/toAdd3")
    public ResultData toAdd3() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toAdd3");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-推送新的一般案件DC0003到前置机");
            // 根据配置的推送案件数，获取新需要推送的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getToAdd3(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0003Vo> list = caseJtbQueryService.getCaseCommonInfo3(caseIdList);

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseCfjdxx3 commonCaseCfjdxx3;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0003Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理处罚依据cftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getCftk())) {
                            one.setCfYj(wfxwWfqx.getCftk());
                        }
                        // 组装DC0003的data
                        commonCaseCfjdxx3 = CaseJtbCommonCheckutil3.getCommonCase3(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseCfjdxx3.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0003");
                            insertOne.setInterfaceType("普通案件-处罚决定信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseCfjdxx3));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-推送新的一般案件DC0003到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0003QzjStatus(1);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc(one.getMessage());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc(one.getCheckMsg());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc("手动拦截：" + one.getReason());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-推送新的一般案件DC0003到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-推送新的一般案件DC0003到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-推送新的一般案件DC0003到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件DC0003推送至前置机-更新
     * (符合简易程序的案件办理结果信息)
     *
     * @return
     */
    @GetMapping("/toReAdd3")
    public ResultData toReAdd3() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toReAdd3");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0003到前置机");
            // 根据配置的推送案件数，获取交通部反馈失败的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getReToAdd3(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0003Vo> list = caseJtbQueryService.getCaseCommonInfo3(caseIdList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0003前置机案件数:" + list.size() + "条====");

            // 查询这些案件已经推送过的记录
            List<TblGxJtbRecords> needDelList = tblGxJtbRecordsService.getByIds(caseIdList, "DC0003");
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0003删除前置机案件数:" + needDelList.size() + "条====");

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseCfjdxx3 commonCaseCfjdxx3;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0003Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 处理处罚依据cftk
                        WfxwWfqx wfxwWfqx = getWfxwInfo(one.getCaseNum());
                        if (StrUtil.isNotBlank(wfxwWfqx.getCftk())) {
                            one.setCfYj(wfxwWfqx.getCftk());
                        }
                        // 组装DC0003的data
                        commonCaseCfjdxx3 = CaseJtbCommonCheckutil3.getCommonCase3(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseCfjdxx3.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0003");
                            insertOne.setInterfaceType("普通案件-处罚决定信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseCfjdxx3));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            for (TblGxJtbRecords delOne : needDelList) {
                                if (insertOne.getCaseId().equals(delOne.getCaseId())) {
                                    delOne.setDelFlag("1");
                                    tblGxJtbRecordsService.updateById(delOne);
                                }
                            }
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0003到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0003QzjStatus(1);
                                exOne.setDc0003JtbStatus(null);
                                exOne.setDc0003JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc(one.getMessage());
                                exOne.setDc0003JtbStatus(null);
                                exOne.setDc0003JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc(one.getCheckMsg());
                                exOne.setDc0003JtbStatus(null);
                                exOne.setDc0003JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0003QzjStatus(2);
                                exOne.setDc0003QzjDesc("手动拦截：" + one.getReason());
                                exOne.setDc0003JtbStatus(null);
                                exOne.setDc0003JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0003成功案件数:" + insertAll.size() + "条====");

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0003到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0003到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0003到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件DC0004推送至前置机-更新
     * (符合简易程序的案件办理结果信息)
     *
     * @return
     */
    @GetMapping("/toReAdd4")
    public ResultData toReAdd4() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toReAdd4");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0004到前置机");
            // 根据配置的推送案件数，获取交通部反馈失败的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getReToAdd4(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0004Vo> list = caseJtbQueryService.getCaseCommonInfo4(caseIdList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0004前置机案件数:" + list.size() + "条====");

            // 查询这些案件已经推送过的记录
            List<TblGxJtbRecords> needDelList = tblGxJtbRecordsService.getByIds(caseIdList, "DC0004");
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0004删除前置机案件数:" + needDelList.size() + "条====");

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseZxxx4 commonCaseZxxx4;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0004Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 组装DC0004的data
                        commonCaseZxxx4 = CaseJtbCommonCheckutil4.getCommonCase4(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseZxxx4.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0004");
                            insertOne.setInterfaceType("普通案件-执行终结信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseZxxx4));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            for (TblGxJtbRecords delOne : needDelList) {
                                if (insertOne.getCaseId().equals(delOne.getCaseId())) {
                                    delOne.setDelFlag("1");
                                    tblGxJtbRecordsService.updateById(delOne);
                                }
                            }
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0004到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0004QzjStatus(1);
                                exOne.setDc0004JtbStatus(null);
                                exOne.setDc0004JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc(one.getMessage());
                                exOne.setDc0004JtbStatus(null);
                                exOne.setDc0004JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc(one.getCheckMsg());
                                exOne.setDc0004JtbStatus(null);
                                exOne.setDc0004JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc("手动拦截：" + one.getReason());
                                exOne.setDc0004JtbStatus(null);
                                exOne.setDc0004JtbDesc(null);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);
            Console.log(new Date() + "=====TBL_GX_JTB_RECORDS重新推送DC0004成功案件数:" + insertAll.size() + "条====");

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0004到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-更新推送失败的一般案件DC0004到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-更新推送失败的一般案件DC0004到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 一般案件推送至前置机DC0004
     * (案件已经执行完毕或已采取强制执行的案件信息)
     *
     * @return
     */
    @GetMapping("/toAdd4")
    public ResultData toAdd4() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/toAdd4");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部案件共享-推送新的一般案件DC0004到前置机");
            // 根据配置的推送案件数，获取新需要推送的简易案件ID
            JtbCasePushConfigVo config = caseJtbQueryService.selectJtbConfig();
            List<String> caseIdList1 = punishJtbCaseFeedbackService.getToAdd4(config.getLimitNum());
            // 手动拦截的案件
            List<PunishNotToJtbCase> lanjie = caseJtbQueryService.getNotToJtb(caseIdList1);
            // 去掉拦截的案件后
            List<String> caseIdList = new ArrayList<>();
            if (CollectionUtil.isEmpty(lanjie)) {
                caseIdList = caseIdList1;
            } else {
                String lanjieStr = CollectionUtil.join(lanjie, ",");
                if (!CollectionUtil.isEmpty(caseIdList1)) {
                    for (String caseId : caseIdList1) {
                        if (!lanjieStr.contains(caseId)) {
                            caseIdList.add(caseId);
                        }
                    }
                }
            }

            // 查询这些案件的信息
            List<CaseJtbInfoCommonDC0004Vo> list = caseJtbQueryService.getCaseCommonInfo4(caseIdList);

            // 新增成功数据
            List<TblGxJtbRecords> insertAll = new ArrayList<>();
            // 新增失败
            List<UpdateErrorVo> insertErrorAll = new ArrayList<>();
            UpdateErrorVo updateErrorVo;
            CheckJtbVo checkRes;
            // 校验未通过
            List<CheckJtbVo> checkNotPass = new ArrayList<>();
            CommonCaseZxxx4 commonCaseZxxx4;
            TblGxJtbRecords insertOne;
            Date now = new Date();
            if (list.size() > 0) {
                for (CaseJtbInfoCommonDC0004Vo one : list) {
                    try {
                        // 获取交通部违法行为
                        JtbWfxwInfoVo jtbWfxwInfoVo = getJtbWfxwInfo(one.getCaseNum(), one.getIndustryCode());
                        one.setLawArea(jtbWfxwInfoVo.getLawArea());
                        // 组装DC0002的data
                        commonCaseZxxx4 = CaseJtbCommonCheckutil4.getCommonCase4(one);
//                        checkRes = CaseJtbSimpleCheckutil.checkDC0001(simpleCaseOne);
                        checkRes = new CheckJtbVo(true, null);
                        checkRes.setCaseId(commonCaseZxxx4.getCaseId());
                        if (checkRes.getCheckFlg()) {
                            insertOne = new TblGxJtbRecords();
                            insertOne.setId(UUID.randomUUID().toString().replaceAll("-", ""));
                            insertOne.setCaseId(checkRes.getCaseId());
                            insertOne.setInterfaceTypeCode("DC0004");
                            insertOne.setInterfaceType("普通案件-执行终结信息");
                            insertOne.setDataInfo(CaseJtbSimpleCheckutil.parseScriptJsonStringWithNullValue(commonCaseZxxx4));
                            insertOne.setCjsj(now);
                            insertOne.setDelFlag("0");
                            insertOne.setUpFlag("0");
                            tblGxJtbRecordsService.save(insertOne);
                            insertAll.add(insertOne);
                        } else {
                            checkRes.setCaseId(checkRes.getCaseId());
                            checkNotPass.add(checkRes);
                        }
                    } catch (Exception e) {
                        updateErrorVo = new UpdateErrorVo();
                        updateErrorVo.setCaseId(one.getCaseNum());
                        updateErrorVo.setMessage(e.getMessage());
                        insertErrorAll.add(updateErrorVo);
                        Console.log(new Date() + "=====TBL_GX_JTB_RECORDS待新增记录,该条数据插入失败:" + one.getCaseNum() + "====");
                        Console.log(new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }

            Console.log(new Date() + "====TBL_GX_JTB_RECORDS待新增记录,合计 " + insertAll.size() + " 条====");
            log.setDataCount(insertAll.size());

            log.setCode(ResultEnum.SUCCESS.getCode());
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + list.size() + "条,");
            if (checkNotPass.size() > 0) {
                log.setContent("执行交通部案件共享-推送新的一般案件DC0004到前置机," + content + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent(content + ",无数据校验不通过。");
            }

            // 更新前置机状态
            // 查询出此次涉及的案件的feedback信息
            List<PunishJtbCaseFeedback> feedbackList = punishJtbCaseFeedbackService.getList(caseIdList1);
            List<PunishJtbCaseFeedback> exList = new ArrayList<>();
            PunishJtbCaseFeedback exOne;
            if (!CollectionUtil.isEmpty(feedbackList)) {
                for (PunishJtbCaseFeedback feedbackOne : feedbackList) {
                    // 更新成功
                    if (insertAll.size() > 0) {
                        for (TblGxJtbRecords one : insertAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 已经上传到前置机
                                exOne.setDc0004QzjStatus(1);
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 更新失败
                    if (insertErrorAll.size() > 0) {
                        for (UpdateErrorVo one : insertErrorAll) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 上传到前置机insert失败
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc(one.getMessage());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 校验没通过
                    if (checkNotPass.size() > 0) {
                        for (CheckJtbVo one : checkNotPass) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-校验没通过
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc(one.getCheckMsg());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                    // 手动拦截的案件
                    if (lanjie.size() > 0) {
                        for (PunishNotToJtbCase one : lanjie) {
                            if (feedbackOne.getCaseId().equals(one.getCaseId())) {
                                exOne = new PunishJtbCaseFeedback();
                                exOne.setCaseId(one.getCaseId());
                                // 没有上传到前置机-手动拦截
                                exOne.setDc0004QzjStatus(2);
                                exOne.setDc0004QzjDesc("手动拦截：" + one.getReason());
                                exOne.setUpdateDate(now);
                                exList.add(exOne);
                            }
                        }
                    }
                }
            }
            // 更新上传前置机状态
            punishJtbCaseFeedbackService.saveOrUpdateBatch(exList);

            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-推送新的一般案件DC0004到前置机成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-推送新的一般案件DC0004到前置机失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-推送新的一般案件DC0004到前置机失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 同步需要推送给交通部的案件到分析研判
     */
    public void timedTask00() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("needPushJtb");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-简易案件
     */
    public void timedTask11() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAdd1");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段1
     */
    public void timedTask21() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAdd2");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段2
     */
    public void timedTask22() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAdd3");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段3
     */
    public void timedTask23() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAdd4");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 同步前置机的交通部反馈状态
     */
    public void timedTask3() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("feedbackJtb");
            log.info("…………执行交通部案件共享-同步交通部反馈状态………" + url);
            Console.log("…………执行交通部案件共享-同步交通部反馈状态………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 更新推送失败的数据到前置机-简易案件
     */
    public void timedTask44() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toReAdd1");
            log.info("…………执行交通部案件共享-更新推送失败的数据到前置机………" + url);
            Console.log("…………执行交通部案件共享-更新推送失败的数据到前置机………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段1
     */
    public void timedTask51() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toReAdd2");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段2
     */
    public void timedTask52() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toReAdd3");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    /**
     * 推送未推送过的数据到前置机-一般案件阶段3
     */
    public void timedTask53() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toReAdd4");
            log.info("…………执行交通部案件共享-推送未推送过的数据………" + url);
            Console.log("…………执行交通部案件共享-推送未推送过的数据………" + url);
            HttpUtil.get(url);
        });
    }

    @GetMapping("/feedback")
    public ResultData syncReturnState() {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部反馈同步");
        log.setInterfaceNameUrl("/caseShare/jtb/feedback");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行交通部反馈同步-更新开始");

            caseJtbQueryService.doFeedback();

//            // 分接口类型查询已经上传到前置机，但是交通部反馈字段没内容的案件
//            // DC0001
//            QueryWrapper<PunishJtbCaseFeedback> queryWrapper1 = new QueryWrapper<>();
//            queryWrapper1.eq("DC0001_QZJ_STATUS", 1);
//            queryWrapper1.isNull("DC0001_JTB_STATUS");
//            List<PunishJtbCaseFeedback> list1 = punishJtbCaseFeedbackService.list(queryWrapper1);
//            Console.log(new Date() + "====DC0001,需要feedback案件数 " + list1.size() + " 条====");
//            List<String> caseidList1 = list1.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
//            // 查询需要反馈的案件对应的记录
//            QueryWrapper<TblGxJtbRecords> queryWrapper2 = new QueryWrapper<>();
//            queryWrapper2.eq("INTERFACE_TYPE_CODE", "DC0001");
//            queryWrapper2.eq("UP_FLAG", "1");//已被取走
//            queryWrapper2.eq("DEL_FLAG", "0");
//            List<TblGxJtbRecords> jtbList1 = tblGxJtbRecordsService.list(queryWrapper2);
//            List<PunishJtbCaseFeedback> updateList1 = new ArrayList<>();
//            if (!CollectionUtil.isEmpty(list1)) {
//                for (PunishJtbCaseFeedback feedback : list1) {
//                    if (!CollectionUtil.isEmpty(jtbList1)) {
//                        for (TblGxJtbRecords jtbOne : jtbList1) {
//                            if (feedback.getCaseId().equals(jtbOne.getCaseId())) {
//                                if ("1".equals(jtbOne.getResFlag())) {
//                                    //成功
//                                    feedback.setDc0001JtbStatus(1);
//                                    updateList1.add(feedback);
//                                } else if ("0".equals(jtbOne.getResFlag())) {
//                                    //失败
//                                    feedback.setDc0001JtbStatus(2);
//                                    feedback.setDc0001JtbDesc(jtbOne.getResMsg());
//                                    updateList1.add(feedback);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//
//            // DC0002
//            queryWrapper1 = new QueryWrapper<>();
//            queryWrapper1.eq("DC0002_QZJ_STATUS", 1);
//            queryWrapper1.isNull("DC0002_JTB_STATUS");
//            List<PunishJtbCaseFeedback> list2 = punishJtbCaseFeedbackService.list(queryWrapper1);
//            Console.log(new Date() + "====DC0002,需要feedback案件数 " + list2.size() + " 条====");
//            List<String> caseidList2 = list2.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
//            // 查询需要反馈的案件对应的记录
//            queryWrapper2 = new QueryWrapper<>();
//            queryWrapper2.eq("INTERFACE_TYPE_CODE", "DC0002");
//            queryWrapper2.eq("UP_FLAG", "1");//已被取走
//            queryWrapper2.eq("DEL_FLAG", "0");
//            List<TblGxJtbRecords> jtbList2 = tblGxJtbRecordsService.list(queryWrapper2);
//            List<PunishJtbCaseFeedback> updateList2 = new ArrayList<>();
//            if (!CollectionUtil.isEmpty(list2)) {
//                for (PunishJtbCaseFeedback feedback : list2) {
//                    if (!CollectionUtil.isEmpty(jtbList2)) {
//                        for (TblGxJtbRecords jtbOne : jtbList2) {
//                            if (feedback.getCaseId().equals(jtbOne.getCaseId())) {
//                                if ("1".equals(jtbOne.getResFlag())) {
//                                    //成功
//                                    feedback.setDc0002JtbStatus(1);
//                                    updateList2.add(feedback);
//                                } else if ("0".equals(jtbOne.getResFlag())) {
//                                    //失败
//                                    feedback.setDc0002JtbStatus(2);
//                                    feedback.setDc0002JtbDesc(jtbOne.getResMsg());
//                                    updateList2.add(feedback);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//
//            // DC0003
//            queryWrapper1 = new QueryWrapper<>();
//            queryWrapper1.eq("DC0003_QZJ_STATUS", 1);
//            queryWrapper1.isNull("DC0003_JTB_STATUS");
//            List<PunishJtbCaseFeedback> list3 = punishJtbCaseFeedbackService.list(queryWrapper1);
//            Console.log(new Date() + "====DC0003,需要feedback案件数 " + list3.size() + " 条====");
//            List<String> caseidList3 = list3.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
//            // 查询需要反馈的案件对应的记录
//            queryWrapper2 = new QueryWrapper<>();
//            queryWrapper2.eq("INTERFACE_TYPE_CODE", "DC0003");
//            queryWrapper2.eq("UP_FLAG", "1");//已被取走
//            queryWrapper2.eq("DEL_FLAG", "0");
//            List<TblGxJtbRecords> jtbList3 = tblGxJtbRecordsService.list(queryWrapper2);
//            List<PunishJtbCaseFeedback> updateList3 = new ArrayList<>();
//            if (!CollectionUtil.isEmpty(list3)) {
//                for (PunishJtbCaseFeedback feedback : list3) {
//                    if (!CollectionUtil.isEmpty(jtbList3)) {
//                        for (TblGxJtbRecords jtbOne : jtbList3) {
//                            if (feedback.getCaseId().equals(jtbOne.getCaseId())) {
//                                if ("1".equals(jtbOne.getResFlag())) {
//                                    //成功
//                                    feedback.setDc0003JtbStatus(1);
//                                    updateList3.add(feedback);
//                                } else if ("0".equals(jtbOne.getResFlag())) {
//                                    //失败
//                                    feedback.setDc0003JtbStatus(2);
//                                    feedback.setDc0003JtbDesc(jtbOne.getResMsg());
//                                    updateList3.add(feedback);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//
//            // DC0004
//            queryWrapper1 = new QueryWrapper<>();
//            queryWrapper1.eq("DC0004_QZJ_STATUS", 1);
//            queryWrapper1.isNull("DC0004_JTB_STATUS");
//            List<PunishJtbCaseFeedback> list4 = punishJtbCaseFeedbackService.list(queryWrapper1);
//            Console.log(new Date() + "====DC0004,需要feedback案件数 " + list4.size() + " 条====");
//            List<String> caseidList4 = list4.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
//            // 查询需要反馈的案件对应的记录
//            queryWrapper2 = new QueryWrapper<>();
//            queryWrapper2.eq("INTERFACE_TYPE_CODE", "DC0004");
//            queryWrapper2.eq("UP_FLAG", "1");//已被取走
//            queryWrapper2.eq("DEL_FLAG", "0");
//            List<TblGxJtbRecords> jtbList4 = tblGxJtbRecordsService.list(queryWrapper2);
//            List<PunishJtbCaseFeedback> updateList4 = new ArrayList<>();
//            if (!CollectionUtil.isEmpty(list4)) {
//                for (PunishJtbCaseFeedback feedback : list4) {
//                    if (!CollectionUtil.isEmpty(jtbList4)) {
//                        for (TblGxJtbRecords jtbOne : jtbList4) {
//                            if (feedback.getCaseId().equals(jtbOne.getCaseId())) {
//                                if ("1".equals(jtbOne.getResFlag())) {
//                                    //成功
//                                    feedback.setDc0004JtbStatus(1);
//                                    updateList4.add(feedback);
//                                } else if ("0".equals(jtbOne.getResFlag())) {
//                                    //失败
//                                    feedback.setDc0004JtbStatus(2);
//                                    feedback.setDc0004JtbDesc(jtbOne.getResMsg());
//                                    updateList4.add(feedback);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//
//            // DC0005
//            queryWrapper1 = new QueryWrapper<>();
//            queryWrapper1.eq("DC0005_QZJ_STATUS", 1);
//            queryWrapper1.isNull("DC0005_JTB_STATUS");
//            List<PunishJtbCaseFeedback> list5 = punishJtbCaseFeedbackService.list(queryWrapper1);
//            Console.log(new Date() + "====DC0005,需要feedback案件数 " + list5.size() + " 条====");
//            List<String> caseidList5 = list5.stream().map(PunishJtbCaseFeedback::getCaseId).collect(Collectors.toList());
//            // 查询需要反馈的案件对应的记录
//            queryWrapper2 = new QueryWrapper<>();
//            queryWrapper2.eq("INTERFACE_TYPE_CODE", "DC0005");
//            queryWrapper2.eq("UP_FLAG", "1");//已被取走
//            queryWrapper2.eq("DEL_FLAG", "0");
//            List<TblGxJtbRecords> jtbList5 = tblGxJtbRecordsService.list(queryWrapper2);
//            List<PunishJtbCaseFeedback> updateList5 = new ArrayList<>();
//            if (!CollectionUtil.isEmpty(list5)) {
//                for (PunishJtbCaseFeedback feedback : list5) {
//                    if (!CollectionUtil.isEmpty(jtbList5)) {
//                        for (TblGxJtbRecords jtbOne : jtbList5) {
//                            if (feedback.getCaseId().equals(jtbOne.getCaseId())) {
//                                if ("1".equals(jtbOne.getResFlag())) {
//                                    //成功
//                                    feedback.setDc0005JtbStatus(1);
//                                    updateList5.add(feedback);
//                                } else if ("0".equals(jtbOne.getResFlag())) {
//                                    //失败
//                                    feedback.setDc0005JtbStatus(2);
//                                    feedback.setDc0005JtbDesc(jtbOne.getResMsg());
//                                    updateList5.add(feedback);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//            Console.log(new Date() + "====DC0001,等待更新feedback案件数 " + list1.size() + " 条====");
//            Console.log(new Date() + "====DC0002,等待更新feedback案件数 " + list2.size() + " 条====");
//            Console.log(new Date() + "====DC0003,等待更新feedback案件数 " + list3.size() + " 条====");
//            Console.log(new Date() + "====DC0004,等待更新feedback案件数 " + list4.size() + " 条====");
//            Console.log(new Date() + "====DC0005,等待更新feedback案件数 " + list5.size() + " 条====");
//
//
//            punishJtbCaseFeedbackService.saveOrUpdateBatch(updateList1);
//            punishJtbCaseFeedbackService.saveOrUpdateBatch(updateList2);
//            punishJtbCaseFeedbackService.saveOrUpdateBatch(updateList3);
//            punishJtbCaseFeedbackService.saveOrUpdateBatch(updateList4);
//            punishJtbCaseFeedbackService.saveOrUpdateBatch(updateList5);
//
//            log.setDataCount(list1.size() + list2.size() + list3.size() + list4.size() + list5.size());

            log.setContent("执行交通部案件共享-同步交通部反馈状态成功");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行交通部案件共享-同步交通部反馈状态成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-同步交通部反馈状态失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-同步交通部反馈状态失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 删除每个成功推送记录的多余记录
     *
     * @return
     */
    @GetMapping("/delData")
    public ResultData delData(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/delData");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            // 如果请求参数有配置天数
            String opType = request.getParameter("opType");
            String interfaceTypeCode = request.getParameter("interfaceTypeCode");
            log.setContent("执行交通部案件共享-删除每个成功推送记录的多余记录（临时）");
            // 查询推送成功的一般案件
            QueryWrapper<TblGxJtbRecords> queryWrapper = new QueryWrapper<>();
            String del_flag = "0";
            String up_flag = "1";
            String res_flag = "1";
            String interface_type_code = interfaceTypeCode;
            queryWrapper.eq("del_flag", del_flag);
            queryWrapper.eq("up_flag", up_flag);
            queryWrapper.eq("res_flag", res_flag);
            queryWrapper.eq("interface_type_code", interface_type_code);
            queryWrapper.orderByDesc("case_id", "cjsj");
            List<TblGxJtbRecords> list = tblGxJtbRecordsService.list(queryWrapper);
            Console.log(new Date() + "====查询结果：" + list.size() + "条====");
            List<JtbCountVo> smList = tblGxJtbRecordsService.selectCount(del_flag, res_flag, up_flag, interface_type_code);
            List<TblGxJtbRecords> delList = new ArrayList<>();
            if (!CollectionUtil.isEmpty(list)) {
                for (int i = 0; i < list.size(); i++) {
                    for (JtbCountVo smOne : smList) {
                        if (list.get(i).getCaseId().equals(smOne.getCaseId())) {
                            for (int j = 1; j < smOne.getSm(); j++) {
                                Console.log(new Date() + "====新增一条待删除记录：" + smOne.getCaseId() + "合计" + smOne.getSm() + " 条，第" + (j + 1) + "条,总计第" + (i + j + 1) + "====");
                                if ((i + j) < list.size()) {
                                    delList.add(list.get(i + j));
                                }
                            }
                            i = i + smOne.getSm() - 1;
                            break;
                        }
                    }
                }
            }
            if ("del".equals(opType)) {
                if (!CollectionUtil.isEmpty(delList)) {
                    for (TblGxJtbRecords one : delList) {
                        one.setDelFlag("1");
                    }
                    tblGxJtbRecordsService.saveOrUpdateBatch(delList);
                }
            }
            Console.log(new Date() + "====待删除记录：" + delList.size() + "条====");
            return new ResultData(delList, "执行交通部案件共享-删除每个成功推送记录的多余记录（临时）");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-删除每个成功推送记录的多余记录（临时）失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-删除每个成功推送记录的多余记录（临时）失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 删除每个交通部反馈失败推送记录的多余记录
     *
     * @return
     */
    @GetMapping("/delErrorData")
    public ResultData delErrorData(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/delErrorData");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            // 如果请求参数有配置天数
            String opType = request.getParameter("opType");
            String interfaceTypeCode = request.getParameter("interfaceTypeCode");
            log.setContent("执行交通部案件共享-删除每个交通部反馈失败推送记录的多余记录（临时）");
            // 查询推送成功的一般案件
            QueryWrapper<TblGxJtbRecords> queryWrapper = new QueryWrapper<>();
            String del_flag = "0";
            String up_flag = "1";
            String res_flag = "0";
            String interface_type_code = interfaceTypeCode;
            queryWrapper.eq("del_flag", del_flag);
            queryWrapper.eq("up_flag", up_flag);
            queryWrapper.eq("res_flag", res_flag);
            queryWrapper.eq("interface_type_code", interface_type_code);
            queryWrapper.orderByDesc("case_id", "cjsj");
            List<TblGxJtbRecords> list = tblGxJtbRecordsService.list(queryWrapper);
            Console.log(new Date() + "====查询结果：" + list.size() + "条====");
            List<JtbCountVo> smList = tblGxJtbRecordsService.selectCount(del_flag, res_flag, up_flag, interface_type_code);
            List<TblGxJtbRecords> delList = new ArrayList<>();
            if (!CollectionUtil.isEmpty(list)) {
                for (int i = 0; i < list.size(); i++) {
                    for (JtbCountVo smOne : smList) {
                        if (list.get(i).getCaseId().equals(smOne.getCaseId())) {
                            for (int j = 1; j < smOne.getSm(); j++) {
                                Console.log(new Date() + "====新增一条待删除记录：" + smOne.getCaseId() + "合计" + smOne.getSm() + " 条，第" + (j + 1) + "条,总计第" + (i + j + 1) + "====");
                                if ((i + j) < list.size()) {
                                    delList.add(list.get(i + j));
                                }
                            }
                            i = i + smOne.getSm() - 1;
                            break;
                        }
                    }
                }
            }
            if ("del".equals(opType)) {
                if (!CollectionUtil.isEmpty(delList)) {
                    for (TblGxJtbRecords one : delList) {
                        one.setDelFlag("1");
                    }
                    tblGxJtbRecordsService.saveOrUpdateBatch(delList);
                }
            }
            Console.log(new Date() + "====待删除记录：" + delList.size() + "条====");
            return new ResultData(delList, "执行交通部案件共享-删除每个交通部反馈失败推送记录的多余记录（临时）");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-删除每个交通部反馈失败推送记录的多余记录（临时）失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-删除每个交通部反馈失败推送记录的多余记录（临时）失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * 交通部数据推送情况
     *
     * @return
     */
    @GetMapping("/show")
    public ResultData show(HttpServletRequest request) {
        SysLog log = new SysLog();
        log.setInterfaceName("执行交通部案件共享");
        log.setInterfaceNameUrl("/caseShare/jtb/show");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            // 如果请求参数有配置天数
            String opType = request.getParameter("opType");
            String interfaceTypeCode = request.getParameter("interfaceTypeCode");
            log.setContent("执行交通部案件共享-展示推送情况");
            StringBuffer sb = new StringBuffer();
            int yibaoAll = 0;
            int yibaoSimple = 0;
            int yibaoCommon = 0;
            int yibaoOther = 0;
            String yibaoOtherCaseId = StrUtil.EMPTY;
            int dc0001Tuisong = 0;
            int dc0001Lanjie = 0;
            int dc0001Success = 0;
            int dc0001Error = 0;
            int dc0001Meiquzou = 0;
            int dc0001Weituisong = 0;
            int dc0002Tuisong = 0;
            int dc0002Lanjie = 0;
            int dc0002Success = 0;
            int dc0002Error = 0;
            int dc0002Meiquzou = 0;
            int dc0002Weituisong = 0;
            int dc0003Tuisong = 0;
            int dc0003Lanjie = 0;
            int dc0003Success = 0;
            int dc0003Error = 0;
            int dc0003Meiquzou = 0;
            int dc0003Weituisong = 0;
            int dc0004Tuisong = 0;
            int dc0004Lanjie = 0;
            int dc0004Success = 0;
            int dc0004Error = 0;
            int dc0004Meiquzou = 0;
            int dc0004Weituisong = 0;
            // 查询推送案件
            List<PunishJtbCaseFeedback> list = punishJtbCaseFeedbackService.list();
            if (!CollectionUtil.isEmpty(list)) {
                for (PunishJtbCaseFeedback one : list) {
                    yibaoAll = yibaoAll + 1;
                    if (StrUtil.isEmptyIfStr(one.getCaseTypeCode())) {
                        yibaoOther = yibaoOther + 1;
                        yibaoOtherCaseId = yibaoOtherCaseId + one.getCaseId() + "、";
                    } else if ("SIMPLE_FLOW".equals(one.getCaseTypeCode())) {
                        yibaoSimple = yibaoSimple + 1;
                        if (one.getDc0001QzjStatus() == null) {
                            dc0001Weituisong = dc0001Weituisong + 1;
                        } else if (one.getDc0001QzjStatus() == 2) {
                            dc0001Lanjie = dc0001Lanjie + 1;
                        } else if (one.getDc0001QzjStatus() == 1) {
                            dc0001Tuisong = dc0001Tuisong + 1;
                            if (one.getDc0001JtbStatus() == null) {
                                dc0001Meiquzou = dc0001Meiquzou + 1;
                            } else if (one.getDc0001JtbStatus() == 1) {
                                dc0001Success = dc0001Success + 1;
                            } else if (one.getDc0001JtbStatus() == 2) {
                                dc0001Error = dc0001Error + 1;
                            }
                        }
                    } else if (!"SIMPLE_FLOW".equals(one.getCaseTypeCode())) {
                        yibaoCommon = yibaoCommon + 1;
                        if (one.getDc0002QzjStatus() == null) {
                            dc0002Weituisong = dc0002Weituisong + 1;
                        } else if (one.getDc0002QzjStatus() == 2) {
                            dc0002Lanjie = dc0002Lanjie + 1;
                        } else if (one.getDc0002QzjStatus() == 1) {
                            dc0002Tuisong = dc0002Tuisong + 1;
                            if (one.getDc0002JtbStatus() == null) {
                                dc0002Meiquzou = dc0002Meiquzou + 1;
                            } else if (one.getDc0002JtbStatus() == 1) {
                                dc0002Success = dc0002Success + 1;
                            } else if (one.getDc0002JtbStatus() == 2) {
                                dc0002Error = dc0002Error + 1;
                            }
                        }

                        if (one.getDc0003QzjStatus() == null) {
                            dc0003Weituisong = dc0003Weituisong + 1;
                        } else if (one.getDc0003QzjStatus() == 2) {
                            dc0003Lanjie = dc0003Lanjie + 1;
                        } else if (one.getDc0003QzjStatus() == 1) {
                            dc0003Tuisong = dc0003Tuisong + 1;
                            if (one.getDc0003JtbStatus() == null) {
                                dc0003Meiquzou = dc0003Meiquzou + 1;
                            } else if (one.getDc0003JtbStatus() == 1) {
                                dc0003Success = dc0003Success + 1;
                            } else if (one.getDc0003JtbStatus() == 2) {
                                dc0003Error = dc0003Error + 1;
                            }
                        }

                        if (one.getDc0004QzjStatus() == null) {
                            dc0004Weituisong = dc0004Weituisong + 1;
                        } else if (one.getDc0004QzjStatus() == 2) {
                            dc0004Lanjie = dc0004Lanjie + 1;
                        } else if (one.getDc0004QzjStatus() == 1) {
                            dc0004Tuisong = dc0004Tuisong + 1;
                            if (one.getDc0004JtbStatus() == null) {
                                dc0004Meiquzou = dc0004Meiquzou + 1;
                            } else if (one.getDc0004JtbStatus() == 1) {
                                dc0004Success = dc0004Success + 1;
                            } else if (one.getDc0004JtbStatus() == 2) {
                                dc0004Error = dc0004Error + 1;
                            }
                        }
                    }
                }
            }
            sb.append("一包要求推送案件量总量").append(yibaoAll).append("件，其中简易案件").append(yibaoSimple).append("件，一般案件").append(yibaoCommon).append("件，没有案件类别").append(yibaoOther).append("件");
            if (yibaoOther > 0) {
                sb.append("（").append(yibaoOtherCaseId).append("）");
            }
            sb.append("。");
            sb.append("1、简易案件DC0001：还没推送").append(dc0001Weituisong).append("件，实际推送").append(dc0001Tuisong).append("件（手动拦截").append(dc0001Lanjie).append("件），其中成功").append(dc0001Success).append("件，失败").append(dc0001Error).append("件，委里未取走/未反馈").append(dc0001Meiquzou).append("件。");
            sb.append("2、一般案件DC0002：还没推送").append(dc0002Weituisong).append("件，实际推送").append(dc0002Tuisong).append("件（手动拦截").append(dc0002Lanjie).append("件），其中成功").append(dc0002Success).append("件，失败").append(dc0002Error).append("件，委里未取走/未反馈").append(dc0002Meiquzou).append("件。");
            sb.append("3、一般案件DC0003：还没推送").append(dc0003Weituisong).append("件，实际推送").append(dc0003Tuisong).append("件（手动拦截").append(dc0003Lanjie).append("件），其中成功").append(dc0003Success).append("件，失败").append(dc0003Error).append("件，委里未取走/未反馈").append(dc0003Meiquzou).append("件。");
            sb.append("4、一般案件DC0004：还没推送").append(dc0004Weituisong).append("件，实际推送").append(dc0004Tuisong).append("件（手动拦截").append(dc0004Lanjie).append("件），其中成功").append(dc0004Success).append("件，失败").append(dc0004Error).append("件，委里未取走/未反馈").append(dc0004Meiquzou).append("件。");

            return new ResultData(sb.toString(), "执行交通部案件共享-展示推送情况成功");
        } catch (Exception e) {
            e.printStackTrace();
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行交通部案件共享-展示推送情况失败：" + e.getMessage());
            log.setDataCount(0);
            return new ResultData(ResultEnum.FAIL).setMessage("执行交通部案件共享-展示推送情况失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    public JtbWfxwInfoVo getJtbWfxwInfo(String ajid, String industryCode) throws Exception {
        // 查询交通部映射表数据
        List<JtbYsb> jtbYsbList = jtbYsbService.list();
        if (CollectionUtil.isEmpty(jtbYsbList)) {
            throw new Exception("分析研判交通部映射表没数据");
        }
        // 转换交通部违法行为
        ZfxwLaxx zfxwLaxx = zfxwLaxx1Service.getById(ajid);
        if (zfxwLaxx == null) {
            throw new Exception("前置机未查询到该案件ajid=" + ajid + "=");
        }
        String hymc = zfxwLaxx.getHylb();
        String zqbh = zfxwLaxx.getZqbh();
        String wfxw = zfxwLaxx.getWfxw();
        // 默认lawArea
        JtbWfxwInfoVo res = new JtbWfxwInfoVo();
        if (StrUtil.isNotBlank(hymc) && StrUtil.isNotBlank(zqbh) && StrUtil.isNotBlank(wfxw)) {
            List<JtbYsb> jtbYsbList1;
            if ("公路".equals(hymc)) {
                jtbYsbList1 = jtbYsbList.stream().filter(a -> hymc.equals(a.getHymc()) && zqbh.equals(a.getZqbh()) && wfxw.equals(a.getWfxw())).collect(Collectors.toList());
            } else {
                jtbYsbList1 = jtbYsbList.stream().filter(a -> hymc.equals(a.getHymc()) && zqbh.equals(a.getZqbh())).collect(Collectors.toList());
            }
            if (CollectionUtil.isNotEmpty(jtbYsbList1)) {
                jtbYsbList1 = jtbYsbList1.stream().filter(a -> StrUtil.isNotBlank(a.getJtbWfxwbm()) && StrUtil.isNotBlank(a.getJtbWfxw())).collect(Collectors.toList());
            }
            if (CollectionUtil.isNotEmpty(jtbYsbList1)) {
                String jtbWfxwbm = jtbYsbList1.get(0).getJtbWfxwbm();
                String jtbWfxw = jtbYsbList1.get(0).getJtbWfxw();
                if (StrUtil.isNotBlank(jtbWfxwbm)) {
                    res.setJtbWfxwbm(jtbWfxwbm);
                    res.setLawArea(JtbCaseutil.getLawArea(jtbWfxwbm));
                }
                if (StrUtil.isNotBlank(jtbWfxw)) {
                    res.setJtbWfxw(jtbWfxw);
                }
            }
        }
        return res;
    }

    public WfxwWfqx getWfxwInfo(String ajid) throws Exception {
        WfxwWfqx res = new WfxwWfqx();
        // 查询违法行为映射表数据
        List<WfxwWfqx> wfxwList = wfxwWfqx1Service.list();
        if (CollectionUtil.isEmpty(wfxwList)) {
            throw new Exception("前置机违法行为映射表没数据");
        }
        // 转换交通部违法行为
        ZfxwLaxx zfxwLaxx = zfxwLaxx1Service.getById(ajid);
        if (zfxwLaxx == null) {
            throw new Exception("前置机未查询到该案件ajid=" + ajid + "=");
        }
        String cljzbm = zfxwLaxx.getCljzbm();
        if (StrUtil.isNotBlank(cljzbm)) {
            List<WfxwWfqx> wfxwList1 = wfxwList.stream().filter(a -> cljzbm.equals(a.getCljzbm())).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(wfxwList1)) {
                res.setWftk(wfxwList1.get(0).getWftk());
                res.setCftk(wfxwList1.get(0).getCftk());
                res.setPowerName(wfxwList1.get(0).getCftk());
            }
        }
        return res;
    }
}
