package com.bdsoft.caseShare.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.jtb.TblGxJtbRecords;
import com.bdsoft.caseShare.mapper.JtbQueryMapper;
import com.bdsoft.caseShare.mapper.TblGxJtbRecordsMapper;
import com.bdsoft.caseShare.service.TblGxJtbRecordsService;
import com.bdsoft.caseShare.vo.JtbCountVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@DS("slave_2")
public class TblGxJtbRecordsServiceImpl extends ServiceImpl<TblGxJtbRecordsMapper, TblGxJtbRecords>
        implements TblGxJtbRecordsService {
    @Autowired
    private JtbQueryMapper jtbQueryMapper;

    @Override
    public List<JtbCountVo> selectCount(String delFlag, String resFlag, String upFlag, String interfaceTypeCode) {
        return jtbQueryMapper.selectCount(delFlag, resFlag, upFlag, interfaceTypeCode);
    }

    @Override
    public List<TblGxJtbRecords> getByIds(List<String> list, String interfaceTypeCode) {
        List<TblGxJtbRecords> res = new ArrayList<>();
        QueryWrapper<TblGxJtbRecords> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("CASE_ID", list);
        queryWrapper.eq("INTERFACE_TYPE_CODE", interfaceTypeCode);
        queryWrapper.eq("DEL_FLAG", "0");
        if (!CollectionUtil.isEmpty(list)) {
            res = list(queryWrapper);
        }
        return res;
    }
}
