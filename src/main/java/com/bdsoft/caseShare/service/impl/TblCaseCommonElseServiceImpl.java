package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonElse;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonStaff;
import com.bdsoft.caseShare.mapper.TblCaseCommonElseMapper;
import com.bdsoft.caseShare.service.TblCaseCommonElseService;
import com.bdsoft.caseShare.service.TblCaseCommonStaffService;
import org.springframework.stereotype.Service;

/**
 * @author bdsoft
 * @version 1.0
 * @description:
 * @date 2025/3/7 21:50
 */
@Service
@DS("slave_2")
public class TblCaseCommonElseServiceImpl extends ServiceImpl<TblCaseCommonElseMapper, TblCaseCommonElse> implements TblCaseCommonElseService {
}
