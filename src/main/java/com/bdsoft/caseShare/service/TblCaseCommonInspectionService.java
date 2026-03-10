package com.bdsoft.caseShare.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonInspection;

import java.util.Map;

public interface TblCaseCommonInspectionService extends IService<TblCaseCommonInspection> {
    Map getxcjcByGxsjsj(String id);
}
