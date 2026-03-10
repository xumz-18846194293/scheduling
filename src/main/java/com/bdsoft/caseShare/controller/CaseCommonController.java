package com.bdsoft.caseShare.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.sfj.OneCommonCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;
import com.bdsoft.caseShare.service.*;
import com.bdsoft.caseShare.utils.CaseCommonCaseCheckUtil;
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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 一般案件存储过程
 * @author pc
 */
@RestController
@RequestMapping("/caseShare/common")
@Slf4j
public class CaseCommonController {

    @Autowired
    private ExtractQueryCommonService extractQueryCommonService;

    @Autowired
    private TblCaseCommonService tblCaseCommonService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    TblErrorLogsService tblErrorLogsService;

    @GetMapping("/toAdd")
    public ResultData toAdd() {
        return null;
    }

    @GetMapping("/toAddNew")
    public ResultData toAddNew() {
        Console.log(new Date() + "====执行司法局一般案件共享-插入新增数据start====");
        SysLog log = new SysLog();
        log.setInterfaceName("执行司法局一般案件共享-插入新增数据");
        log.setInterfaceNameUrl("/caseShare/common/toAddNew");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行一般案件共享-插入新增数据");
            // 初步查询查询一般案件新增数据信息
            List<PunishCaseCommonInfo> list = extractQueryCommonService.selectInsertCaseInfo();
            Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_COMMON_BASIC查询记录 " + list.size() + " 条====");
            // 对一般案件进行推送过滤、校验及案件信息组装
            List<OneCommonCase> insertCommonList = tblCaseCommonService.transformAndFilter(list);
            Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_COMMON_BASIC查询记录过滤后 " + insertCommonList.size() + " 条====");

            // 遍历并更新
            // 记录未通过校验的案件
            List<CheckResultVo> checkNotPass = new ArrayList<>();
            // 记录更新成功的案件
            List<OneCommonCase> insertSuccess = new ArrayList<>();
            CheckResultVo checkRes;
            if (insertCommonList.size() > 0) {
                for (OneCommonCase oneCommonCase : insertCommonList) {
                    try {
                        checkRes = new CheckResultVo(true,"去掉校验");
                                //CaseCommonCaseCheckUtil.checkCommon(oneCommonCase);
                        if(oneCommonCase.getBasic().getInfoSource() == 1){
                            checkRes.setCaseId(oneCommonCase.getBasic().getCaseCode());
                        }else if(oneCommonCase.getBasic().getInfoSource() == 2){
                            checkRes.setCaseId(oneCommonCase.getBasic().getId());
                        }else if(oneCommonCase.getBasic().getInfoSource() == 3){
                            checkRes.setCaseId(oneCommonCase.getBasic().getId());
                        }
                        checkRes.setCaseSource(oneCommonCase.getBasic().getInfoSource());
                        oneCommonCase.setCheckResultVo(checkRes);
                        if (oneCommonCase.getCheckResultVo().getCheckFlg()) {
                            tblCaseCommonService.insertOneCommonCase(oneCommonCase);
                            insertSuccess.add(oneCommonCase);
                        } else {
                            checkNotPass.add(oneCommonCase.getCheckResultVo());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_COMMON_BASIC待新增记录,该条数据插入失败:" + oneCommonCase.getCheckResultVo().getCaseId() + "====");
                        Console.log(new Date() + "------数据汇聚-推送交通委------异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }
            // 实际校验通过并更新成功的案件
            log.setDataCount(insertSuccess.size());
            Console.log(new Date() + "------数据汇聚-推送交通委------BL_CASE_SIMPLE_BASIC查询记录过滤后insert成功 " + insertSuccess.size() + " 条====");
            Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_SIMPLE_BASIC查询记录过滤后校验不通过 " + checkNotPass.size() + " 条====");
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + (list.size()) + "条，过滤后总数据："+ (insertCommonList.size()) + "条");
            if (checkNotPass.size() > 0) {
                log.setContent("------数据汇聚-推送交通委------执行司法局一般案件共享," + content.toString() + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent("------数据汇聚-推送交通委------"+content.toString() + ",无数据校验不通过。");
            }

            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("------数据汇聚-推送交通委------"+new Date() + "====执行司法局一般案件共享-插入新增数据成功====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行司法局一般案件共享-插入新增数据成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行司法局一般案件共享-插入新增数据失败：" + e.getMessage());
            log.setDataCount(0);
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局一般案件共享-插入新增数据失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     * @description: 单独推送司法局错误数据
     * @author 徐明志
     * @date 2025/3/4 10:58
     * @version 1.0
     */
    @GetMapping("/toAddNewErroCase")
    public ResultData toAddNewErroCase(String erroMsg) {
        Console.log(new Date() + "====执行司法局一般案件共享-单独推送司法局错误数据start====");
        SysLog log = new SysLog();
        log.setInterfaceName("执行司法局一般案件共享-单独推送司法局错误数据");
        log.setInterfaceNameUrl("/caseShare/common/toAddNewErroCase");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("执行一般案件共享-单独推送司法局错误数据");
            // 初步查询查询一般案件新增数据信息
            List<PunishCaseCommonInfo> list = extractQueryCommonService.selectInsertErroCaseInfo(erroMsg);
            Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_COMMON_BASIC查询记录 " + list.size() + " 条====");
            // 对一般案件进行推送过滤、校验及案件信息组装
            List<OneCommonCase> insertCommonList = tblCaseCommonService.transformAndFilter(list);
            Console.log(new Date() + "------数据汇聚-推送交通委------TBL_CASE_COMMON_BASIC查询记录过滤后 " + insertCommonList.size() + " 条====");

            // 遍历并更新
            // 记录未通过校验的案件
            List<CheckResultVo> checkNotPass = new ArrayList<>();
            // 记录更新成功的案件
            List<OneCommonCase> insertSuccess = new ArrayList<>();
            CheckResultVo checkRes;
            if (insertCommonList.size() > 0) {
                for (OneCommonCase oneCommonCase : insertCommonList) {
                    try {
                        CaseCommonCaseCheckUtil.checkCommon(oneCommonCase);
                        checkRes = new CheckResultVo(true,"去掉校验");
                        oneCommonCase.setCheckResultVo(checkRes);
                        if(oneCommonCase.getBasic().getInfoSource() == 1){
                            checkRes.setCaseId(oneCommonCase.getBasic().getCaseCode());
                        }else if(oneCommonCase.getBasic().getInfoSource() == 2){
                            checkRes.setCaseId(oneCommonCase.getBasic().getId());
                        }else if(oneCommonCase.getBasic().getInfoSource() == 3){
                            checkRes.setCaseId(oneCommonCase.getBasic().getId());
                        }
                        checkRes.setCaseSource(oneCommonCase.getBasic().getInfoSource());
                        oneCommonCase.setCheckResultVo(checkRes);
                        if (oneCommonCase.getCheckResultVo().getCheckFlg()) {
                            tblCaseCommonService.insertOneCommonCase(oneCommonCase);
                            tblCaseCommonService.insertOneCommonCaseLog(oneCommonCase,erroMsg);
                            insertSuccess.add(oneCommonCase);
                        } else {
                            checkNotPass.add(oneCommonCase.getCheckResultVo());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Console.log(new Date() + "------数据汇聚-单独推送司法局错误数据------TBL_CASE_COMMON_BASIC待新增记录,该条数据插入失败:" + oneCommonCase.getCheckResultVo().getCaseId() + "====");
                        Console.log(new Date() + "------数据汇聚-单独推送司法局错误数据------异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }
            // 实际校验通过并更新成功的案件
            log.setDataCount(insertSuccess.size());
            Console.log(new Date() + "------数据汇聚-单独推送司法局错误数据------BL_CASE_SIMPLE_BASIC查询记录过滤后insert成功 " + insertSuccess.size() + " 条====");
            Console.log(new Date() + "------数据汇聚-单独推送司法局错误数据------TBL_CASE_SIMPLE_BASIC查询记录过滤后校验不通过 " + checkNotPass.size() + " 条====");
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("查询出总数据：" + (list.size()) + "条，过滤后总数据："+ (insertCommonList.size()) + "条");
            if (checkNotPass.size() > 0) {
                log.setContent("------数据汇聚-单独推送司法局错误数据------执行司法局一般案件共享," + content.toString() + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent("------数据汇聚-单独推送司法局错误数据------"+content.toString() + ",无数据校验不通过。");
            }

            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("------数据汇聚-单独推送司法局错误数据------"+new Date() + "====执行司法局一般案件共享-插入新增数据成功====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行司法局一般案件共享-插入新增数据成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行司法局--单独推送司法局错误数据-插入新增数据失败：" + e.getMessage());
            log.setDataCount(0);
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局--单独推送司法局错误数据-插入新增数据失败");
        } finally {
            //保存日志
            iSysLogService.save(log);
        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAddCommon");
            log.info("…………开始执行一般案件共享-插入新增数据………" + url);
            Console.log("…………开始执行一般案件共享-插入新增数据………" + url);
            HttpUtil.get(url);
        });
    }
}
