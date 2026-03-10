package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.mapper.TblCaseCommonBasicMapper;
import com.bdsoft.caseShare.mapper.TblCaseSimpleBasicMapper;
import com.bdsoft.caseShare.mapper.TblCaseSimplePowerMapper;
import com.bdsoft.caseShare.mapper.TblCaseSimpleStaffMapper;
import com.bdsoft.caseShare.model.sfj.PunishCaseSimpleInfo;
import com.bdsoft.caseShare.service.ExtractQuerySimpleService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author shiwei
 */
@Service
@DS("slave_1")
public class ExtractQuerySimpleServiceImpl extends ServiceImpl<TblCaseSimpleBasicMapper, TblCaseSimpleBasic>
        implements ExtractQuerySimpleService {

    @Autowired
    private TblCaseSimpleBasicMapper simpleBasicMapper;

    @Autowired
    private TblCaseSimplePowerMapper simplePowerMapper;

    @Autowired
    private TblCaseSimpleStaffMapper simpleStaffMapper;

    @Autowired
    private TblCaseCommonBasicMapper commonBasicMapper;

    @Override
    public List<TblCaseSimpleBasic> selectInsertSimpleBasic() {
        // 协同办案系统
        List<TblCaseSimpleBasic> basic = simpleBasicMapper.selectInsertSimpleBasic();
        // 老处罚系统
        List<TblCaseSimpleBasic> basicOld = simpleBasicMapper.selectInsertSimpleBasicOld();
        basic.addAll(basicOld);
        return basic;
    }

    @Override
    public List<TblCaseSimpleBasic> selectUpdateSimpleBasic(List<String> caseIds) {
        // 协同办案系统
        List<TblCaseSimpleBasic> basic = simpleBasicMapper.selectUpdateSimpleBasic(caseIds);
        // 老处罚系统
        List<TblCaseSimpleBasic> basicOld = simpleBasicMapper.selectUpdateSimpleBasicOld(caseIds);
        basic.addAll(basicOld);
        return basic;
    }

    @Override
    public List<TblCaseSimplePower> selectInsertSimplePower() {
        // 协同办案系统
        List<TblCaseSimplePower> power = simplePowerMapper.selectInsertSimplePower();
        // 老处罚系统
        List<TblCaseSimplePower> powerOld = simplePowerMapper.selectInsertSimplePowerOld();
        power.addAll(powerOld);
        return power;
    }

    @Override
    public List<TblCaseSimplePower> selectUpdateSimplePower(List<String> caseIds) {
        // 协同办案系统
        List<TblCaseSimplePower> power = simplePowerMapper.selectUpdateSimplePower(caseIds);
        // 老处罚系统
        List<TblCaseSimplePower> powerOld = simplePowerMapper.selectUpdateSimplePowerOld(caseIds);
        power.addAll(powerOld);
        return power;
    }

    @Override
    public List<TblCaseSimpleStaff> selectInsertSimpleStaff() {
        // 协同办案系统
        List<TblCaseSimpleStaff> staff = simpleStaffMapper.selectInsertSimpleStaff();
        // 老处罚系统
        List<TblCaseSimpleStaff> staffOld = simpleStaffMapper.selectInsertSimpleStaffOld();
        staff.addAll(staffOld);
        return staff;
    }

    @Override
    public List<TblCaseSimpleStaff> selectUpdateSimpleStaff(List<String> caseIds) {
        // 协同办案系统
        List<TblCaseSimpleStaff> staff = simpleStaffMapper.selectUpdateSimpleStaff(caseIds);
        // 老处罚系统
        List<TblCaseSimpleStaff> staffOld = simpleStaffMapper.selectUpdateSimpleStaffOld(caseIds);
        staff.addAll(staffOld);
        return staff;
    }

    @Override
    public List<PunishCaseSimpleInfo> selectInsertCaseInfo() {
        // 查询条件
        Map<String, Object> map = new HashMap<>();
        // 案件类型：GENERAL_FLOW一般案件
        map.put("caseTypeCode", "SIMPLE_FLOW");
        // 处罚决定日期开始日期
//        map.put("punishDecisionTime", "20230301000000");
        map.put("punishDecisionTime", "20230101000000");
//        map.put("punishDecisionTime", "20220101000000");
//        map.put("checkStartTime", "20220000000000");
        map.put("ajztNews", Arrays.asList("归档中","已办结"));
        return simpleBasicMapper.selectInsertCaseInfo(map);
    }
}
