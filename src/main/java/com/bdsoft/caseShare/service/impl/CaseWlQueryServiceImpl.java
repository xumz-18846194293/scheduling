package com.bdsoft.caseShare.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.caseShare.entity.wl.PunishWlCaseFeedback;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;
import com.bdsoft.caseShare.mapper.WlQueryMapper;
import com.bdsoft.caseShare.service.CaseWlQueryService;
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
public class CaseWlQueryServiceImpl implements CaseWlQueryService {
    // 查询mapper
    @Resource
    private WlQueryMapper wlQueryMapper;

    @Override
    public List<PunishWlCaseFeedback> getYbjList(String startDate, String endDate) {
        return wlQueryMapper.getYbjList(startDate, endDate);
    }

    @Override
    public List<TPenaltyTemplate> selectInsertWl(List<String> list) {
        List<TPenaltyTemplate> resList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(list)) {
            resList = wlQueryMapper.selectInsertWlCase(list);
        }
        return resList;
    }
}
