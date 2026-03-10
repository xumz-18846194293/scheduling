package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonOffSiteInspection;
import com.bdsoft.caseShare.mapper.TblCaseCommonOffSiteInspectionMapper;
import com.bdsoft.caseShare.service.TblCaseCommonOffSiteInspectionService;
import org.springframework.stereotype.Service;


/**
 * @author bdsoft
 * @version 1.0
 * @description: 现场检查即
 * @date 2025/3/7 22:19
 */
@Service
@DS("slave_2")
public class TblCaseCommonOffSiteInspectionServiceImpl extends ServiceImpl<TblCaseCommonOffSiteInspectionMapper, TblCaseCommonOffSiteInspection> implements TblCaseCommonOffSiteInspectionService {

}
