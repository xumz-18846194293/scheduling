package com.bdsoft.caseShare.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.sfj.OneSimpleCase;
import com.bdsoft.caseShare.model.sfj.PunishCaseSimpleInfo;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author pc
 * 司法局一般案件数据校验
 */
public class CaseSimpleCaseCheckUtil {
    // TBL_CASE_SIMPLE_BASIC表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_BASIC = "id,caseCode,enforcementDate,registrantDate,filingDate,closedDate,registrant,name,partyType,citizenName,citizenCardType,citizenCardCode," +
            "citizenSex,citizenAddress,citizenCompany,selfemployedCharteredCode,selfemployedAddress,selfemployedName,selfemployedType,selfemployedCompoase," +
            "selfemployedManager,selfemployedContactWay,principal,organizationCode,contactPhoneLegalperson,companyName,principalType,address," +
            "otherOrganName,otherOrganPhoneNum,otherOrganCompanyName,otherOrganCode,otherOrganAddress,otherOrganType," +
            "isPunishment,isWarn,isFine,fineSum,administration,isInternet,isBureau,isInterentTrueFalse,isBureauTrueFalse,isMobile,mobileNo,longitude,latitude,punishmentCode,punishmentDate,punishDecisionExecutDate,createDate,dataSource ,isDelete,updateDate,updateFlag,infoSource,sourceCode";

    // TBL_CASE_SIMPLE_POWER表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_POWER = "id,caseId,powerId,powerCode,powerName,updateDate,infoSource,updateFlag,sourceCode,isDelete";

    // TBL_CASE_SIMPLE_STAFF表需要校验的字段对应的属性名
    public static String NEED_TO_CHECK_STAFF = "id,caseId,identityId,officeName,cardCode,subjectId,updateDate,infoSource,updateFlag,sourceCode,isDelete";

    /**
     * 校验-简易案件
     **/
    public static CheckResultVo checkSimple(OneSimpleCase one) throws Exception {
        // basic表的约束校验
        Field[] fieldsBasic = one.getBasic().getClass().getDeclaredFields();
        // power表的约束校验
        Field[] fieldsPower = one.getPower().getClass().getDeclaredFields();
        // staff表的约束校验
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
                    Object obj = getFieldCheckByNameBasic(fieldName, new CaseSimpleCaseCheckUtil(), one.getBasic());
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
                    Object obj = getFieldCheckByNamePower(fieldName, new CaseSimpleCaseCheckUtil(), one.getPower());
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
                    Object obj1 = getFieldCheckByNameStaff(fieldName, new CaseSimpleCaseCheckUtil(), one.getStaff().get(0));
                    Object obj2 = getFieldCheckByNameStaff(fieldName, new CaseSimpleCaseCheckUtil(), one.getStaff().get(1));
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
            return new CheckResultVo(checkFlg, checkMsg);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e);
        }
    }

    /**
     * 校验-ID也就是主键
     * 要求：不得为空
     **/
    public static CheckResultVo checkId(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2Id(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3Id(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo checkCaseCode(TblCaseSimpleBasic one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCaseCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-与主表关联的CASE_ID
     * 要求：不得为空
     **/
    public static CheckResultVo check2CaseId(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3CaseId(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo check3IdentityId(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo check3OfficeName(TblCaseSimpleStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getOfficeName())) {
            return NOOK(fieldName, "为空");
        } else if ("null".equals(one.getOfficeName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法编号
     * 要求：必填
     **/
    public static CheckResultVo check3CardCode(TblCaseSimpleStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getCardCode())) {
            return NOOK(fieldName, "为空");
        } else if ("null".equals(one.getCardCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法人员所在机构ID
     * 要求：必填
     **/
    public static CheckResultVo check3SubjectId(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo check2PowerId(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check2PowerCode(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check2PowerName(TblCaseSimplePower one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getPowerName())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * 校验-执法检查日期
     * 要求：必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkEnforcementDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkRegistrantDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkFilingDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkClosedDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkRegistrant(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkPartyType(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkContactPhoneCitizen(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenCardType(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenCardCode(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenSex(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenAddress(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCitizenCompany(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedCharteredCode(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedAddress(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedType(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedCompoase(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedManager(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkSelfemployedContactWay(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkPrincipal(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOrganizationCode(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkContactPhoneLegalperson(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkCompanyName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkPrincipalType(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkAddress(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganPhoneNum(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganCompanyName(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganCode(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganAddress(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkOtherOrganType(TblCaseSimpleBasic one, String fieldName) {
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
     * 校验-是否作出处罚
     * 要求：必填（1是,2否）
     **/
    public static CheckResultVo checkIsPunishment(TblCaseSimpleBasic one, String fieldName) {
        if (StrUtil.isBlankIfStr(one.getIsPunishment())) {
            return NOOK(fieldName, "为空");
        } else {
            switch (one.getIsPunishment()) {
                case 1:
                case 2:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getIsPunishment());
            }
        }
    }

    /**
     * 校验-是否警告
     * 要求：必填(1是、0否)
     **/
    public static CheckResultVo checkIsWarn(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsFine(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkFineSum(TblCaseSimpleBasic one, String fieldName) {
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
     * 校验-(0 :轻微违法无危害后果；1:初次违法危害后果轻微)
     * 要求：当isPunishment为2时必填
     **/
    public static CheckResultVo checkAdministration(TblCaseSimpleBasic one, String fieldName) {
        // 先校验isPunishment
        CheckResultVo vo = checkIsPunishment(one, "isPunishment");
        if (vo.getCheckFlg() && one.getIsFine() == 2) {
            switch (one.getAdministration()) {
                case 0:
                case 1:
                    return OK(fieldName);
                default:
                    return NOOK(fieldName, "不是指定字典表值：" + one.getAdministration());
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-案件是否推送“互联网+监管”系统(1是0否)
     * 要求：必填
     **/
    public static CheckResultVo checkIsInternet(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsBureau(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsInterentTrueFalse(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsBureauTrueFalse(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsMobile(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkMobileNo(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkLongitude(TblCaseSimpleBasic one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-纬度
     * 要求：无
     **/
    public static CheckResultVo checkLatitude(TblCaseSimpleBasic one, String fieldName) {
        return OK(fieldName);
    }

    /**
     * 校验-处罚决定书文号
     * 要求：当isPunishment为1时必填，并且处罚决定书文号不能重复
     **/
    public static CheckResultVo checkPunishmentCode(TblCaseSimpleBasic one, String fieldName) {
        // 先校验isPunishment
        CheckResultVo vo = checkIsPunishment(one, "isPunishment");
        if (vo.getCheckFlg() && one.getIsPunishment() == 1) {
            if (StrUtil.isBlankIfStr(one.getPunishmentCode())) {
                return NOOK(fieldName, "为空");
            } else {
                return OK(fieldName);
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-处罚决定书日期
     * 要求：当isPunishment为1时必填,格式 yyyy-MM-dd hh:mm，不能超过当前日期
     **/
    public static CheckResultVo checkPunishmentDate(TblCaseSimpleBasic one, String fieldName) {
        // 先校验isPunishment
        CheckResultVo vo = checkIsPunishment(one, "isPunishment");
        if (vo.getCheckFlg() && one.getIsPunishment() == 1) {
            if (StrUtil.isBlankIfStr(one.getPunishmentDate())) {
                return NOOK(fieldName, "为空");
            } else {
                if (DateUtil.date().after(one.getPunishmentDate())) {
                    return OK(fieldName);
                } else {
                    return NOOK(fieldName, "不能超过当前日期");
                }
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-处罚执行日期
     * 要求：当isPunishment为1时必填,格式 yyyy-MM-dd，不能超过当前日期
     **/
    public static CheckResultVo checkPunishDecisionExecutDate(TblCaseSimpleBasic one, String fieldName) {
        // 先校验isPunishment
        CheckResultVo vo = checkIsPunishment(one, "isPunishment");
        if (vo.getCheckFlg() && one.getIsPunishment() == 1) {
            if (StrUtil.isBlankIfStr(one.getPunishDecisionExecutDate())) {
                return NOOK(fieldName, "为空");
            } else {
                if (DateUtil.date().after(one.getPunishDecisionExecutDate())) {
                    return OK(fieldName);
                } else {
                    return NOOK(fieldName, "不能超过当前日期");
                }
            }
        } else {
            return vo;
        }
    }

    /**
     * 校验-创建时间
     * 要求：必填
     **/
    public static CheckResultVo checkCreateDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkDataSource(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo checkIsDelete(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2IsDelete(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3IsDelete(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo checkUpdateDate(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2UpdateDate(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3UpdateDate(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo checkUpdateFlag(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2UpdateFlag(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3UpdateFlag(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo checkInfoSource(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2InfoSource(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3InfoSource(TblCaseSimpleStaff one, String fieldName) {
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
    public static CheckResultVo checkSourceCode(TblCaseSimpleBasic one, String fieldName) {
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
    public static CheckResultVo check2SourceCode(TblCaseSimplePower one, String fieldName) {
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
    public static CheckResultVo check3SourceCode(TblCaseSimpleStaff one, String fieldName) {
        if (StrUtil.isEmptyIfStr(one.getSourceCode())) {
            return NOOK(fieldName, "为空");
        } else {
            return OK(fieldName);
        }
    }

    /**
     * basic根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByNameBasic(String fieldName, Object o, TblCaseSimpleBasic one) {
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
    private static Object getFieldCheckByNamePower(String fieldName, Object o, TblCaseSimplePower one) {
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
    private static Object getFieldCheckByNameStaff(String fieldName, Object o, TblCaseSimpleStaff one) {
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
     * @return List<OneSimpleCase>
     */
    public static List<OneSimpleCase> transformAndFilter(List<PunishCaseSimpleInfo> list) {
        List<OneSimpleCase> resList = new ArrayList<>();

        if (list != null && list.size() > 0) {
            OneSimpleCase newOne;
            for (PunishCaseSimpleInfo one : list) {
                // 对案件进行过滤，案件状态不符合要求的不推送
//                if (filterCase(one)) {
                newOne = new OneSimpleCase();
                // 组装成OneSimpleCase
                newOne = transformSimple(one);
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
    public static Boolean filterCase(PunishCaseSimpleInfo one) {
        Boolean res = false;
        if ("SIMPLE_FLOW".equals(one.getCaseTypeCode())) {
            if ("OLD_CF".equals(one.getSysCode())) {
                // 老处罚
                if (one.getCaseResultCode().contains("CFJA") || one.getCaseResultCode().contains("JABG") || one.getCaseResultCode().contains("GD")) {
                    if (one.getAjztbm().contains("JABG") || one.getAjztbm().contains("GD") || one.getAjztbm().contains("BJ")) {
                        if ("JCAJ".equals(one.getCaseSourceCode())) {
                            if (BigDecimal.ZERO.compareTo(one.getPunisMoney()) == 0) {
                                res = true;
                            }
                        }
                    }
                }
            } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
                // 网约车
                if (one.getCaseResultCode().contains("CFJA") || one.getCaseResultCode().contains("JABG") || one.getCaseResultCode().contains("GD")) {
                    if (one.getAjztbm().contains("JABG") || one.getAjztbm().contains("GD") || one.getAjztbm().contains("BJ")) {
                        res = true;
                    }
                }
            } else if ("ZFXTBAXT".equals(one.getSysCode())) {
                // 新系统
                if (!StrUtil.isEmptyIfStr(one.getCaseResultCode())) {
                    if (one.getCaseResultCode().contains("CFJA") || one.getCaseResultCode().contains("JABG") || one.getCaseResultCode().contains("GD")) {
                        if (one.getAjztbm().contains("JABG") || one.getAjztbm().contains("GD") || one.getAjztbm().contains("BJ")) {
                            res = true;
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
     * @return OneSimpleCase
     */
    public static OneSimpleCase transformSimple(PunishCaseSimpleInfo one) {
        OneSimpleCase res = new OneSimpleCase();
        TblCaseSimpleBasic basic = new TblCaseSimpleBasic();
        TblCaseSimplePower power = new TblCaseSimplePower();
        List<TblCaseSimpleStaff> staff = new ArrayList<>();
        TblCaseSimpleStaff staff1 = new TblCaseSimpleStaff();
        TblCaseSimpleStaff staff2 = new TblCaseSimpleStaff();

        if ("OLD_CF".equals(one.getSysCode())) {
            // 老处罚使用caseNum关联主表和附属表
            basic.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            basic.setCaseCode(one.getCaseNum());
            power.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            power.setCaseId(one.getCaseNum());
            staff1.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            staff2.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            staff1.setCaseId(one.getCaseNum());
            staff2.setCaseId(one.getCaseNum());
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode()) || "ZFXTBAXT".equals(one.getSysCode())) {
            // 其他网约车和新系统使用bdbh关联主表和附属表
            basic.setId(one.getCaseNum());
            basic.setCaseCode(one.getBdbh());
            power.setId(one.getCaseNum());
            power.setCaseId(one.getBdbh());
            staff1.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            staff2.setId(UUID.randomUUID().toString().replaceAll("-", ""));
            staff1.setCaseId(one.getBdbh());
            staff2.setCaseId(one.getBdbh());
        }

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

        //设置默认的 部门ID 和部门名称 总队下的 都默认总队
        if (!"733".equals(one.getOrganId()) &&//怀柔区交通局
                "734".equals(one.getOrganId()) &&//平谷区交通局
                !"738".equals(one.getOrganId()) &&//房山区交通局
                !"740".equals(one.getOrganId()) &&//顺义区交通局
                !"741".equals(one.getOrganId()) &&//昌平区交通局
                !"742".equals(one.getOrganId()) &&//大兴区交通局
                !"737".equals(one.getOrganId()) &&//门头沟区交通局
                !"736".equals(one.getOrganId()) &&//延庆区交通局
                !"735".equals(one.getOrganId()) &&//密云区交通局
                !"739".equals(one.getOrganId())) {//通州区交通委员会
            //装载数据来源部门id
            one.setOrganId("119");
            //数据来源部门名称
            one.setOrganName("北京市交通运输综合执法总队");
        }else{
            //装载数据来源部门id
            basic.setOrganId(one.getOrganId());
            //数据来源部门名称
            basic.setOrganName(one.getOrganName());
        }


        basic.setEnforcementDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMDHM_PATTERN));
        basic.setRegistrantDate(Dateutil.strToDate(one.getCjsj(), Dateutil.YMDHM_PATTERN));
        basic.setFilingDate(Dateutil.strToDate(one.getCheckStartTime(), Dateutil.YMDHM_PATTERN));
        basic.setClosedDate(Dateutil.strToDate(one.getCaseCloseTime(), Dateutil.YMDHM_PATTERN));
        basic.setRegistrant(one.getEnforcePeople1Name());
        basic.setName("关于对当事人" + one.getDsrmc() + one.getClph() + "号车违反" + one.getWfsyflfg() + one.getIllegalActivities() + "问题");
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
            if(StrUtil.isBlankIfStr(one.getZcxsbm())){
                basic.setPrincipalType("9900");
            }else{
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
            if(StrUtil.isBlankIfStr(one.getZcxsbm())){
                basic.setOtherOrganType("9900");
            }else{
                basic.setOtherOrganType(one.getZcxsbm());
            }
        } else if ("INDIV_BUSI".equals(one.getPartyTypeCode())) {
            basic.setPartyType(4);
            basic.setSelfemployedCharteredCode(one.getTyshxydm());
            basic.setSelfemployedAddress(one.getDwdz());
            basic.setSelfemployedName(one.getDwmc());
            basic.setSelfemployedType(one.getJyfsbm());
            if(StrUtil.isBlankIfStr(one.getZcxsbm())){
                basic.setSelfemployedCompoase("9900");
            }else{
                basic.setSelfemployedCompoase(one.getZcxsbm());
            }
            basic.setSelfemployedManager(one.getDsrmc());
            basic.setSelfemployedContactWay(one.getDsrlxdh());
        } else {
            basic.setPartyType(9);
        }
        basic.setIsPunishment(1);
        if ("2".equals(basic.getIsPunishment())) {
            if (StrUtil.isEmptyIfStr(one.getAdministration())) {
                basic.setAdministration(0);
            } else {
                basic.setAdministration(one.getAdministration());
            }
        }

        if (!StrUtil.isEmptyIfStr(one.getPunishWay()) && one.getPunishWay().contains("警告")) {
            basic.setIsWarn(1);
        } else {
            basic.setIsWarn(0);
        }
        if (!StrUtil.isEmptyIfStr(one.getPunisMoney()) && one.getPunisMoney().compareTo(BigDecimal.valueOf(Long.valueOf(0))) == 1) {
            basic.setIsFine(1);
        } else {
            basic.setIsFine(0);
        }
        basic.setFineSum(one.getPunisMoney());
        basic.setIsInternet(one.getIsInternet());
        basic.setIsBureau(one.getIsBureau());
        basic.setIsInterentTrueFalse(one.getIsInterentTrueFalse());
        basic.setIsBureauTrueFalse(one.getIsBureauTrueFalse());
        basic.setIsMobile(one.getIsMobile());
        basic.setMobileNo(one.getMobileNo());
        basic.setLongitude(one.getLongitude());
        basic.setLatitude(one.getLatitude());
        basic.setPunishmentCode(one.getBdbh());
        basic.setPunishmentDate(Dateutil.strToDate(one.getPunishDecisionWordTime(), Dateutil.YMDHM_PATTERN));
        basic.setPunishDecisionExecutDate(Dateutil.strToDate(one.getPunishDecisionTime(), Dateutil.YMD_PATTERN));
        basic.setOrganizationCodeType(null);

        basic.setCreateDate(new Date());
        basic.setDataSource(1);
        basic.setIsDelete(0);

        basic.setUpdateDate(new Date());
        power.setUpdateDate(new Date());
        staff1.setUpdateDate(new Date());
        staff2.setUpdateDate(new Date());
        basic.setUpdateFlag("1");
        power.setUpdateFlag("1");
        staff1.setUpdateFlag("1");
        staff2.setUpdateFlag("1");
        basic.setSourceCode("DMQZJ");
        power.setSourceCode("DMQZJ");
        staff1.setSourceCode("DMQZJ");
        staff2.setSourceCode("DMQZJ");
        power.setIsDelete(0);
        staff1.setIsDelete(0);
        staff2.setIsDelete(0);
        if ("OLD_CF".equals(one.getSysCode())) {
            basic.setInfoSource(1);
            power.setInfoSource(1);
            staff1.setInfoSource(1);
            staff1.setInfoSource(1);
        } else if ("WLYYCZQCJGFWXT".equals(one.getSysCode())) {
            basic.setInfoSource(2);
            power.setInfoSource(2);
            staff1.setInfoSource(2);
            staff2.setInfoSource(2);
        } else if ("ZFXTBAXT".equals(one.getSysCode())) {
            basic.setInfoSource(3);
            power.setInfoSource(3);
            staff1.setInfoSource(3);
            staff2.setInfoSource(3);
        }
        if ("SIMPLE_FLOW".equals(one.getCaseTypeCode())) {
            res.setBasic(basic);
            res.setPower(power);
            staff.add(staff1);
            staff.add(staff2);
            res.setStaff(staff);
        }
        return res;
    }
}
