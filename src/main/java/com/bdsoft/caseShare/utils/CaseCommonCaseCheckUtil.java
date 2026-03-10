package com.bdsoft.caseShare.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.bdsoft.caseShare.entity.sfj.*;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.sfj.OneCommonCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author pc
 * 司法局一般案件数据校验
 */
public class CaseCommonCaseCheckUtil {
    // TBL_CASE_COMMON_BASIC表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_BASIC = "id,caseCode,name,registrant,enforcementDate,registrantDate,caseSource,filingNumber,"
            + "filingDate,partyType,citizenName,contactPhoneCitizen,citizenCardType,citizenCardCode,citizenSex,citizenAddress,citizenCompany,"
            + "selfemployedCharteredCode,selfemployedAddress,selfemployedName,selfemployedType,selfemployedCompoase,selfemployedManager,selfemployedContactWay,"
            + "principal,organizationCode,contactPhoneLegalperson,companyName,principalType,address,otherOrganName,otherOrganPhoneNum,otherOrganCompanyName,"
            + "otherOrganCode,otherOrganAddress,otherOrganType,currentState,otherDetailContent,surveyEndDate,isHearing,hearingDate,"
            + "hearingHoldDate,isOrderCorrect,correctType,correctStartdate,correctEnddate,isCollectiveDiscussion,illegalEvidenceType,"
            // 还没开始写
//            + "informingbookDeliveryDate,punishmentCode,punishmentDate,pdSentDate,sentWay,detainPermitDays,startdateWithhold,enddateWithhold,confiscateMoney,confiscateProMon,dtainDays,startdateDetain,"
//            + "enddateDetain,isWarn,isFine,fineSum,isOrderClosure,isRevokeLicense,isTdLicense,isConfiscate,isConfisProperty,isOther,isDtain,"
//            + "startdateOrderClosure,enddateOrderClosure,orderClosureDetail,isReportCriticism,isLowerGrade,lowerGradeHis,lowerGradeNew,lowerGradeDate,"
//            + "isOrderShut,orderShutDate,isLimitBusiness,startdateLimitBusiness,"
//            + "enddateLimitBusiness,limitBusinessDetail,isLimitProduce,startdateLimitProduce,enddateLimitProduce,limitProduceDetail,"
//            + "isPartyExecution,partyActivePerforDate,"
//            + "isOrganEnforce,organEnforcementDate,isPeoplecourtActualExec,courtActualExeDate,"
//            "administration,"
//            + ",illegalDescript,"
//            + "collectiveDiscussionResult,legalExaminaResult,collectiveDiscussionDate,legalExaminaDate,isInternet,isBureau,isInterentTrueFalse,isBureauTrueFalse"
//            + "isMobile,mobileNo,longitude,latitude,closedDate,closedCaseInfo,closedState,"
//            + ",,"
//            + ",,,,isForce,"
//            + "isLimitFree,isDistress,isDtainProperty,isFress,isOrtherForce,isPlot,"
//            + ","
//            + ",isPartyExecution,partyActivePerforDate,"
//            + "isOrganEnforce,organEnforcementDate,isPeoplecourtActualExec,courtActualExeDate,postponedToDelay,applyDateDelay,approvalDateDelay,deadlineStage,"
//            + "applyDateStage,approvalDateStage,stagesExection,delayedExection"
            + ",createDate,dataSource,isDelete,updateDate,updateFlag,infoSource,sourceCode";
    // TBL_CASE_COMMON_POWER表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_POWER = "id,caseId,powerId,powerCode,powerName,updateDate,infoSource,updateFlag,sourceCode,isDelete";
    // TBL_CASE_COMMON_STAFF表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_STAFF = "id,caseId,identityId,officeName,cardCode,subjectId,updateDate,infoSource,updateFlag,sourceCode,isDelete";
    // TBL_CASE_COMMON_INSPECTION表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_INSPECTION = "id,caseId,inspectionCode,inspectionObject,inspectionItem,inspectionDate,inspectionAddress,inspectionType,inspectionMethod,updateDate,infoSource,updateFlag,sourceCode,isDelete";
    public static String NEED_TO_CHECK_COMPLAIN = "id,caseId,complainWorkOrder,complainDate,updateDate,infoSource,sourceCode,updateFlag";
    public static String NEED_TO_CHECK_REPORT = "id,caseId,reportWorkOrder,reportDate,updateDate,infoSource,sourceCode,updateFlag";
    public static String NEED_TO_CHECK_ELSE = "id,caseId,updateDate,infoSource,sourceCode,updateFlag";

    public static String NEED_TO_CHECK_ASSIGN = "assignName,assignDate";

    public static String NEED_TO_CHECK_PARALLEL = "organmoveId,organmoveDate";

    /**
     * 校验-一般案件
     **/
    public static CheckResultVo checkCommon(OneCommonCase one) throws Exception {
        Field[] fieldsBasic = one.getBasic().getClass().getDeclaredFields();
        Field[] fieldsPower = one.getPower().getClass().getDeclaredFields();
        Field[] fieldsStaff = one.getStaff().getClass().getDeclaredFields();
        Boolean checkFlg = true;
        String checkMsg = "";
        try {
            // basic
            for (Field field : fieldsBasic) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK_BASIC.contains(fieldName)) {
                    Object obj = getFieldCheckByNameBasic(fieldName, new CaseCommonCaseCheckUtil(), one.getBasic());
                    if (obj != null) {
                        CheckResultVo vo = (CheckResultVo) obj;
                        if (!vo.getCheckFlg()) {
                            // 有字段校验不通过就停止
                            checkFlg = vo.getCheckFlg();
                            checkMsg = vo.getCheckMsg();
                            break;
                        }
                    } else {
                        throw new Exception("转换CheckResultVo失败");
                    }
                }
            }
            // power
            for (Field field : fieldsPower) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK_POWER.contains(fieldName)) {
                    Object obj = getFieldCheckByNamePower(fieldName, new CaseCommonCaseCheckUtil(), one.getPower());
                    if (obj != null) {
                        CheckResultVo vo = (CheckResultVo) obj;
                        if (!vo.getCheckFlg()) {
                            // 有字段校验不通过就停止
                            checkFlg = vo.getCheckFlg();
                            checkMsg = vo.getCheckMsg();
                            break;
                        }
                    } else {
                        throw new Exception("转换CheckResultVo失败");
                    }
                }
            }
            // staff
            for (Field field : fieldsStaff) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK_STAFF.contains(fieldName)) {
                    Object obj1 = getFieldCheckByNameStaff(fieldName, new CaseCommonCaseCheckUtil(), one.getStaff().get(0));
                    Object obj2 = getFieldCheckByNameStaff(fieldName, new CaseCommonCaseCheckUtil(), one.getStaff().get(1));
                    if (obj1 != null) {
                        CheckResultVo vo = (CheckResultVo) obj1;
                        if (!vo.getCheckFlg()) {
                            // 有字段校验不通过就停止
                            checkFlg = vo.getCheckFlg();
                            checkMsg = vo.getCheckMsg();
                            break;
                        }
                    } else {
                        throw new Exception("转换CheckResultVo失败");
                    }
                    if (obj2 != null) {
                        CheckResultVo vo = (CheckResultVo) obj2;
                        if (!vo.getCheckFlg()) {
                            // 有字段校验不通过就停止
                            checkFlg = vo.getCheckFlg();
                            checkMsg = vo.getCheckMsg();
                            break;
                        }
                    } else {
                        throw new Exception("转换CheckResultVo失败");
                    }
                }
            }
            // 根据案件来源
            if (one.getBasic().getCaseSource() == 1) {
                Field[] fieldsInspection = one.getInspection().getClass().getDeclaredFields();
                for (Field field : fieldsInspection) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_INSPECTION.contains(fieldName)) {
                        Object obj = getFieldCheckByNameInspection(fieldName, new CaseCommonCaseCheckUtil(), one.getInspection());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            } else if (one.getBasic().getCaseSource() == 2) {
                Field[] fieldsComplain = one.getComplain().getClass().getDeclaredFields();
                for (Field field : fieldsComplain) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_COMPLAIN.contains(fieldName)) {
                        Object obj = getFieldCheckByNameComplain(fieldName, new CaseCommonCaseCheckUtil(), one.getComplain());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            } else if (one.getBasic().getCaseSource() == 3) {
                Field[] fieldsReport = one.getReport().getClass().getDeclaredFields();
                for (Field field : fieldsReport) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_REPORT.contains(fieldName)) {
                        Object obj = getFieldCheckByNameReport(fieldName, new CaseCommonCaseCheckUtil(), one.getReport());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            } else if (one.getBasic().getCaseSource() == 4) {
                Field[] fieldsAssign = one.getAssign().getClass().getDeclaredFields();
                for (Field field : fieldsAssign) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_ASSIGN.contains(fieldName)) {
                        Object obj = getFieldCheckByNameAssign(fieldName, new CaseCommonCaseCheckUtil(), one.getAssign());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            } else if (one.getBasic().getCaseSource() == 5) {
                Field[] fieldsParallel = one.getParallel().getClass().getDeclaredFields();
                for (Field field : fieldsParallel) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_REPORT.contains(fieldName)) {
                        Object obj = getFieldCheckByNameParallel(fieldName, new CaseCommonCaseCheckUtil(), one.getParallel());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            } else if (one.getBasic().getCaseSource() == 7) {
                Field[] fieldsElseOne = one.getElseOne().getClass().getDeclaredFields();
                for (Field field : fieldsElseOne) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    // 如果需要校验
                    if (NEED_TO_CHECK_ELSE.contains(fieldName)) {
                        Object obj = getFieldCheckByNameElse(fieldName, new CaseCommonCaseCheckUtil(), one.getElseOne());
                        if (obj != null) {
                            CheckResultVo vo = (CheckResultVo) obj;
                            if (!vo.getCheckFlg()) {
                                // 有字段校验不通过就停止
                                checkFlg = vo.getCheckFlg();
                                checkMsg = vo.getCheckMsg();
                                break;
                            }
                        } else {
                            throw new Exception("转换CheckResultVo失败");
                        }
                    }
                }
            }
            return new CheckResultVo(checkFlg, checkMsg);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e);
        }
    }

    /**
     * 校验-当前状态
     * 要求： 01立案、02调查取证、03作出处罚决定、04处罚决定执行、05结案）不可为空	必填
     **/
    public static CheckResultVo checkCurrentState(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCurrentState())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getCurrentState()) {
                case "01":
                case "02":
                case "03":
                case "04":
                case "05":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getCurrentState());
            }
        }
    }

    /**
     * 校验-立案号
     * 要求： 必填
     **/
    public static CheckResultVo checkFilingNumber(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getFilingNumber())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-案件来源
     * 要求： (1现场检查、2投诉、3举报、4上级交办、5其他机关移送（平行移送）、6媒体曝光、7其他、8其他机关移送（上级交办）)	必填
     **/
    public static CheckResultVo checkCaseSource(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseSource())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getCaseSource()) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getCaseSource());
            }
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo checkId(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 工单号
     * 必填
     **/
    public static CheckResultVo check02ComplainWorkOrder(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getComplainWorkOrder())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 工单号
     * 必填
     **/
    public static CheckResultVo check03ReportWorkOrder(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getReportWorkOrder())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 投诉日期
     * 必填,格式 yyyy-MM-dd hh:mm，不 能超过当前日期不可为空并且不能 超过当前时间
     **/
    public static CheckResultVo check02ComplainDate(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getComplainDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getComplainDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 交办日期
     * 必填,格式 yyyy-MM-dd，不能超过 当前日期不可为空并且不能超过当 前时间
     **/
    public static CheckResultVo check04AssignDate(TblCaseCommonAssign one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getAssignDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getAssignDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 上级机关名称
     * 必填
     **/
    public static CheckResultVo check04AssignName(TblCaseCommonAssign one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getAssignName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 移送部门 ID
     * 必填
     **/
    public static CheckResultVo check05OrganmoveId(TblCaseCommonParallel one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getOrganmoveId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 移送日期
     * 必填,格式 yyyy-MM-dd，不能超过 当前日期不可为空并且不能超过当 前时间
     **/
    public static CheckResultVo check05OrganmoveDate(TblCaseCommonParallel one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getOrganmoveDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getOrganmoveDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 举报日期
     * 必填,格式 yyyy-MM-dd hh:mm，不 能超过当前日期不可为空并且不能 超过当前时间
     **/
    public static CheckResultVo check03ReportDate(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getReportDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getReportDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check2Id(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check3Id(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check01Id(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check02Id(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check03Id(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo check07Id(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo checkCaseCode(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法检查日期
     * 要求：必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkEnforcementDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getEnforcementDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getEnforcementDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 校验-登记日期
     * 要求：必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkRegistrantDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getRegistrantDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getRegistrantDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 校验-立案日期
     * 要求：必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkFilingDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getFilingDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getFilingDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 校验-结案日期
     * 要求：必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkClosedDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getClosedDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getClosedDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 校验-登记人
     * 要求：必填
     **/
    public static CheckResultVo checkRegistrant(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getRegistrant())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-案件名称
     * 要求：必填
     **/
    public static CheckResultVo checkName(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getName())) {
            return NOOK(fieldName, "为空");
        } else if (one.getName().contains("null")) {
            return NOOK(fieldName, "存在null值");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-当事人类型
     * 要求：1	个人
     * * 2	法人
     * * 3	非法人组织
     * * 4	个体工商户
     * * 9	其他
     **/
    public static CheckResultVo checkPartyType(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getPartyType())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getPartyType()) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 9:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getPartyType());
            }
        }
    }

    /**
     * 校验-个人-姓名
     * 要求：当 partyType 为 1 时必填
     **/
    public static CheckResultVo checkCitizenName(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                if (StrUtil.isBlankIfStr(one.getCitizenName())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个人-联系方式
     * 要求：当 partyType 为 1 时不限制
     **/
    public static CheckResultVo checkContactPhoneCitizen(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                return OK(fieldName);
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个人-证件类型（参考6.2）
     * 要求：当 partyType 为 1 时必填
     * * 01	居民身份证
     * * 02	驾驶证
     * * 03	护照
     * * 04	港澳居民来往内地通行证
     * * 05	台湾居民来往大陆通行证
     * * 06	军官证
     * * 07	士兵证
     * * 99	其他
     **/
    public static CheckResultVo checkCitizenCardType(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                if (StrUtil.isBlankIfStr(one.getCitizenCardType())) {
                    return NOOK(fieldName, "为空");
                } else {
                    switch (one.getCitizenCardType()) {
                        case "01":
                        case "02":
                        case "03":
                        case "04":
                        case "05":
                        case "06":
                        case "07":
                        case "99":
                            return OK(fieldName);
                        default:
                            return NOOK(fieldName, "不是指定字典表值：" + one.getCitizenCardType());
                    }
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个人-证件号码
     * 要求：当 partyType 为 1 时必填
     **/
    public static CheckResultVo checkCitizenCardCode(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                if (StrUtil.isBlankIfStr(one.getCitizenCardCode())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个人-性别（参考6.3）
     * 要求：当 partyType 为 1 时必填
     * * 1	 男
     * * 2	 女
     **/
    public static CheckResultVo checkCitizenSex(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                if (StrUtil.isBlankIfStr(one.getCitizenSex())) {
                    return NOOK(fieldName, "为空");
                } else {
                    switch (one.getCitizenSex()) {
                        case 1:
                        case 2:
                            return OK(fieldName);
                        default:
                            return NOOK(fieldName, "不是指定字典表值：" + one.getCitizenSex());
                    }
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个人-住址
     * 要求：当 partyType 为 1 时必填
     **/
    public static CheckResultVo checkCitizenAddress(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                if (StrUtil.isBlankIfStr(one.getCitizenAddress())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-公民单位
     * 要求：无
     **/
    public static CheckResultVo checkCitizenCompany(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 1) {
                return OK(fieldName);
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-统一社会信用代码
     * 要求：当 partyType 为 4 时必填
     **/
    public static CheckResultVo checkSelfemployedCharteredCode(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedCharteredCode())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-经营场所
     * 要求：当 partyType 为 4 时必填
     **/
    public static CheckResultVo checkSelfemployedAddress(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedAddress())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-名称
     * 要求：当 partyType 为 4 时必填
     **/
    public static CheckResultVo checkSelfemployedName(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedName())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-类型（参考6.5） TODO
     * 要求：当 partyType 为 4 时必填
     * * 当无二级字段值，可直接输入一级字段值；
     * * 当所选类型存在二级，此字段必须输入二级字段值，无需输入一级字段值
     **/
    public static CheckResultVo checkSelfemployedType(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedType())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-组成形式（参考6.4）
     * 要求：当 partyType 为 4 时必填
     * * 01	 个人经营
     * * 02	 家庭经营
     **/
    public static CheckResultVo checkSelfemployedCompoase(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedCompoase())) {
                    return NOOK(fieldName, "为空");
                } else {
                    switch (one.getSelfemployedCompoase()) {
                        case "01":
                        case "02":
                            return OK(fieldName);
                        default:
                            return NOOK(fieldName, "不是指定字典表值：" + one.getSelfemployedCompoase());
                    }
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-经营者
     * 要求：当 partyType 为 4 时必填
     **/
    public static CheckResultVo checkSelfemployedManager(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                if (StrUtil.isBlankIfStr(one.getSelfemployedManager())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-个体工商户-联系方式
     * 要求：无
     **/
    public static CheckResultVo checkSelfemployedContactWay(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 4) {
                return OK(fieldName);
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-姓名
     * 要求：当 partyType 为 2 时必填
     **/
    public static CheckResultVo checkPrincipal(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                if (StrUtil.isBlankIfStr(one.getPrincipal())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-统一社会信用代码
     * 要求：当 partyType 为 2 时必填
     **/
    public static CheckResultVo checkOrganizationCode(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                if (StrUtil.isBlankIfStr(one.getOrganizationCode())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-联系电话（法人或其他组织）
     * 要求：无
     **/
    public static CheckResultVo checkContactPhoneLegalperson(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                return OK(fieldName);
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-单位名称
     * 要求：当 partyType 为 2 时必填
     **/
    public static CheckResultVo checkCompanyName(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                if (StrUtil.isBlankIfStr(one.getCompanyName())) {
                    return NOOK(fieldName, "为空");
                } else if ("/".equals(one.getCompanyName())) {
                    return NOOK(fieldName, "不能为/");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-类型（参考6.5）
     * 要求：当 partyType 为 2 时必填
     **/
    public static CheckResultVo checkPrincipalType(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                if (StrUtil.isBlankIfStr(one.getPrincipalType())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-法人-地址
     * 要求：当 partyType 为 2 时必填
     **/
    public static CheckResultVo checkAddress(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 2) {
                if (StrUtil.isBlankIfStr(one.getAddress())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-负责人姓名
     * 要求：当 partyType 为 3 时必填
     **/
    public static CheckResultVo checkOtherOrganName(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                if (StrUtil.isBlankIfStr(one.getOtherOrganName())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-联系方式
     * 要求：无
     **/
    public static CheckResultVo checkOtherOrganPhoneNum(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                return OK(fieldName);
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-机构名称
     * 要求：当 partyType 为 3 时必填
     **/
    public static CheckResultVo checkOtherOrganCompanyName(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                if (StrUtil.isBlankIfStr(one.getOtherOrganCompanyName())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-统一社会信用代码
     * 要求：当 partyType 为 3 时必填
     **/
    public static CheckResultVo checkOtherOrganCode(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                if (StrUtil.isBlankIfStr(one.getOtherOrganCode())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-地址
     * 要求：当 partyType 为 3 时必填
     **/
    public static CheckResultVo checkOtherOrganAddress(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                if (StrUtil.isBlankIfStr(one.getOtherOrganAddress())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-非法人组织-类型（参考6.5）
     * 要求：当 partyType 为 3 时必填
     **/
    public static CheckResultVo checkOtherOrganType(TblCaseCommonBasic one, String fieldName) {
        // 当事人类型校验通过下
        CheckResultVo vo = checkPartyType(one, "partyType");
        if (vo.getCheckFlg()) {
            if (one.getPartyType() == 3) {
                if (StrUtil.isBlankIfStr(one.getOtherOrganType())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-当事人为其他的描述
     **/
    public static CheckResultVo checkOtherDetailContent(TblCaseCommonBasic one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-是否警告
     * 要求：必填(1是、0否)
     **/
    public static CheckResultVo checkIsWarn(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsWarn())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsWarn()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsWarn());
            }
        }
    }

    /**
     * 校验-是否罚款
     * 要求：必填(1是、0否)
     **/
    public static CheckResultVo checkIsFine(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsFine())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsFine()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsFine());
            }
        }
    }

    /**
     * 校验-罚款金额
     * 要求：行政处罚方式为罚款时，罚款金额（fineSum）不可为空或0
     **/
    public static CheckResultVo checkFineSum(TblCaseCommonBasic one, String fieldName) {
        // 先校验是否罚款
        CheckResultVo vo = checkIsFine(one, "isFine");
        if (vo.getCheckFlg() && one.getIsFine() == 1) {
            if (StrUtil.isBlankIfStr(one.getFineSum())) {
                return NOOK(fieldName, "为空");
            } else if (one.getFineSum().compareTo(BigDecimal.ZERO) == 0) {
                return NOOK(fieldName, "为0");
            } else if (one.getFineSum().compareTo(BigDecimal.ZERO) == -1) {
                return NOOK(fieldName, "小于0");
            } else {
                return OK(fieldName);
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-案件是否推送“互联网+监管”系统(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsInternet(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsInternet())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsInternet()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsInternet());
            }
        }
    }

    /**
     * 校验-案件是否推送经信局系统(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsBureau(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsBureau())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsBureau()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsBureau());
            }
        }
    }

    /**
     * 校验-案件是否已经推送到“互联网+监管”系统(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsInterentTrueFalse(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsInterentTrueFalse())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsInterentTrueFalse()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsInterentTrueFalse());
            }
        }
    }

    /**
     * 校验-案件是否已经推送到经信局系统(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsBureauTrueFalse(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsBureauTrueFalse())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsBureauTrueFalse()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsBureauTrueFalse());
            }
        }
    }

    /**
     * 校验-是否移动端办理案件(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsMobile(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsMobile())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsMobile()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsMobile());
            }
        }
    }

    /**
     * 校验-移动端设备号
     * 要求：当isMobile为1时，移动端设备号必填
     **/
    public static CheckResultVo checkMobileNo(TblCaseCommonBasic one, String fieldName) {
        CheckResultVo vo = checkIsMobile(one, "isMobile");
        if (vo.getCheckFlg()) {
            if (one.getIsMobile() == 1) {
                if (StrUtil.isBlankIfStr(one.getMobileNo())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-经度
     * 要求：无
     **/
    public static CheckResultVo checkLongitude(TblCaseCommonBasic one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-纬度
     * 要求：无
     **/
    public static CheckResultVo checkLatitude(TblCaseCommonBasic one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-创建时间
     * 要求：必填
     **/
    public static CheckResultVo checkCreateDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getCreateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-数据来源
     * 要求：０系统录入１前置机导入
     **/
    public static CheckResultVo checkDataSource(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getDataSource())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getDataSource()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getDataSource());
            }
        }
    }

    /**
     * 校验-数据删除标识
     * 要求：０未删除１已删除
     **/
    public static CheckResultVo checkIsDelete(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsDelete())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsDelete()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsDelete());
            }
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check2CaseId(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check3CaseId(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check01CaseId(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check02CaseId(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check03CaseId(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check07CaseId(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法人员ID
     * 要求：必填
     **/
    public static CheckResultVo check3IdentityId(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIdentityId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法人员姓名
     * 要求：必填
     **/
    public static CheckResultVo check3OfficeName(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getOfficeName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法编号
     * 要求：必填
     **/
    public static CheckResultVo check3CardCode(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCardCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法人员所在机构ID
     * 要求：必填
     **/
    public static CheckResultVo check3SubjectId(TblCaseCommonStaff one, String fieldName) {
//        if (StrUtil.isEmptyIfStr(one.getSubjectId())) {
//            return NOOK(fieldName, "为空");
//        } else {
        return OK(fieldName);
//        }
    }

    /**
     * 校验-职权ID
     * 要求：必填
     **/
    public static CheckResultVo check2PowerId(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getPowerId())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-职权编号
     * 要求：必填,必填，且根据职权ID查到的职权编号需跟此职权编号保持一致
     **/
    public static CheckResultVo check2PowerCode(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getPowerCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-职权名称
     * 要求：必填,必填，且根据职权ID查到的职权编号需跟此职权编号保持一致
     **/
    public static CheckResultVo check2PowerName(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getPowerName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }


    /**
     * 校验-数据删除标识
     * 要求：０未删除１已删除
     **/
    public static CheckResultVo check2IsDelete(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsDelete())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsDelete()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsDelete());
            }
        }
    }

    /**
     * 校验-数据删除标识
     * 要求：０未删除１已删除
     **/
    public static CheckResultVo check3IsDelete(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsDelete())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsDelete()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsDelete());
            }
        }
    }

    /**
     * 校验-数据删除标识
     * 要求：０未删除１已删除
     **/
    public static CheckResultVo check01IsDelete(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsDelete())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsDelete()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsDelete());
            }
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo checkUpdateDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check2UpdateDate(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check3UpdateDate(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check01UpdateDate(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check02UpdateDate(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check03UpdateDate(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-插入新记录时的系统时间
     * 要求：必填
     **/
    public static CheckResultVo check07UpdateDate(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateDate())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo checkUpdateFlag(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check2UpdateFlag(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check3UpdateFlag(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check01UpdateFlag(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check02UpdateFlag(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check03UpdateFlag(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-执法单位插入或更新记录时，将此字段更新为“1”，以标识记录是否在共享后有变化。交委向法制办共享此为“1”的数据，共享后，会将此字段更新为“0”。
     * 要求：
     **/
    public static CheckResultVo check07UpdateFlag(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getUpdateFlag())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getUpdateFlag()) {
                case "0":
                case "1":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getUpdateFlag());
            }
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo checkInfoSource(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check2InfoSource(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check3InfoSource(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check01InfoSource(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check02InfoSource(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check03InfoSource(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分系统来源
     * 要求：老处罚1，网约车2，新系统3
     **/
    public static CheckResultVo check07InfoSource(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInfoSource())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo checkSourceCode(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check2SourceCode(TblCaseCommonPower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check3SourceCode(TblCaseCommonStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check01SourceCode(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check02SourceCode(TblCaseCommonComplain one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check03SourceCode(TblCaseCommonReport one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-区分是老80共享还是数据中心共享
     * 要求：OLD80老80前置机，DMQZJ数据中心共享
     **/
    public static CheckResultVo check07SourceCode(TblCaseCommonElse one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 检查单号
     * 要求：必填
     **/
    public static CheckResultVo check01InspectionCode(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInspectionCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 检查对象
     * 要求：必填
     **/
    public static CheckResultVo check01InspectionObject(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInspectionObject())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 检查事项
     * 要求：
     **/
    public static CheckResultVo check01InspectionItem(TblCaseCommonInspection one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 检查日期
     * 要求：必填,格式 yyyy-MM-dd，不能超 过当前日期不可为空并且不能超过当前 时间
     **/
    public static CheckResultVo check01InspectionDate(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInspectionDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getInspectionDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 检查地点
     * 要求：必填
     **/
    public static CheckResultVo check01InspectionAddress(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInspectionAddress())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 检查类型
     * 要求：必填 00日常检查、01双随机、02专项、03勘察、04其他
     **/
    public static CheckResultVo check01InspectionType(TblCaseCommonInspection one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInspectionType())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getInspectionType()) {
                case "00":
                case "01":
                case "02":
                case "03":
                case "04":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getInspectionType());
            }
        }
    }

    /**
     * 调查终结日期
     * 必填,格式 yyyy-MM-dd hh:mm， 不能超过当前日期
     **/
    public static CheckResultVo checkSurveyEndDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSurveyEndDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getSurveyEndDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 告知书送达日期
     * 必填,格式 yyyy-MM-dd hh:mm， 不能超过当前日期
     */
    public static CheckResultVo checkInformingbookDeliveryDate(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getInformingbookDeliveryDate())) {
            return NOOK(fieldName, "为空");
        } else {
            if (DateUtil.date().after(one.getInformingbookDeliveryDate())) {
                return OK(fieldName);
            } else {
                return NOOK(fieldName, "不能超过当前日期");
            }
        }
    }

    /**
     * 是否听证（0不听证、1听证）
     * 必填
     */
    public static CheckResultVo checkIsHearing(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsHearing())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsHearing()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsHearing());
            }
        }
    }

    /**
     * 听证日期
     * 当isHearing为1时，听证日期（hearingDate）不可为空
     */
    public static CheckResultVo checkHearingDate(TblCaseCommonBasic one, String fieldName) {
        // 是否听证校验通过下
        CheckResultVo vo = checkIsHearing(one, "isHearing");
        if (vo.getCheckFlg()) {
            if (one.getIsHearing() == 1) {
                if (StrUtil.isBlankIfStr(one.getHearingDate())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 听证举行日期
     * 当isHearing为1时，听证日期（hearingHoldDate）不可为空
     */
    public static CheckResultVo checkHearingHoldDate(TblCaseCommonBasic one, String fieldName) {
        // 是否听证校验通过下
        CheckResultVo vo = checkIsHearing(one, "isHearing");
        if (vo.getCheckFlg()) {
            if (one.getIsHearing() == 1) {
                if (StrUtil.isBlankIfStr(one.getHearingHoldDate())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 调查取证环节责令改正（0不调查取证、1调查取证）
     * 必填
     */
    public static CheckResultVo checkIsOrderCorrect(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsOrderCorrect())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsOrderCorrect()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsOrderCorrect());
            }
        }
    }

    /**
     * 责令改正类型（ 1当场改正、2限期改正	当isOrderCorrect为1时，不可为空
     */
    public static CheckResultVo checkCorrectType(TblCaseCommonBasic one, String fieldName) {
        // 调查取证环节责令改正校验通过下
        CheckResultVo vo = checkIsOrderCorrect(one, "isOrderCorrect");
        if (vo.getCheckFlg()) {
            if (one.getIsOrderCorrect() != null && one.getIsOrderCorrect() == 1) {
                if (StrUtil.isBlankIfStr(one.getCorrectType())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 责令改正开始日期
     * 当correctType为2时，不可为空
     */
    public static CheckResultVo checkCorrectStartdate(TblCaseCommonBasic one, String fieldName) {
        // 责令改正类型校验通过下
        CheckResultVo vo = checkCorrectType(one, "correctType");
        if (vo.getCheckFlg()) {
            if (one.getCorrectType() != null && one.getCorrectType() == 2) {
                if (StrUtil.isBlankIfStr(one.getCorrectStartdate())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 责令改正结束日期	当correctType为2时，不可为空
     */
    public static CheckResultVo checkCorrectEnddate(TblCaseCommonBasic one, String fieldName) {
        // 责令改正类型校验通过下
        CheckResultVo vo = checkCorrectType(one, "correctType");
        if (vo.getCheckFlg()) {
            if (one.getCorrectType() != null && one.getCorrectType() == 2) {
                if (StrUtil.isBlankIfStr(one.getCorrectEnddate())) {
                    return NOOK(fieldName, "为空");
                } else {
                    return OK(fieldName);
                }
            } else {
                return vo;
            }
        } else {
            return vo;
        }
    }

    /**
     * 是否集体讨论（0不集体讨论、1集体讨论）
     * 必填
     */
    public static CheckResultVo checkIsCollectiveDiscussion(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIsCollectiveDiscussion())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsCollectiveDiscussion()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsCollectiveDiscussion());
            }
        }
    }

    /**
     * 必填
     * 证据类型 (01 书证， 02 物证，03 试听资 料，04 电子数据，05 证人证言，06 当事人 陈述，07 鉴定意见， 08 勘验笔录、现场笔 录)
     */
    public static CheckResultVo checkIllegalEvidenceType(TblCaseCommonBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getIllegalEvidenceType())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIllegalEvidenceType()) {
                case "01":
                case "02":
                case "03":
                case "04":
                case "05":
                case "06":
                case "07":
                case "08":
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIllegalEvidenceType());
            }
        }
    }

    /**
     * @param one
     * @param fieldName
     * @return
     */
    public static CheckResultVo check01InspectionMethod(TblCaseCommonInspection one, String fieldName) {
//        if (StrUtil.isEmptyIfStr(one.getInspectionMethod())) {
//            return NOOK(fieldName, "为空");
//        } else {
        return OK(fieldName);
//        }
    }

    /**
     * basic根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameBasic(String fieldName, Object o, TblCaseCommonBasic one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * power根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNamePower(String fieldName, Object o, TblCaseCommonPower one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check2" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * staff根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameStaff(String fieldName, Object o, TblCaseCommonStaff one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check3" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * inspection根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameInspection(String fieldName, Object o, TblCaseCommonInspection one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check01" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * complain根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameComplain(String fieldName, Object o, TblCaseCommonComplain one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check02" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * report根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameReport(String fieldName, Object o, TblCaseCommonReport one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check03" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * assign根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameAssign(String fieldName, Object o, TblCaseCommonAssign one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check04" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * parallel根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameParallel(String fieldName, Object o, TblCaseCommonParallel one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check05" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * else根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameElse(String fieldName, Object o, TblCaseCommonElse one) {
        try {
            String firstLetter = fieldName.substring(0, 1).toUpperCase();
            String getter = "check07" + firstLetter + fieldName.substring(1);
            Method method = o.getClass().getMethod(getter, new Class[]{one.getClass(), String.class});
            Object value = method.invoke(o, new Object[]{one, fieldName});
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 校验通过
     *
     * @param fieldName 校验的属性名
     **/
    public static CheckResultVo OK(String fieldName) {
        return new CheckResultVo(true, "校验" + fieldName + "通过");
    }

    /**
     * 校验不通过
     *
     * @param fieldName 校验的属性名
     * @param msg       校验不通过原因
     **/
    public static CheckResultVo NOOK(String fieldName, String msg) {
        return new CheckResultVo(false, "校验" + fieldName + "不通过，" + msg);
    }

    /**
     * 根据身份证件类型和号码获取性别
     *
     * @param citizenCardType 身份证件类型
     * @param citizenCardCode 身份证件号码
     * @return Integer
     */
    public static Integer transformCitizenSex(String citizenCardType, String citizenCardCode) {
        Integer sex = null;
        if (!StrUtil.isEmptyIfStr(citizenCardType)) {
            // 证件类型为01-身份证且有身份证号的，根据身份证号判断性别
            if ("01".equals(citizenCardType) && !StrUtil.isEmptyIfStr(citizenCardCode)) {
                sex = getSex(citizenCardCode);
            }
        }
        return sex;
    }

    // 本地测试
    public static void main(String[] args) {
        TXyRecordsPunishSjtw bean = new TXyRecordsPunishSjtw();
        try {
            bean.setCfCflb("罚款,");
//            bean = transformCfCflb(bean);
//            CheckResultVo vo = checkSgs(bean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据身份证号判断用户性别
     *
     * @param cardNo
     * @return
     */
    public static Integer getSex(String cardNo) {
        Integer sex = null;
        String sexStr = StrUtil.EMPTY;
        try {
            if (cardNo.length() == 15) {
                sexStr = cardNo.substring(14, 15);
            } else if (cardNo.length() == 18) {
                sexStr = cardNo.substring(16, 17);
            }
            int sexNo = Integer.parseInt(sexStr);
            sex = sexNo % 2 == 0 ? 2 : 1;
        } catch (Exception e) {
            System.out.println("根据身份证号获取性别异常：cardNo===" + cardNo + "===");
        }
        return sex;
    }

    /**
     * 对案件进行推送过滤、校验及案件信息组装
     *
     * @param list 处罚决定日期和案件类型限制了的的可以insert的案件信息
     * @return List<OneCommonCase>
     */
    public static List<OneCommonCase> transformAndFilter(List<PunishCaseCommonInfo> list) {
        List<OneCommonCase> resList = new ArrayList<>();
        if (list != null && list.size() > 0) {
            OneCommonCase newOne;
            for (PunishCaseCommonInfo one : list) {
                // 对案件进行过滤，案件状态不符合要求的不推送
//                if (filterCase(one)) {
                newOne = new OneCommonCase();
                // 组装成OneCommonCase
                newOne = transformCommon(one);
                resList.add(newOne);
//                }
            }
        }
        return resList;
    }

    /**
     * 对案件进行推送过滤
     *
     * @param one 处罚决定日期和案件类型限制了的的可以insert的案件信息
     * @return Boolean true通过过滤
     */
    public static Boolean filterCase(PunishCaseCommonInfo one) {
        Boolean res = false;
        // 一般案件
        if ("GENERAL_FLOW".equals(one.getCaseTypeCode()) || "MAJOR_FLOW".equals(one.getCaseTypeCode())) {
            if (!StrUtil.isEmptyIfStr(one.getCaseResultCode()) && (one.getCaseResultCode().contains("CFJA") || one.getCaseResultCode().contains("JABG") || one.getCaseResultCode().contains("GD"))) {
                if (one.getAjztbm().contains("JABG") || one.getAjztbm().contains("GD") || one.getAjztbm().contains("BJ")) {
                    // 老系统不看这个字段，处罚金额大于零都是处罚结案，新系统和网约车系统，新系统区分这三种，网约车有处罚结案
                    boolean old_cf = "OLD_CF".equals(one.getSysCode()) && one.getPunisMoney() != null && one.getPunisMoney().compareTo(BigDecimal.ZERO) == 1;
//                    boolean other = !StrUtil.isEmptyIfStr(one.getCheckResult()) && (one.getCheckResult().contains("处罚结案") || one.getCheckResult().contains("不予处罚结案") || one.getCheckResult().contains("终止调查，撤案"));
                    boolean other = !StrUtil.isEmptyIfStr(one.getCheckResult()) && (one.getCheckResult().contains("处罚结案"));
                    if (old_cf || other) {
                        if ("OLD_CF".equals(one.getSysCode())) {
                            switch (one.getCaseSourceCode()) {
//                            punishCase "ZCAJ":
//                            punishCase "LDJB":
                                case "TSAJ":
                                case "JBAJ":
                                case "FXCZF":
                                case "QT":
//                            punishCase "AJYS":
                                case "JCAJ":
                                case "QTLY":
                                    res = true;
                                    break;
                                default:
                                    res = false;
                                    break;
                            }
                        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
                            switch (one.getCaseSourceCode()) {
                                case "JBAJ":
                                case "WSJC":
                                case "TSAJ":
                                case "JCAJ":
//                            punishCase "AJYS":
                                    res = true;
                                    break;
                                default:
                                    res = false;
                                    break;
                            }
                        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
                            switch (one.getCaseSourceCode()) {
//                                punishCase "LDJB":
                                case "QTLY":
//                                punishCase "WNYJ":
//                                punishCase "TSAJ":
//                                punishCase "AJYS":
                                case "JCAJ":
                                case "WSJC":
                                case "FXCZF":
                                    res = true;
                                    break;
                                default:
                                    res = false;
                                    break;
                            }
                        } else if ("GDJTZFGLXT".equals(one.getSysCode())) {
                            switch (one.getCaseSourceCode()) {
                                case "JCAJ":
                                    res = true;
                                    break;
                                default:
                                    res = false;
                                    break;
                            }
                        }
                    }
                }
            }
        }
        return res;
    }

    /**
     * 对案件进行组装
     *
     * @param one 处罚决定日期和案件类型限制了的的可以insert的案件信息
     * @return OneCommonCase
     */
    public static OneCommonCase transformCommon(PunishCaseCommonInfo one) {
        // 公共字段更新
        Integer infoSource = 0;
        if ("OLD_CF".equals(one.getSysCode())) {
            infoSource = 1;
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
            infoSource = 2;
        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
            infoSource = 3;
        }
        // basic表的ID
        String idBasic = null;
        // basic表的caseCode
        String caseCode = null;
        // basic表的caseId
        String caseId = null;
        if ("OLD_CF".equals(one.getSysCode())) {
            // 老处罚使用caseNum关联主表和附属表
            caseCode = one.getCaseNum();
            caseId = one.getCaseNum();
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode()) || "ZFXTBAXT".equals(one.getSysCode())) {
            // 其他网约车和新系统使用bdbh关联主表和附属表
            idBasic = one.getCaseNum();
            caseCode = one.getBdbh();
            caseId = one.getBdbh();
        }
        OneCommonCase res = new OneCommonCase();
        TblCaseCommonBasic basic = new TblCaseCommonBasic(idBasic, caseCode, infoSource);
        TblCaseCommonPower power = new TblCaseCommonPower(caseId, infoSource,basic.getId());
        List<TblCaseCommonStaff> staff = new ArrayList<>();
        TblCaseCommonStaff staff1 = new TblCaseCommonStaff(caseId, infoSource,basic.getId());
        TblCaseCommonStaff staff2 = new TblCaseCommonStaff(caseId, infoSource,basic.getId());
        TblCaseCommonInspection inspection = new TblCaseCommonInspection(caseId, infoSource,basic.getId());
        TblCaseCommonComplain complain = new TblCaseCommonComplain(caseId, infoSource,basic.getId());
        TblCaseCommonReport report = new TblCaseCommonReport(caseId, infoSource,basic.getId());
        TblCaseCommonElse elseOne = new TblCaseCommonElse(caseId, infoSource,basic.getId());
        TblCaseCommonAssign assign = new TblCaseCommonAssign(caseId, infoSource,basic.getId());
        TblCaseCommonMediaExposure mediaExposure = new TblCaseCommonMediaExposure(caseId, infoSource,basic.getId());
        TblCaseCommonParallel parallel = new TblCaseCommonParallel(caseId, infoSource,basic.getId());
        TblCaseCommonSuperior superior = new TblCaseCommonSuperior(caseId, infoSource,basic.getId());


        power.setPowerId(one.getPowersNum());
        power.setPowerCode(one.getPowersNum());
        power.setPowerName(one.getIllegalActivities());

//        staff1.setIdentityId(one.getEnforcePeople1Sfz());
        staff1.setIdentityId(one.getEnforcePeople1Id());
        staff1.setCardCode(one.getEnforcePeople1Code());
        staff1.setOfficeName(one.getEnforcePeople1Name());
        staff1.setSubjectId(null);

//        staff2.setIdentityId(one.getEnforcePeople2Sfz());
        staff2.setIdentityId(one.getEnforcePeople2Id());
        staff2.setCardCode(one.getEnforcePeople2Code());
        staff2.setOfficeName(one.getEnforcePeople2Name());
        staff2.setSubjectId(null);

        basic.setSubjectId("");
        basic.setDepartmentId("");
        basic.setRegistrant(one.getEnforcePeople1Name());

        //新增字段是否法制审核（1是，0否）
        basic.setIsLegalReview(one.getIsLegalReview());

        //设置默认的 部门ID 和部门名称 总队下的 都默认总队
        if(!"733".equals(one.getOrganId()) &&//怀柔区交通局
                !"738".equals(one.getOrganId()) &&//房山区交通局
                !"740".equals(one.getOrganId()) &&//顺义区交通局
                !"741".equals(one.getOrganId()) &&//昌平区交通局
                !"742".equals(one.getOrganId()) &&//大兴区交通局
                !"737".equals(one.getOrganId()) &&//门头沟区交通局
                !"736".equals(one.getOrganId())){//延庆区交通局
            //装载数据来源部门id
            basic.setOrganId("119");
            //数据来源部门名称
            basic.setOrganName("北京市交通运输综合执法总队");
        }else{
            //装载数据来源部门id
            basic.setOrganId(one.getOrganId());
            //数据来源部门名称
            basic.setOrganName(one.getOrganName());
        }

        /** 一般案件结案信息 **/
        StringBuffer nameSb = new StringBuffer();
        nameSb.append("关于对当事人");
        if ("GR".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        } else if ("QY".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDwmc());
        } else if ("NON_COR_ORG".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        } else if ("INDIV_BUSI".equals(one.getPartyTypeCode())) {
            nameSb.append(one.getDsrmc());
        }
        nameSb.append(one.getClph() + "号车违反" + one.getWfsyflfg() + one.getIllegalActivities() + "问题");
        basic.setName(nameSb.toString());
        basic.setEnforcementDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMD_PATTERN));
        basic.setRegistrantDate(Dateutil.strToDate(one.getCjsj(), Dateutil.YMD_PATTERN));
        basic.setFilingNumber(one.getBdbh());
        basic.setFilingDate(Dateutil.strToDate(one.getRegisterTime(), Dateutil.YMD_PATTERN));
        // GR、QY、NON_COR_ORG、INDIV_BUSI
        if ("GR".equals(one.getPartyTypeCode())) {
            basic.setPartyType(1);
            basic.setCitizenName(one.getDsrmc());
            basic.setContactPhoneCitizen(one.getDsrlxdh());
            basic.setCitizenCardType(one.getDsrsfzjlx());
            basic.setCitizenCardCode(one.getDsrzjhm());
            basic.setCitizenSex(transformCitizenSex(one.getDsrsfzjlx(), one.getDsrzjhm()));
            basic.setCitizenAddress(one.getZs());
            basic.setCitizenCompany(one.getDwmc());
        } else if ("QY".equals(one.getPartyTypeCode())) {
            basic.setPartyType(2);
            basic.setPrincipal(one.getFddbr());
            basic.setContactPhoneLegalperson(one.getDsrlxdh());
            basic.setCompanyName(one.getDwmc());
            basic.setOrganizationCode(one.getTyshxydm());
            basic.setOrganizationCodeType("01");
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setPrincipalType("9900");
            } else {
                basic.setPrincipalType(one.getZcxsbm());
            }
            basic.setAddress(one.getDwdz());
        } else if ("NON_COR_ORG".equals(one.getPartyTypeCode())) {
            basic.setPartyType(3);
            basic.setOtherOrganName(one.getDsrmc());
            basic.setOtherOrganPhoneNum(one.getDsrlxdh());
            basic.setOtherOrganCompanyName(one.getDwmc());
            basic.setOtherOrganCode(one.getTyshxydm());
            basic.setOtherOrganAddress(one.getDwdz());
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setOtherOrganType("9900");
            } else {
                basic.setOtherOrganType(one.getZcxsbm());
            }
        } else if ("INDIV_BUSI".equals(one.getPartyTypeCode())) {
            basic.setPartyType(4);
            basic.setSelfemployedCharteredCode(one.getTyshxydm());
            basic.setSelfemployedAddress(one.getDwdz());
            basic.setSelfemployedName(one.getDsrmc());
            basic.setSelfemployedType(one.getJyfsbm());
            if (StrUtil.isBlankIfStr(one.getZcxsbm())) {
                basic.setSelfemployedCompoase("9900");
            } else {
                basic.setSelfemployedCompoase(one.getZcxsbm());
            }
            basic.setSelfemployedManager(one.getDsrmc());
            basic.setSelfemployedContactWay(one.getDsrlxdh());
        } else {
            basic.setPartyType(9);
            basic.setOtherContent(null);
        }
        String cbr = "";
        if (!StrUtil.isEmptyIfStr(one.getCbr1()) && !"null".equals(one.getCbr1())) {
            cbr = one.getCbr1();
        }
        if (!StrUtil.isEmptyIfStr(one.getCbr2()) && !"null".equals(one.getCbr2())) {
            if (StrUtil.isEmptyIfStr(cbr)) {
                cbr = one.getCbr2();
            } else {
                cbr = cbr + "、" + one.getCbr1();
            }
        }
        basic.setUndertakerName(cbr);
        basic.setUndertakerOpinion(one.getCbryj());
        basic.setUndertakerDate(Dateutil.strToDate(one.getCbrspsj(), Dateutil.YMDHMS_PATTERN));
        basic.setResponsibleName(one.getZdfzr());
        basic.setResponsibleOpinion(one.getZdfzryj());
        basic.setResponsibleDate(Dateutil.strToDate(one.getZdfzrspsj(), Dateutil.YMDHMS_PATTERN));
        basic.setFilingRemarks(one.getLaspbz());
        basic.setCaseBaseContent(one.getLaspwfss());
        basic.setUndertakerId(null);
        /** 一般案件结案信息 **/


        /** 一般案件处罚决定执行 **/
        basic.setIllegalFacts(null);
        basic.setPunishmentCode(one.getBdbh());
        basic.setPunishmentDate(Dateutil.strToDate(one.getPunishDecisionTime(), Dateutil.YMDHM_PATTERN));
        if ("OLD_CF".equals(one.getSysCode()) || "WLYYCZQCJGFWXT".equals(one.getSysCode())) {
            basic.setPdSentDate(Dateutil.strToDate(one.getPunishDecisionWordTime(), Dateutil.YMDHM_PATTERN));
            basic.setPpSentDate(Dateutil.strToDate(one.getTzrq(), Dateutil.YMDHM_PATTERN));
        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
            String sdsj1 = one.getSdsj1();
            if (!StrUtil.isEmptyIfStr(sdsj1) && sdsj1.contains(",")) {
                String[] arr1 = sdsj1.split(",");
                List<String> list1 = Arrays.asList(arr1);
                sdsj1 = Collections.max(list1);
                one.setSdsj1(sdsj1);
            }
            String sdsj2 = one.getSdsj2();
            if (!StrUtil.isEmptyIfStr(sdsj2) && sdsj2.contains(",")) {
                String[] arr2 = sdsj2.split(",");
                List<String> list2 = Arrays.asList(arr2);
                sdsj2 = Collections.max(list2);
                one.setSdsj2(sdsj2);
            }
            basic.setPdSentDate(Dateutil.strToDate(one.getSdsj1(), Dateutil.YMDHM_PATTERN));
            basic.setPpSentDate(Dateutil.strToDate(one.getSdsj2(), Dateutil.YMDHM_PATTERN));
        }
        basic.setSentWay("01");
        if (!StrUtil.isEmptyIfStr(one.getPunishWay()) && one.getPunishWay().contains("警告")) {
            basic.setIsWarn(1);
        } else {
            basic.setIsWarn(0);
        }
        //校验是否罚款 IsFine 罚款金额FineSum
        if (!StrUtil.isEmptyIfStr(one.getFineSum()) && NumberUtil.isNumber(one.getFineSum())) {
            basic.setIsFine(1);
            basic.setFineSum(new BigDecimal(one.getFineSum()));
        } else {
            basic.setIsFine(0);
        }
        if (!StrUtil.isEmptyIfStr(one.getPunishWay())) {
            if (one.getPunishWay().contains("暂扣许可证件")) {
                basic.setIsTdLicense(1);
                basic.setDetainPermitDays(one.getDetainPermitDays());
                basic.setStartdateWithhold(one.getStartdateWithhold());
                basic.setEnddateWithhold(one.getEnddateWithhold());
            } else {
                basic.setIsTdLicense(0);
            }
            if (one.getPunishWay().contains("没收违法所得")) {
                basic.setIsConfiscate(1);
                basic.setConfiscateMoney(one.getConfiscateMoney());
            } else {
                basic.setIsConfiscate(0);
            }
            if (one.getPunishWay().contains("没收非法财物")) {
                basic.setIsConfisProperty(1);
                basic.setConfiscateProMon(String.valueOf(one.getConfiscateProMon()));
            } else {
                basic.setIsConfisProperty(0);
            }
            if (one.getPunishWay().contains("行政拘留")) {
                basic.setIsDtain(1);
                basic.setDtainDays(one.getDtainDays());
                basic.setStartdateDetain(one.getStartdateDetain());
                basic.setEnddateDetain(one.getEnddateDetain());
            } else {
                basic.setIsDtain(0);
            }
            if (one.getPunishWay().contains("吊销许可证或营业执照")) {
                basic.setIsRevokeLicense(1);
            } else {
                basic.setIsRevokeLicense(0);
            }
            if (one.getPunishWay().contains("责令停产停业")) {
                basic.setIsOrderClosure(1);
                basic.setOrderClosureDetail(one.getOrderClosureDetail());
                basic.setStartdateOrderClosure(one.getStartdateOrderClosure());
                basic.setEnddateOrderClosure(one.getEnddateOrderClosure());
            } else {
                basic.setIsOrderClosure(0);
            }
            if (one.getPunishWay().contains("通报批评")) {
                basic.setIsReportCriticism("1");
            } else {
                basic.setIsReportCriticism("0");
            }
            if (one.getPunishWay().contains("降低资质等级")) {
                basic.setIsLowerGrade("1");
                basic.setLowerGradeHis(one.getLowerGradeHis());
                basic.setLowerGradeNew(one.getLowerGradeNew());
                basic.setLowerGradeDate(one.getLowerGradeDate());
            } else {
                basic.setIsLowerGrade("0");
            }
            if (one.getPunishWay().contains("限制开展生产经营活动")) {
                basic.setIsLimitProduce("1");
                basic.setStartdateLimitProduce(one.getStartdateLimitProduce());
                basic.setEnddateLimitProduce(one.getEnddateLimitProduce());
                basic.setLimitProduceDetail(one.getLimitProduceDetail());
            } else {
                basic.setIsLimitProduce("0");
            }
            if (one.getPunishWay().contains("责令关闭")) {
                basic.setIsOrderShut("1");
                basic.setOrderShutDate(one.getOrderShutDate());
            } else {
                basic.setIsOrderShut("0");
            }
            if (one.getPunishWay().contains("限制从业")) {
                basic.setIsLimitBusiness("1");
                basic.setStartdateLimitBusiness(one.getStartdateLimitBusiness());
                basic.setEnddateLimitBusiness(one.getEnddateLimitBusiness());
                basic.setLimitBusinessDetail(one.getLimitBusinessDetail());
            } else {
                basic.setIsLimitBusiness("0");
            }
            basic.setIsOther(0);
            if (!StrUtil.isEmptyIfStr(one.getPunishWay())) {
                if (one.getPunishWay().contains("其他")) {
                    basic.setIsOther(1);
                    basic.setOtherDetailContent(null);
                }
            }
//            closedState结案状态设置
//            01 正常结案、02 撤销立案
//            03 案件移送、04 不予处罚
//            05 撤销原处罚决定
//            06 终止      07 终结
            if (one.getPunishWay().contains("撤销")) {
                basic.setClosedState("02");
            }else if (one.getPunishWay().contains("移送")) {
                basic.setClosedState("03");
            }else if (one.getPunishWay().contains("不予处罚")) {
                basic.setClosedState("04");
            }else if (one.getPunishWay().contains("撤销原处罚决定")) {
                basic.setClosedState("05");
            }else if (one.getPunishWay().contains("终止")) {
                basic.setClosedState("06");
            }else if (one.getPunishWay().contains("终结")) {
                basic.setClosedState("07");
            }else{
                basic.setClosedState("01");
            }

        }
        basic.setIsForce(0);
        basic.setIsLimitFree(0);
        basic.setIsDistress(0);
        basic.setIsDtainProperty(0);
        basic.setIsFress(0);
        basic.setIsOrtherForce(0);
        basic.setIsPlot(null);
        /** 一般案件处罚决定执行 **/


        /** 一般案件处罚信息 **/
        basic.setIsPartyExecution(1);
        basic.setPartyActivePerforDate(Dateutil.strToDate(one.getPunishDecisionTime(), Dateutil.YMD_PATTERN));
        basic.setIsOrganEnforce(0);
        basic.setOrganEnforcementDate(null);
        basic.setIsPeoplecourtActualExec(0);
        basic.setCourtActualExeDate(null);
        basic.setPostponedToDelay(null);
        basic.setApplyDateDelay(null);
        basic.setApprovalDateDelay(null);
        basic.setDeadlineStage(null);
        basic.setApplyDateStage(null);
        basic.setApprovalDateStage(null);
        basic.setStagesExection(null);
        basic.setDelayedExection(null);
        /** 一般案件处罚信息 **/

        /** 一般案件结案信息 **/
        basic.setClosedDate(Dateutil.strToDate(one.getCaseCloseTime(), Dateutil.YMDHM_PATTERN));
        basic.setCurrentState("05");
        basic.setClosedCaseInfo(null);
//        basic.setClosedState("01");
        /** 一般案件结案信息 **/

        /** 更新一般案件调查信息 **/
        if (!StrUtil.isEmptyIfStr(one.getZdfzrspsj())) {
            basic.setSurveyEndDate(Dateutil.strToDate(one.getZdfzrspsj(), Dateutil.YMDHM_PATTERN));
        } else {
            basic.setSurveyEndDate(Dateutil.strToDate(one.getCaseCloseTime(), Dateutil.YMDHM_PATTERN));
        }
        //修改告知书送达日期
        String informingbookDeliveryDate = one.getInformingbookDeliveryDate();
        if (!StrUtil.isEmptyIfStr(informingbookDeliveryDate)) {
            if(informingbookDeliveryDate.contains(",")){
                String[] arr3 = informingbookDeliveryDate.split(",");
                List<String> list3 = Arrays.asList(arr3);
                informingbookDeliveryDate = Collections.max(list3);
            }
            informingbookDeliveryDate = DateUtil.format(DateUtil.parse(informingbookDeliveryDate), "yyyy-MM-dd hh:mm");
            one.setInformingbookDeliveryDate(informingbookDeliveryDate);
        }
        basic.setInformingbookDeliveryDate(Dateutil.strToDate(one.getInformingbookDeliveryDate(), Dateutil.YMD_PATTERN));
        basic.setIsHearing(0);
        basic.setHearingDate(null);
        basic.setHearingHoldDate(null);
        basic.setIsOrderCorrect(0);
        basic.setCorrectType(null);
        basic.setCorrectStartdate(null);
        basic.setCorrectEnddate(null);
        if (one.getIsCollectiveDiscussion() != null && one.getIsCollectiveDiscussion() == 1) {
            basic.setIsCollectiveDiscussion(1);
        } else {
            basic.setIsCollectiveDiscussion(0);
        }
        basic.setIllegalEvidenceType("08");
        basic.setIllegalDescript(null);
        basic.setCollectiveDiscussionResult(null);
        basic.setLegalExaminaResult(null);
        basic.setCollectiveDiscussionDate(Dateutil.strToDate(one.getCollectiveDiscussionDate(), Dateutil.YMD_PATTERN));
        basic.setLegalExaminaDate(null);
        /** 更新一般案件调查信息 **/


        /** 一般案件结案信息 **/
        if (!StrUtil.isEmptyIfStr(one.getCaseSourceCode())) {
            /** 老处罚 **/
            /*
            ZCAJ	转出案件
            LDJB	政府交办
            TSAJ	投诉案件 -> 投诉
            JBAJ	举报案件 -> 举报
            FXCZF	非现场执法 -> 其他
            QT	    其他 -> 其他
            AJYS	案件移送
            JCAJ	检查案件 -> 现场检查
            QTLY	其他来源  -> 其他
            */
            if ("OLD_CF".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                if ("TSAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(2);
                }
                if ("JBAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(3);
                }
                if ("FXCZF".equals(one.getCaseSourceCode()) || "QT".equals(one.getCaseSourceCode()) || "QTLY".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
            }
            /** 网约车 **/
            /*
            JBAJ	举报案件 -> 举报
            WSJC	网上稽查   -> 其他
            TSAJ	投诉案件 -> 投诉
            JCAJ	检查案件 -> 现场检查
            AJYS	案件移送   -> 其他机关移送（平行移送）
            */
            if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                if ("TSAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(2);
                }
                if ("JBAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(3);
                }
                if ("AJYS".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(5);
                }
                if ("WSJC".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
            }
            /** 轨道 **/
            /*
            TSAJ	投诉案件 -> 投诉
            */
            if ("GDJTZFGLXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
            }
            /** 新系统 **/
            /*
            LDJB	上级交办 -> 上级交办
            QTLY	其他来源 ->其他
            AJYS	其他部门移送 -> 其他机关移送（平行移送）
            WNYJ	委内移交 -> 上级交办
            TSAJ	投诉举报
            TSAJ	投诉案件
            AJYS	案件移送 -> 其他机关移送（平行移送）
            JCAJ	检查案件 -> 现场检查
            WSJC	网上稽查 ->其他
            FXCZF	非现场检查 -> 其他
            */
            if ("ZFXTBAXT".equals(one.getSysCode())) {
                if ("JCAJ".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(1);
                }
                // 先不推送   现在新系统录入投诉举报案件没有录入工单号 。可能是关联不上了 新系统没有  但是新系统做的投诉举报案件的原本的信件在ZFXW_TSDJ应该是有的  老处罚系统是不是也会传这个投诉数据呀
                // 一样的  做了案件的都是投诉举报  不会有表扬之类的 TODO
//                if ("TSAJ".equals(one.getCaseSourceCode())) {
//                    basic.setCaseSource(2);
//                    basic.setCaseSource(3);
//                }
                if ("AJYS".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(5);
                }
                if ("QTLY".equals(one.getCaseSourceCode()) || "WSJC".equals(one.getCaseSourceCode()) || "FXCZF".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(7);
                }
                if ("LDJB".equals(one.getCaseSourceCode()) || "WNYJ".equals(one.getCaseSourceCode()) || "SJJB".equals(one.getCaseSourceCode())) {
                    basic.setCaseSource(4);
                }
            }
            if(basic!=null && basic.getCaseSource()!=null){
                // 针对不同来源的案件，组装案件来源的对象数据
                switch (basic.getCaseSource()) {
                    case 1:
                        // 现场检查
                        inspection.setInspectionCode(one.getBdbh());
                        inspection.setInspectionObject(one.getDsrmc());
                        inspection.setInspectionItem(null);
                        inspection.setInspectionDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMD_PATTERN));
                        inspection.setInspectionAddress(one.getAddress());
                        if (StrUtil.isEmptyIfStr(one.getInspectionType())) {
                            inspection.setInspectionType("00");
                        } else {
                            inspection.setInspectionType(one.getInspectionType());
                        }
                        inspection.setInspectionMethod(one.getInspectionMethod());
                        inspection.setInspectionId(one.getInspectionId());
                        break;
                    case 2:
                        // 投诉
                        complain.setComplainSource(one.getComplainSource());
                        complain.setComplainPerson(one.getComplainPerson());
                        complain.setComplainPhone(one.getComplainPhone());
                        complain.setComplainItem(one.getComplainItem());
                        complain.setComplainWorkOrder(one.getComplaintNum());
                        complain.setComplainDate(Dateutil.strToDate(one.getComplainDate(), Dateutil.YMDHMS_PATTERN));
                        break;
                    case 3:
                        // 举报
                        report.setReportSource(one.getComplainSource());
                        report.setReportPerson(one.getComplainPerson());
                        report.setReportPhone(one.getComplainPhone());
                        report.setReportItem(one.getComplainItem());
                        report.setReportWorkOrder(one.getComplaintNum());
                        report.setReportDate(Dateutil.strToDate(one.getComplainDate(), Dateutil.YMDHMS_PATTERN));
                        break;
                    case 4:
                        // 上级交办 TODO 等推送
                        assign.setAssignItem(one.getAssignItem());
                        assign.setAssignName(one.getAssignName());
                        assign.setAssignDate(one.getAssignDate());
                        break;
                    case 5:
                        // 其他机关移送（平行移送）TODO 等推送
                        parallel.setOrganmoveItem(one.getOrganMoveItem());
                        parallel.setOrganmoveId("暂无数据");
                        parallel.setOrganmoveDate(one.getOrganMoveDate());
                        break;
                    case 6:
                        // 媒体曝光 TODO
                        break;
                    case 7:
                        // 其他
                        elseOne.setOtherItem(null);
                        break;
                    case 8:
                        // 其他机关移送（上级交办） TODO
                    default:
                        break;
                }
            }

        }
        basic.setApprovedPerson(null);
        basic.setApprovedDate(null);
        /** 一般案件结案信息 **/

        /** 一般案件不予处罚 **/
        // 不予处罚结案 TODO
        /** 一般案件不予处罚 **/


        basic.setIsInternet(one.getIsInternet());
        basic.setIsBureau(one.getIsBureau());
        basic.setIsInterentTrueFalse(one.getIsInterentTrueFalse());
        basic.setIsBureauTrueFalse(one.getIsBureauTrueFalse());
        basic.setIsMobile(one.getIsMobile());
        basic.setMobileNo(one.getMobileNo());
        basic.setLongitude(one.getLongitude());
        basic.setLatitude(one.getLatitude());
//        basic.setAdministration(one.getAdministration());
        basic.setAdministration(0);

        staff.add(staff1);
        staff.add(staff2);
        if ("GENERAL_FLOW".equals(one.getCaseTypeCode()) || "MAJOR_FLOW".equals(one.getCaseTypeCode())) {
            res.setBasic(basic);
            res.setPower(power);
            res.setStaff(staff);
            if(basic!=null && basic.getCaseSource()!=null){
                if (basic.getCaseSource() == 1) {
                    res.setInspection(inspection);
                }
                if (basic.getCaseSource() == 2) {
                    res.setComplain(complain);
                }
                if (basic.getCaseSource() == 3) {
                    res.setReport(report);
                }
                if (basic.getCaseSource() == 4) {
                    res.setAssign(assign);
                }
                if (basic.getCaseSource() == 5) {
                    res.setParallel(parallel);
                }

                if (basic.getCaseSource() == 7) {
                    res.setElseOne(elseOne);
                }
            }

        }
        return res;
    }
}
