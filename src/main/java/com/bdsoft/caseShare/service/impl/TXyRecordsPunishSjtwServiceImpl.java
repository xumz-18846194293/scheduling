package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sgs.TXyRecordsPunishSjtw;
import com.bdsoft.caseShare.mapper.TXyRecordsPunishSjtwMapper;
import com.bdsoft.caseShare.service.TXyRecordsPunishSjtwService;
import com.bdsoft.caseShare.vo.SgsErrorFeedbackVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@DS("slave_2")
public class TXyRecordsPunishSjtwServiceImpl extends ServiceImpl<TXyRecordsPunishSjtwMapper, TXyRecordsPunishSjtw>
        implements TXyRecordsPunishSjtwService {

    @Autowired
    private TXyRecordsPunishSjtwMapper mapper;

    @Override
    public void insert(TXyRecordsPunishSjtw tXyRecordsPunishSjtw) throws Exception {
        mapper.insert(tXyRecordsPunishSjtw);
    }

    @Override
    public List<TXyRecordsPunishSjtw> getByCaseIds(List<String> list) {
        QueryWrapper<TXyRecordsPunishSjtw> wrapper = new QueryWrapper<>();
        wrapper.in("ID", list);
        List<TXyRecordsPunishSjtw> gxzfzdList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(list)) {
            gxzfzdList = mapper.selectList(wrapper);
        }
        return gxzfzdList;
    }

    @Override
    public List<SgsErrorFeedbackVo> getErrorInfo(List<String> list) {
        List<SgsErrorFeedbackVo> errorList = new ArrayList<>();
        if (!CollectionUtil.isEmpty(list)) {
            errorList = mapper.getErrorInfo(list);
        }
        return errorList;
    }
}
