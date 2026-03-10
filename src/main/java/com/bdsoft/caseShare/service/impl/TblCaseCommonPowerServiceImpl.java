package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonPower;
import com.bdsoft.caseShare.mapper.TblCaseCommonPowerMapper;
import com.bdsoft.caseShare.service.TblCaseCommonPowerService;
import org.springframework.stereotype.Service;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 一般案件违法行为
 * @date 2025/3/7 22:05
 */
@Service
@DS("slave_2")
public class TblCaseCommonPowerServiceImpl extends ServiceImpl<TblCaseCommonPowerMapper, TblCaseCommonPower> implements TblCaseCommonPowerService {
}
