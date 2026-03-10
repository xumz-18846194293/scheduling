package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonAssign;

import java.util.Map;

public interface TblCaseCommonAssignService  extends IService<TblCaseCommonAssign> {
    Map gesjjbByGxsjsj(String id);
}
