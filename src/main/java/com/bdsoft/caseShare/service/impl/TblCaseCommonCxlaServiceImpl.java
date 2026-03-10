package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonCxla;
import com.bdsoft.caseShare.mapper.TblCaseCommonCxlaMapper;
import com.bdsoft.caseShare.service.TblCaseCommonCxlaService;
import org.springframework.stereotype.Service;

/**
 * @description 一般案件撤销立案信息表
 */
@Service
@DS("slave_2")
public class TblCaseCommonCxlaServiceImpl extends ServiceImpl<TblCaseCommonCxlaMapper, TblCaseCommonCxla> implements TblCaseCommonCxlaService {

}




