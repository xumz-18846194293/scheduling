package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonMediaExposure;
import com.bdsoft.caseShare.mapper.TblCaseCommonMediaExposureMapper;
import com.bdsoft.caseShare.service.TblCaseCommonMediaExposureService;
import org.springframework.stereotype.Service;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 案件来源为媒体曝光即
 * @date 2025/3/7 22:26
 */
@Service
@DS("slave_2")
public class TblCaseCommonMediaExposureServiceImpl extends ServiceImpl<TblCaseCommonMediaExposureMapper, TblCaseCommonMediaExposure> implements TblCaseCommonMediaExposureService {
}
