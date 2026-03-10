package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonAssign;
import com.bdsoft.caseShare.mapper.TblCaseCommonAssignMapper;
import com.bdsoft.caseShare.service.TblCaseCommonAssignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 案件来源为上级机关交办即
 * @date 2025/3/7 22:23
 */
@Service
@DS("slave_2")
public class TblCaseCommonAssignServiceImpl  extends ServiceImpl<TblCaseCommonAssignMapper, TblCaseCommonAssign> implements TblCaseCommonAssignService {

    @Autowired
    private TblCaseCommonAssignMapper tblCaseCommonComplainMapper;

    @Override
    public Map gesjjbByGxsjsj(String id) {
        List<Map> list = tblCaseCommonComplainMapper.getsByGxsjsj(id);
        if (list.size() > 0) {
            return list.get(0);
        }else{
            return null;
        }
    }
}
