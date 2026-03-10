package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sfj.TblCasePushSfjLog;
import com.bdsoft.caseShare.mapper.TblCasePushSfjLogMapperMapper;
import com.bdsoft.caseShare.service.TblCasePushSfjLogService;
import org.springframework.stereotype.Service;

/**
 * 交通部案件信息service
 */
@Service
@DS("slave_2")
public class TblCasePushSfjLogServiceImpl extends ServiceImpl<TblCasePushSfjLogMapperMapper, TblCasePushSfjLog> implements TblCasePushSfjLogService {

}
