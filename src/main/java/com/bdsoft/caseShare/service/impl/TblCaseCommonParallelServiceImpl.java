package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCaseCommonParallel;
import com.bdsoft.caseShare.mapper.TblCaseCommonParallelMapper;
import com.bdsoft.caseShare.service.TblCaseCommonParallelService;
import org.springframework.stereotype.Service;

/**
 * 描述.案件来源为其他机关移送（平行移送）即 caseSource 为 5
 *
 * @author wzk
 * 2025年07月09日 17:11:00
 */
@Service
@DS("slave_2")
public class TblCaseCommonParallelServiceImpl  extends ServiceImpl<TblCaseCommonParallelMapper, TblCaseCommonParallel> implements TblCaseCommonParallelService {
}
