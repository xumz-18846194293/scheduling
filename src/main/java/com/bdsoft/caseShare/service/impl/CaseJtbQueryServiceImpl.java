package com.bdsoft.caseShare.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.caseShare.entity.jtb.PunishJtbCaseFeedback;
import com.bdsoft.caseShare.mapper.JtbQueryMapper;
import com.bdsoft.caseShare.service.CaseJtbQueryService;
import com.bdsoft.caseShare.vo.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author shiwei
 */
@Service
@DS("slave_1")
//@DS("slave_9")
public class CaseJtbQueryServiceImpl implements CaseJtbQueryService {
    // 查询mapper
    @Resource
    private JtbQueryMapper jtbQueryMapper;

    @Override
    public JtbCasePushConfigVo selectJtbConfig() {
        // 查询需要推送交通部的配置参数
        return jtbQueryMapper.selectJtbConfig();
    }

    @Override
    public List<PunishJtbCaseFeedback> getByCaseIds(List<String> list) {
        return jtbQueryMapper.getByCaseIds(list);
    }

    @Override
    public List<CaseJtbInfoSimpleVo> getCaseSimpleInfo(List<String> caseidList) {
        List<CaseJtbInfoSimpleVo> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(caseidList)) {
            resList = jtbQueryMapper.selectSimpleCaseInfoByIds(caseidList);
        }
        return resList;
    }

    @Override
    public List<CaseJtbInfoCommonDC0002Vo> getCaseCommonInfo2(List<String> caseidList) {
        List<CaseJtbInfoCommonDC0002Vo> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(caseidList)) {
            resList = jtbQueryMapper.selectCommonCaseInfoByIds2(caseidList);
        }
        return resList;
    }

    @Override
    public List<CaseJtbInfoCommonDC0003Vo> getCaseCommonInfo3(List<String> caseidList) {
        List<CaseJtbInfoCommonDC0003Vo> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(caseidList)) {
            resList = jtbQueryMapper.selectCommonCaseInfoByIds3(caseidList);
        }
        return resList;
    }

    @Override
    public List<CaseJtbInfoCommonDC0004Vo> getCaseCommonInfo4(List<String> caseidList) {
        List<CaseJtbInfoCommonDC0004Vo> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(caseidList)) {
            resList = jtbQueryMapper.selectCommonCaseInfoByIds4(caseidList);
        }
        return resList;
    }

    @Override
    public List<PunishNotToJtbCase> getNotToJtb(List<String> list) {
        List<PunishNotToJtbCase> allList = jtbQueryMapper.selectNotToJtb();
        List<PunishNotToJtbCase> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(allList)) {
            for (PunishNotToJtbCase one : allList) {
                for (String caseId : list) {
                    if (one.getCaseId().equals(caseId)) {
                        //list中有手动拦截的案件
                        resList.add(one);
                        break;
                    }
                }
            }
        }
        return resList;
    }

    @Override
    public void INIT_ZFZH() {
        jtbQueryMapper.INIT_ZFZH();
    }

    @Override
    public String getLastUpdateDate() {
        return jtbQueryMapper.getLastUpdateDate();
    }

    @Override
    public void doFeedback() {
        jtbQueryMapper.doSuccessFeedback1();
        jtbQueryMapper.doErrorFeedback1();
        jtbQueryMapper.doSuccessFeedback2();
        jtbQueryMapper.doErrorFeedback2();
        jtbQueryMapper.doSuccessFeedback3();
        jtbQueryMapper.doErrorFeedback3();
        jtbQueryMapper.doSuccessFeedback4();
        jtbQueryMapper.doErrorFeedback4();
    }
}
