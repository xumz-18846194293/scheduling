package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonBasic;
import com.bdsoft.caseShare.mapper.*;
import com.bdsoft.caseShare.model.sfj.PunishCaseCommonInfo;
import com.bdsoft.caseShare.service.ExtractQueryCommonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author shiwei
 */
@Service
@DS("slave_1")
public class ExtractQueryCommonServiceImpl extends ServiceImpl<TblCaseCommonBasicMapper, TblCaseCommonBasic> implements ExtractQueryCommonService {
    @Autowired
    private TblCaseCommonBasicMapper commonBasicMapper;

    @Override
    public List<PunishCaseCommonInfo> selectInsertCaseInfo() {
        // 查询条件
        Map<String, Object> map = new HashMap<>();
        // 案件类型：GENERAL_FLOW一般案件
        map.put("caseTypeCode", "GENERAL_FLOW");
        map.put("caseTypeCode1", "MAJOR_FLOW");
        // 处罚决定日期开始日期
        map.put("punishDecisionTime", "20230101000000");
//        map.put("punishDecisionTime", "20220101000000");
//        map.put("checkStartTime", "20220000000000");
        return commonBasicMapper.selectInsertCaseInfo(map);
    }

    @Override
    public List<PunishCaseCommonInfo> selectInsertErroCaseInfo(String erroMsg) {
        // 查询条件
        Map<String, Object> map = new HashMap<>();
        // 案件类型：GENERAL_FLOW一般案件
        map.put("caseTypeCode", "GENERAL_FLOW");
        map.put("caseTypeCode1", "MAJOR_FLOW");
        // 处罚决定日期开始日期
        map.put("punishDecisionTime", "20230101000000");

        map.put("erroMsg", erroMsg);

        return commonBasicMapper.selectInsertErroCaseInfo(map);
    }
}
