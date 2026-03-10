package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonComplain;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonInspection;
import com.bdsoft.caseShare.mapper.TblCaseCommonComplainMapper;
import com.bdsoft.caseShare.service.TblCaseCommonComplainService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 案件来源为投诉即
 * @date 2025/3/7 22:22
 */
@Service
@DS("slave_2")
public class TblCaseCommonComplainServiceImpl extends ServiceImpl<TblCaseCommonComplainMapper, TblCaseCommonComplain> implements TblCaseCommonComplainService {

    @Resource
    private TblCaseCommonComplainMapper tblCaseCommonComplainMapper;

    @Override
    public Map getsByGxsjsj(String tsdh) {
        List<Map> list = tblCaseCommonComplainMapper.getsByGxsjsj(tsdh);
        if (list.size() > 0) {
            return list.get(0);
        }else{
            return null;
        }
    }

    /**
     * 查询工单号
     * @param caseCode
     * @return
     */
    @Override
    public Map queryComplainWorkOrder(String caseCode) {
        List<Map> list =  tblCaseCommonComplainMapper.queryComplainWorkOrder(caseCode);
        if (list.size() > 0) {
            return list.get(0);
        }else{
            return null;
        }
    }
}
