package com.bdsoft.caseShare.utils;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.bdsoft.caseShare.model.common.CheckResultVo;
import com.bdsoft.caseShare.model.jtb.*;
import com.bdsoft.caseShare.vo.CaseJtbInfoCommonDC0002Vo;
import jdk.nashorn.internal.runtime.Undefined;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * @author pc
 * 交通部案件信息数据校验DC0002
 */
public class CaseJtbCommonCheckutil2 {
    public static String NEED_TO_CHECK = "";

    /**
     * 校验-DC0002
     **/
    public static CheckJtbVo checkDC0002(CommonCaseLaxx2 one) throws Exception {
        Field[] fields = one.getClass().getDeclaredFields();
        Boolean checkFlg = true;
        String checkMsg = "";
        try {
            for (Field field : fields) {
                field.setAccessible(true);
                String fieldName = field.getName();
                // 如果需要校验
                if (NEED_TO_CHECK.contains(fieldName)) {
                    Object obj = getFieldCheckByName(fieldName, new CaseJtbCommonCheckutil2(), one);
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
    private static Object getFieldCheckByName(String fieldName, Object o, CommonCaseLaxx2 one) {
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

    public static CommonCaseLaxx2 getCommonCase2(CaseJtbInfoCommonDC0002Vo input) {
        CommonCaseLaxx2 res = new CommonCaseLaxx2();

        // 涉案交通工具信息数据包
        List<Object> vehicleConcerned = new ArrayList<>();
        if (!StrUtil.isEmptyIfStr(input.getClph())) {
            VehicleConcerned car = new VehicleConcerned();
            car.setType("营运车辆");
            car.setPlateNumber(input.getClph());
            String plateColor = JtbCaseutil.getPlateColor(input.getPlateColor());
            car.setPlateColor(plateColor);
            vehicleConcerned.add(car);
        }
        if (input.getIdentificationNo() != null && !"".equals(input.getIdentificationNo())) {
            VehicleConcernedShip ship = new VehicleConcernedShip();
            ship.setType("营运船舶");
            // 船舶识别号
            ship.setIdentificationNo(input.getIdentificationNo());
            // 船舶识别号
            ship.setShipName(input.getShipName());
            // 船舶MMSI码
            ship.setMMSINo(input.getMmsino());
            vehicleConcerned.add(ship);
        }
        // 公路治超案件违法事实
        TypicalCaseInfo typicalCaseInfo = null;
        if (false) {
            typicalCaseInfo = new TypicalCaseInfo();
            // 类型名称
            typicalCaseInfo.setType("公路治超案件违法事实");
            // 车辆号牌
            typicalCaseInfo.setCarNo(input.getClph());
            // 车牌颜色
            typicalCaseInfo.setCarNoColor(input.getPlateColor());
            // 车型 todo还要转
            typicalCaseInfo.setCarType(input.getCx());
            // 车辆总重
            typicalCaseInfo.setCarWeight(input.getCarWeight());
            // 超限吨数
            typicalCaseInfo.setOverWeight(input.getOverWeight());
            // 车辆长
            typicalCaseInfo.setCarLen(input.getCarLen());
            // 车辆宽
            typicalCaseInfo.setCarWidth(input.getCarWidth());
            // 车辆高
            typicalCaseInfo.setCarHeight(input.getCarHeight());
            // 超限运输许可证证号
            typicalCaseInfo.setNoOfOverLimit(input.getClyszjh());
            // 驾驶员姓名
            typicalCaseInfo.setDriver(input.getCzmc());
            // 驾驶员驾驶证号
            typicalCaseInfo.setDriverLice(input.getZjzh());
        }
        // 当事人
        List<Object> partyConcerned = new ArrayList<>();
        if ("GR".equals(input.getPartyTypeCode()) || "INDIV_BUSI".equals(input.getPartyTypeCode())) {
            PartyConcernedNaturalPerson person = new PartyConcernedNaturalPerson();
            // 类型
            person.setPartyType("自然人");
            // 姓名
            person.setPartyName(input.getDsrmc());
            // 身份证号
            person.setPartyIdCard(input.getDsrzjhm());
            // 性别
            person.setPartyGender(JtbCaseutil.judgeGender(input.getDsrzjhm()));
            // 年龄
            person.setPartyAge(String.valueOf(JtbCaseutil.countAge(input.getDsrzjhm())));
            // 地址
            person.setPartyAddress(input.getZs());
            // 联系电话
            person.setPartyTel(input.getDsrlxdh());
            partyConcerned.add(person);
        } else if ("QY".equals(input.getPartyTypeCode()) || "NON_COR_ORG".equals(input.getPartyTypeCode())) {
            PartyConcernedLegalPerson company = new PartyConcernedLegalPerson();
            // 类型
            company.setPartyType("企业法人");
            // 单位名称
            company.setPartyUnit(input.getDsrmc());
            // 统一社会信用代码
            company.setPartyId(input.getTyshxydm());
            // 单位法人
            company.setLegalRepresentative(input.getFddbr());
            // 法人身份证号
            company.setPartyIdCard(input.getDsrzjhm());
            // 单位地址
            company.setPartyAddress(input.getDwdz());
            // 单位联系电话
            company.setPartyTel(input.getDsrlxdh());
            partyConcerned.add(company);
        }

        // 案件数据
        res.setCaseId(input.getCaseNum());
        res.setCaseNo(input.getBdbh());
        res.setCurrentCasesLink("立案");
        res.setCaseSource(input.getCaseSource());
        res.setCaseMainPoint(input.getCaseReason());
        res.setLawArea(input.getLawArea());
        res.setViolationCode(input.getIllegalActivitiesCode());
        res.setViolation(input.getIllegalActivities());
        res.setDateOfAcceptingCases(Dateutil.dateToDateTime(input.getRegisterTime()));
        res.setPartyConcerned(partyConcerned);
        res.setVehicleConcerned(vehicleConcerned);
        res.setTimeOfBreakingLaw(Dateutil.dateToDateTime(input.getCheckStartTime()));
        res.setPlaceOfBreakingLaw(input.getAddress());
        res.setAddrCoordinates(input.getJcddjwzbwd() + "," + input.getJcddjwzbjd());
        res.setCaseInfo(input.getWzsy());
        res.setCaseFilingBasis(input.getLayj());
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
        res.setCaseFilingDate(Dateutil.dateToDateTime(input.getRegisterTime()));
        res.setCaseFilingOrganization(input.getOrgName());
        res.setCaseFilingOrganizationId(input.getOrgId());
        res.setIfEnforcementMeasure(JtbCaseutil.getIfEnforcementMeasure(input.getWithholdTypeCode(), input.getWithholdType()));
        res.setEnforcementMeasure(JtbCaseutil.getEnforcementMeasure(input.getWithholdTypeCode(), input.getWithholdType()));
        res.setTypicalCaseInfo(typicalCaseInfo);
        res.setRegionCode(JtbCaseutil.transRegionCode(input.getSsqy()));
        return res;
    }
}
