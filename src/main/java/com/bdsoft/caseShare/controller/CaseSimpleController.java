package com.bdsoft.caseShare.controller;

import cn.hutool.core.lang.Console;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService;
import com.bdsoft.bigScreenExtract.common.service.DpCommonService2;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.sfj.OneSimpleCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseSimpleInfo;
import com.bdsoft.caseShare.service.ExtractQuerySimpleService;
import com.bdsoft.caseShare.service.TblCaseSimpleService;
import com.bdsoft.caseShare.service.TblErrorLogsService;
import com.bdsoft.caseShare.utils.CaseSimpleCaseCheckUtil;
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
 * 简易案件存储过程调用
 * @author shiwei
 */
@RestController
@RequestMapping("/caseShare/simple")
@Slf4j
public class CaseSimpleController {
    @Autowired
    private ExtractQuerySimpleService extractQuerySimpleService;

    @Autowired
    private TblCaseSimpleService tblCaseSimpleService;

    @Autowired
    public ISysLogService iSysLogService;

    @Autowired
    TblErrorLogsService tblErrorLogsService;

    @Autowired
    private DpCommonService dpCommonService;

    @Autowired
    private DpCommonService2 dpCommonService2;

    @GetMapping("/toAdd")
    public ResultData toAdd() {
        return null;
//        SysLog log = new SysLog();
//        log.setInterfaceName("执行简易案件共享-插入新增数据");
//        log.setInterfaceNameUrl("/caseShare/simple/toAdd");
//        log.setType("数据交换共享程序监测内容");
//        log.setStartTime(new Date());
//        try {
//            log.setContent("执行简易案件共享-插入新增数据");
//            dpCommonService.doBeforeInsert();
////            dpCommonService2.doBeforeInsert();
//            // 查询简易案件新增数据
//            List<TblCaseSimpleBasic> insertBasic = extractQuerySimpleService.selectInsertSimpleBasic();
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_BASIC待新增记录 " + insertBasic.size() + " 条====");
//            List<TblCaseSimplePower> insertPower = extractQuerySimpleService.selectInsertSimplePower();
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_POWER待新增记录 " + insertPower.size() + " 条====");
//            List<TblCaseSimpleStaff> insertStaff = extractQuerySimpleService.selectInsertSimpleStaff();
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_STAFF待新增记录 " + insertStaff.size() + " 条====");
//
//            // 批量保存新增数据
//            tblCaseSimpleService.insertSimpleCase(insertBasic, insertPower, insertStaff);
//            StringBuffer content = new StringBuffer();
//            content.append("TBL_CASE_SIMPLE_BASIC待新增记录："+insertBasic.size()+"条,");
//            content.append("TBL_CASE_SIMPLE_POWER待新增记录："+insertPower.size()+"条,");
//            content.append("TBL_CASE_SIMPLE_STAFF待新增记录："+insertStaff.size()+"条。");
//            log.setDataCount(insertBasic.size());
//            //查询更新失败的数据
//            List<TblCaseSimpleBasic> errorBasic = tblCaseSimpleService.selectErrorSimple();
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_BASIC失败案件待更新记录 " + errorBasic.size() + " 条====");
//
//            //更新日志表数据，进行逻辑删除
//            tblErrorLogsService.batchDelete("TBL_CASE_SIMPLE_BASIC");
//            //将上传失败数据保存在日志表中
//            List<TblErrorLogs> tblErrorLogsList = new ArrayList<>();
//            TblErrorLogs tblErrorLogs;
//            Date updateDate = new Date();
//            if (errorBasic.size() > 0) {
//                for (TblCaseSimpleBasic one : errorBasic) {
//                    tblErrorLogs = new TblErrorLogs();
//                    tblErrorLogs.setCaseId(one.getCaseCode());
//                    tblErrorLogs.setIsDelete(0);
//                    tblErrorLogs.setMainTableName("TBL_CASE_SIMPLE_BASIC");
//                    tblErrorLogs.setRetTime(one.getRetTime());
//                    tblErrorLogs.setRetDes(one.getRetDes());
//                    tblErrorLogs.setCreateTime(updateDate);
//                    tblErrorLogs.setUpdateTime(updateDate);
//                    tblErrorLogsList.add(tblErrorLogs);
//                }
//            }
//            tblErrorLogsService.batchInsert(tblErrorLogsList);
//            log.setCode(ResultEnum.SUCCESS.getCode());
//            log.setContent(content.toString());
//            return new ResultData(ResultEnum.SUCCESS).setMessage("执行简易案件共享-插入新增数据成功");
//        } catch (Exception e) {
//            log.setContent("执行简易案件共享-插入新增数据失败：" + e.getMessage() + e);
//            log.setCode(ResultEnum.FAIL.getCode());
//            log.setDataCount(0);
//            return new ResultData(ResultEnum.FAIL).setMessage("执行简易案件共享-插入新增数据失败");
//        } finally {
//            //保存日志
//            log.setEndTime(new Date());
//            iSysLogService.save(log);
//        }
    }

    @GetMapping("/toAddNew")
    public ResultData toAddNew() {
        Console.log(new Date() + "====执行司法局简易案件共享-插入新增数据start====");
        SysLog log = new SysLog();
        log.setInterfaceName("执行司法局简易案件共享-插入新增数据");
        log.setInterfaceNameUrl("/caseShare/simple/toAddNew");
        log.setType("数据交换共享程序监测内容");
        log.setStartTime(new Date());
        try {
            log.setContent("------数据汇聚-简易案件---推送交通委------执行简易案件共享-插入新增数据");
//            dpCommonService.doBeforeInsert();
            // 初步查询查询简易案件新增数据信息
            List<PunishCaseSimpleInfo> list = extractQuerySimpleService.selectInsertCaseInfo();
            Console.log(new Date() + "====TBL_CASE_SIMPLE_BASIC查询记录 " + list.size() + " 条====");
            // 对简易案件进行推送过滤、校验及案件信息组装
            List<OneSimpleCase> insertSimpleList = CaseSimpleCaseCheckUtil.transformAndFilter(list);
            Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "====TBL_CASE_SIMPLE_BASIC查询记录过滤后 " + insertSimpleList.size() + " 条====");

            // 遍历并更新
            // 记录未通过校验的案件
            List<CheckResultVo> checkNotPass = new ArrayList<>();
            // 记录更新成功的案件
            List<OneSimpleCase> insertSuccess = new ArrayList<>();
            CheckResultVo checkRes;
            if (insertSimpleList.size() > 0) {
                for (OneSimpleCase oneSimpleCase : insertSimpleList) {
                    try {
//                        checkRes = CaseSimpleCaseCheckUtil.checkSimple(oneSimpleCase);
                        checkRes = new CheckResultVo(true,"去掉校验");
                        if(oneSimpleCase.getBasic().getInfoSource() == 1){
                            checkRes.setCaseId(oneSimpleCase.getBasic().getCaseCode());
                        }else if(oneSimpleCase.getBasic().getInfoSource() == 2){
                            checkRes.setCaseId(oneSimpleCase.getBasic().getId());
                        }else if(oneSimpleCase.getBasic().getInfoSource() == 3){
                            checkRes.setCaseId(oneSimpleCase.getBasic().getId());
                        }
                        checkRes.setCaseSource(oneSimpleCase.getBasic().getInfoSource());
                        oneSimpleCase.setCheckResultVo(checkRes);
                        if (oneSimpleCase.getCheckResultVo().getCheckFlg()) {
                            tblCaseSimpleService.insertOneSimpleCase(oneSimpleCase);
                            insertSuccess.add(oneSimpleCase);
                        } else {
                            checkNotPass.add(oneSimpleCase.getCheckResultVo());
                        }
                    } catch (Exception e) {
                        Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "=====TBL_CASE_SIMPLE_BASIC待新增记录,该条数据插入失败:" + oneSimpleCase.getCheckResultVo().getCaseId() + "====");
                        Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "=====异常信息:" + e.getMessage() + "====");
                        throw new Exception(e);
                    }
                }
            }
            // 实际校验通过并更新成功的案件
            log.setDataCount(insertSuccess.size());
            Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "====TBL_CASE_SIMPLE_BASIC查询记录过滤后insert成功 " + insertSuccess.size() + " 条====");
            Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "====TBL_CASE_SIMPLE_BASIC查询记录过滤后校验不通过 " + checkNotPass.size() + " 条====");
            // 记录校验不通过的记录
            StringBuffer content = new StringBuffer();
            content.append("------数据汇聚-简易案件---推送交通委------查询出总数据：" + (list.size()) + "条，过滤后总数据："+ (insertSimpleList.size()) + "条");
            if (checkNotPass.size() > 0) {
                log.setContent("------数据汇聚-简易案件---推送交通委------执行司法局简易案件共享," + content.toString() + "-以下数据(" + checkNotPass.size() + "条)校验不通过：" + JSONUtil.toJsonStr(checkNotPass));
            } else {
                log.setContent("------数据汇聚-简易案件---推送交通委------"+content.toString() + ",无数据校验不通过。");
            }

            log.setCode(ResultEnum.SUCCESS.getCode());
            Console.log("------数据汇聚-简易案件---推送交通委------"+new Date() + "====执行司法局简易案件共享-插入新增数据成功====");
            return new ResultData(ResultEnum.SUCCESS).setMessage("执行司法局简易案件共享-插入新增数据成功");
        } catch (Exception e) {
            log.setCode(ResultEnum.FAIL.getCode());
            log.setContent("执行司法局简易案件共享-插入新增数据失败：" + e.getMessage());
            log.setDataCount(0);
            e.printStackTrace();
            return new ResultData(ResultEnum.FAIL).setMessage("执行司法局简易案件共享-插入新增数据失败");
        } finally {
            //保存日志
            log.setCreateTime(new Date());
            log.setEndTime(new Date());
            iSysLogService.save(log);
        }
    }

    /**
     *重新更新上传失败的数据
     */
    @GetMapping("/toUpdate")
    public ResultData toUpdate() {
        return null;
//        SysLog log = new SysLog();
//        log.setInterfaceName("执行简易案件共享-更新上传失败的数据");
//        log.setInterfaceNameUrl("/caseShare/simple/toUpdate");
//        log.setType("数据交换共享程序监测内容");
//        log.setStartTime(new Date());
//        try {
//            log.setContent("执行简易案件共享-更新上传失败的数据");
//            //查询日志表，获取更新失败的案件数据
//            List<String> caseIds = tblErrorLogsService.selectErrorCaseIds("TBL_CASE_SIMPLE_BASIC");
//            // 查询失败案件最新数据
//            if(caseIds.isEmpty()){
//                log.setCode(ResultEnum.SUCCESS.getCode());
//                log.setContent("没有需更新的上传失败的案件");
//                return new ResultData(ResultEnum.SUCCESS).setMessage("没有需更新的上传失败的案件");
//            }
//            List<TblCaseSimpleBasic> errorBasic = extractQuerySimpleService.selectUpdateSimpleBasic(caseIds);
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_BASIC待更新失败记录 " + errorBasic.size() + " 条====");
//            List<TblCaseSimplePower> errorPower = extractQuerySimpleService.selectUpdateSimplePower(caseIds);
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_POWER待更新失败记录 " + errorPower.size() + " 条====");
//            List<TblCaseSimpleStaff> errorStaff = extractQuerySimpleService.selectUpdateSimpleStaff(caseIds);
//            Console.log(new Date() + "====TBL_CASE_SIMPLE_STAFF待更新失败记录 " + errorStaff.size() + " 条====");
//
//            // 更新失败案件
//            tblCaseSimpleService.updateSimpleCaseError(errorBasic, errorPower, errorStaff);
//            log.setDataCount(errorBasic.size());
//            StringBuffer content = new StringBuffer();
//            content.append("TBL_CASE_SIMPLE_BASIC失败待更新记录："+errorBasic.size()+"条,");
//            content.append("TBL_CASE_SIMPLE_POWER失败待更新记录："+errorPower.size()+"条,");
//            content.append("TBL_CASE_SIMPLE_STAFF失败待更新记录："+errorStaff.size()+"条。");
//            //更新日志表数据，进行逻辑删除
//            tblErrorLogsService.batchDelete("TBL_CASE_SIMPLE_BASIC");
//            log.setCode(ResultEnum.SUCCESS.getCode());
//            log.setContent(content.toString());
//            return new ResultData(ResultEnum.SUCCESS).setMessage("执行简易案件共享-更新上传失败的数据成功");
//        } catch (Exception e) {
//            log.setContent("执行简易案件共享-更新上传失败的数据失败：" + e.getMessage() + e);
//            log.setCode(ResultEnum.FAIL.getCode());
//            log.setDataCount(0);
//            return new ResultData(ResultEnum.FAIL).setMessage("执行简易案件共享-更新上传失败的数据失败");
//        } finally {
//            //保存日志
//            log.setCreateTime(new Date());
//            log.setEndTime(new Date());
//            iSysLogService.save(log);
//        }
    }

    public void timedTask() {
        ISysConfigService myiSysConfigService = (ISysConfigService) ApplicationContextUtil.getBean("iSysConfigService");

        ThreadUtil.execute(() -> {
            String url = myiSysConfigService.getValueforName("toAddSimple");
            log.info("…………开始执行简易案件共享-插入新增数据………" + url);
            Console.log("…………开始执行简易案件共享-插入新增数据………" + url);
            HttpUtil.get(url);
        });
    }
}
