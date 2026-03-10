package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedback;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.mapper.TXyRecordsPunishSjtwMapper;
import com.bdsoft.caseShare.service.ExtractQuerySgsCaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author shiwei
 */
@Service
@DS("slave_1")
public class ExtractQuerySgsCaseServiceImpl extends ServiceImpl<TXyRecordsPunishSjtwMapper, TXyRecordsPunishSjtw>
        implements ExtractQuerySgsCaseService {

    @Autowired
    private TXyRecordsPunishSjtwMapper mapper;

    @Override
    public List<TXyRecordsPunishSjtw> selectInsertSgsOld(Integer days) {
        Map<String, Object> map = new HashMap<>();
        map.put("days", days);
        return mapper.selectInsertSgsCaseOld(map);
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectUpdateSgsOld() {
        return mapper.selectUpdateSgsCaseOld();
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectInsertSgsWyc(Integer days) {
        Map<String, Object> map = new HashMap<>();
        map.put("days", days);
        return mapper.selectInsertSgsCaseWyc(map);
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectUpdateSgsWyc() {
        return mapper.selectUpdateSgsCaseWyc();
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectInsertSgsGd(Integer days) {
        Map<String, Object> map = new HashMap<>();
        map.put("days", days);
        return mapper.selectInsertSgsCaseGd(map);
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectUpdateSgsGd() {
        return mapper.selectUpdateSgsCaseGd();
    }

    @Override
    public List<TXyRecordsPunishSjtw> selectInsertSgs() {
        return mapper.selectInsertSgsCase();
    }

    @Override
    public String getLastUpdateDate() {
        return mapper.getLastUpdateDate();
    }

    @Override
    public List<PunishSgsCaseFeedback> getByCaseIds(List<String> list) {
        return mapper.getByCaseIds(list);
    }

    @Override
    public List<PunishSgsCaseFeedback> getNotWlStatusList() {
        return mapper.getNotWlStatusList();
    }
    @Override
    public List<PunishSgsCaseFeedback> getNotSgsStatusList() {
        return mapper.getNotSgsStatusList();
    }

    @Override
    public List<String> getZdNodeIdList() {
        return mapper.getZdNodeIdList();
    }

    @Override
    public String selectGxzfzdSgsId(String caseNum) {
        return mapper.selectGxzfzdSgsId(caseNum);
    }

    @Override
    public String selectPunishNotToSgsCase(String caseNum) {
        return mapper.selectPunishNotToSgsCase(caseNum);
    }
}
