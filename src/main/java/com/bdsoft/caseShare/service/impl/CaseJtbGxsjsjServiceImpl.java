package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.mapper.JtbQueryMapper;
import com.bdsoft.caseShare.service.CaseJtbGxsjsjService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author shiwei
 */
@Service
@DS("slave_4")
public class CaseJtbGxsjsjServiceImpl implements CaseJtbGxsjsjService {
    @Resource
    private JtbQueryMapper jtbQueryMapper;

    @Override
    public List<PunishJtbCaseFeedback> getFrontList(String updateTimeBegin) {
        List<PunishJtbCaseFeedback> list = jtbQueryMapper.getFrontList(updateTimeBegin);
        if (!CollectionUtil.isEmpty(list)) {
            for (PunishJtbCaseFeedback one : list) {
                // 前置机的案件类型编码转换成普通和简易
//                if ("SIMPLE_FLOW".equals(one.getCaseTypeCode())) {
//                    one.setCaseTypeCode("SIMPLE_FLOW");
//                } else if ("GENERAL_FLOW".equals(one.getCaseTypeCode()) || "MAJOR_FLOW".equals(one.getCaseTypeCode())) {
//                    one.setCaseTypeCode("GENERAL_FLOW");
//                }
            }
        }
        return list;
    }
}
