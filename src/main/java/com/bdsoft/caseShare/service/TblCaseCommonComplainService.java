package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonComplain;

import java.util.Map;

public interface TblCaseCommonComplainService extends IService<TblCaseCommonComplain> {
    Map getsByGxsjsj(String id);

    Map queryComplainWorkOrder(String caseCode);
}
