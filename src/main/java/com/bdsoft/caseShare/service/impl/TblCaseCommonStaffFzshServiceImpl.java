package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonOffSiteInspection;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonStaffFzsh;
import com.bdsoft.caseShare.mapper.TblCaseCommonOffSiteInspectionMapper;
import com.bdsoft.caseShare.mapper.TblCaseCommonStaffFzshMapper;
import com.bdsoft.caseShare.service.TblCaseCommonStaffFzshService;
import org.springframework.stereotype.Service;

/**
 * @author shiwei
 */
@Service
@DS("slave_2")
public class TblCaseCommonStaffFzshServiceImpl  extends ServiceImpl<TblCaseCommonStaffFzshMapper, TblCaseCommonStaffFzsh> implements TblCaseCommonStaffFzshService {

}
