package com.bdsoft.caseShare.utils;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.bdsoft.caseShare.model.jtb.CheckJtbVo;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.jtb.CommonCaseCfjdxx3;
import com.bdsoft.caseShare.model.jtb.StaffInfo;
import com.bdsoft.caseShare.vo.CaseJtbInfoCommonDC0003Vo;
import jdk.nashorn.internal.runtime.Undefined;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * @author pc
 * 交通部案件信息数据校验DC0003
 */
public class CaseJtbCommonCheckutil3 {
    public static String NEED_TO_CHECK = "";

    /**
     * 校验-DC0003
     **/
    public static CheckJtbVo checkDC0003(CommonCaseCfjdxx3 one) throws Exception {
        Field[] fields = one.getClass().getDeclaredFields();
        Boolean checkFlg = true;
        String checkMsg = "";
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK.contains(fieldName)) {
                    Object obj = getFieldCheckByName(fieldName, new CaseJtbCommonCheckutil3(), one);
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
            return new CheckJtbVo(checkFlg, checkMsg);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage(), e);
        }
    }


    /**
     * 根据属性名获取校验属性的结果
     */
    private static Object getFieldCheckByName(String fieldName, Object o, CommonCaseCfjdxx3 one) {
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
     * 校验通过
     *
     * @param fieldName 校验的属性名
     **/
    public static CheckJtbVo OK(String fieldName) {
        return new CheckJtbVo(true, "校验" + fieldName + "通过");
    }

    /**
     * 校验不通过
     *
     * @param fieldName 校验的属性名
     * @param msg       校验不通过原因
     **/
    public static CheckJtbVo NOOK(String fieldName, String msg) {
        return new CheckJtbVo(false, "校验" + fieldName + "不通过，" + msg);
    }

    public static String parseScriptJsonStringWithNullValue(Object obj) {
        if (obj == null || (obj instanceof Undefined)) {
            return null;
        }
        return JSON.toJSONString(obj, SerializerFeature.WriteMapNullValue, SerializerFeature.WriteDateUseDateFormat);

    }

    public static CommonCaseCfjdxx3 getCommonCase3(CaseJtbInfoCommonDC0003Vo input) {
        CommonCaseCfjdxx3 res = new CommonCaseCfjdxx3();

        // 案件数据
        res.setCaseId(input.getCaseNum());
        res.setCaseNo(input.getBdbh());
        res.setCurrentCasesLink("处罚决定");
        res.setLawArea(input.getLawArea());
        res.setDecisionOfPunishment(JtbCaseutil.getDecisionOfPunishment(input.getCaseResultCode(), input.getCaseResult()));
        res.setNoPunishment(JtbCaseutil.getNoPunishmentNew(res.getDecisionOfPunishment(), input.getCqhczyj(), input.getCbryj()));
        res.setPunishDate(Dateutil.dateToDateTime(input.getPunishDecisionTime()));
        res.setBasisOfPunishment(input.getCfYj());
        res.setPunishmentType(JtbCaseutil.transPunishWay(input.getPunishWayCode()));
        // 处罚金额，元，只填数字
        if (!StrUtil.isEmpty(res.getPunishmentType()) && res.getPunishmentType().contains("03")) {
            if (input.getPunisMoney() != null) {
                res.setAmountOfPunishment(String.format("%.2f", input.getPunisMoney()));
                if (input.getPunisMoney() > 0) {
                    if (!StrUtil.isEmptyIfStr(res.getAmountOfPunishment())) {
                        if (res.getAmountOfPunishment().endsWith(".00")) {
                            res.setAmountOfPunishment(res.getAmountOfPunishment().replace(".00", ""));
                        } else if (res.getAmountOfPunishment().endsWith("0")) {
                            res.setAmountOfPunishment(res.getAmountOfPunishment().substring(0, res.getAmountOfPunishment().length() - 1));
                        }
                    }
                } else if (input.getPunisMoney().equals(Double.valueOf(0))) {
                    res.setAmountOfPunishment("0");
                }
            }
        }
        res.setIfMajorCase(input.getIfMajorCase());
        res.setIfLegalReview(input.getIfLegalReview());
        res.setLegalReviewDate(Dateutil.dateToDateTime(input.getLegalReviewDate()));
        res.setLegalReviewOpinions(input.getLegalReviewOpinions());
        res.setLegalReviewer(input.getLegalReviewer());
        res.setIfDiscuss(input.getIfDiscuss());
        res.setDiscussionDate(Dateutil.dateToDateTime(input.getDiscussionDate()));
        res.setIsSelfDefence(input.getIsSelfDefence());
        res.setIsHoldHearing(input.getIsHoldHearing());
        res.setWitnessesTime(Dateutil.dateToDateTime(input.getWitnessesTime()));
        res.setConclusionOfHearing(input.getConclusionOfHearing());
        List<StaffInfo> staffList = new ArrayList<>();
        StaffInfo staff = new StaffInfo();
        staff.setStaffName(input.getEnforcePeople1Name());
        staff.setCertificateNo(input.getEnforcePeople1Code());
        staffList.add(staff);
        staff = new StaffInfo();
        staff.setStaffName(input.getEnforcePeople2Name());
        staff.setCertificateNo(input.getEnforcePeople2Code());
        staffList.add(staff);
        res.setStaffInfo(staffList);
        res.setOrgName(input.getOrgName());
        res.setOrgId(input.getOrgId());
        res.setRegionCode(JtbCaseutil.transRegionCode(input.getSsqy()));
        return res;
    }
}
