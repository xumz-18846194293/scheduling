package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleBasic;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimplePower;
import com.bdsoft.caseShare.entity.sfj.TblCaseSimpleStaff;
import com.bdsoft.caseShare.mapper.TblCaseSimpleBasicMapper;
import com.bdsoft.caseShare.mapper.TblCaseSimplePowerMapper;
import com.bdsoft.caseShare.mapper.TblCaseSimpleStaffMapper;
import com.bdsoft.caseShare.model.sfj.OneSimpleCase;
import com.bdsoft.caseShare.service.TblCaseSimpleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@DS("slave_2")
public class TblCaseSimpleServiceImpl extends ServiceImpl<TblCaseSimpleBasicMapper, TblCaseSimpleBasic>
        implements TblCaseSimpleService {

    @Autowired
    private TblCaseSimpleBasicMapper simpleBasicMapper;

    @Autowired
    private TblCaseSimplePowerMapper simplePowerMapper;

    @Autowired
    private TblCaseSimpleStaffMapper simpleStaffMapper;

    @Override
    public List<TblCaseSimpleBasic> selectErrorSimple() {
        return simpleBasicMapper.selectSimpleBasicError();
    }

    @Override
    public void insertSimpleCase(List<TblCaseSimpleBasic> basic, List<TblCaseSimplePower> power, List<TblCaseSimpleStaff> staff) {
        if (basic != null && basic.size() > 0) {
            simpleBasicMapper.batchInsertSimpleBasic(basic);
        }
        if (power != null && power.size() > 0) {
            simplePowerMapper.batchInsertSimplePower(power);
        }
        if (staff != null && staff.size() > 0) {
            simpleStaffMapper.batchInsertSimpleStaff(staff);
        }
    }

    @Override
    public List<TblCaseSimpleBasic> selectSimpleCaseError() {
        return simpleBasicMapper.selectSimpleBasicError();
    }

    @Override
    public void updateSimpleCaseError(List<TblCaseSimpleBasic> basic, List<TblCaseSimplePower> power, List<TblCaseSimpleStaff> staff) {
        if (basic != null && basic.size() > 0) {
            // TBL_CASE_SIMPLE_BASIC
            simpleBasicMapper.batchUpdateSimpleBasic(basic);

            // TBL_CASE_SIMPLE_POWER
            simplePowerMapper.batchDeleteSimplePower(basic);
            if (power != null && power.size() > 0) {
                simplePowerMapper.batchInsertSimplePower(power);
            }

            // TBL_CASE_SIMPLE_STAFF
            simpleStaffMapper.batchDeleteSimpleStaff(basic);
            if (staff != null && staff.size() > 0) {
                simpleStaffMapper.batchInsertSimpleStaff(staff);
            }
        }
    }

    @Override
    public void insertOneSimpleCase(OneSimpleCase one) {
        if (one != null && one.getBasic() != null) {
            //查询 caseCode
            QueryWrapper<TblCaseSimpleBasic> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_code",one.getBasic().getCaseCode());
            simpleBasicMapper.delete(queryWrapper);
            simpleBasicMapper.insert(one.getBasic());
        }
        if (one != null && one.getPower() != null) {
            QueryWrapper<TblCaseSimplePower> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_Id",one.getPower().getCaseId());
            simplePowerMapper.delete(queryWrapper);
            simplePowerMapper.insert(one.getPower());
        }
        if (one != null && one.getStaff() != null && one.getStaff().size() > 0) {
            QueryWrapper<TblCaseSimpleStaff> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("case_Id",one.getStaff().get(0).getCaseId());
            simpleStaffMapper.delete(queryWrapper);
            simpleStaffMapper.batchInsertSimpleStaff(one.getStaff());
        }
    }
}
