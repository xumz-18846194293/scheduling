package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.common.TblErrorLogs;
import com.bdsoft.caseShare.service.TblErrorLogsService;
import com.bdsoft.caseShare.mapper.TblErrorLogsMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author drh
 * @description 针对表【TBL_ERROR_LOGS(推送失败处理表)】的数据库操作Service实现
 * @createDate 2022-10-25 14:12:27
 */
@Service
@DS("slave_1")
public class TblErrorLogsServiceImpl extends ServiceImpl<TblErrorLogsMapper, TblErrorLogs>
        implements TblErrorLogsService {

    @Override
    public List<String> selectErrorCaseIds(String tblName) {
        return baseMapper.selectErrorCaseIds(tblName);
    }

    @Override
    public void batchDelete(String tblName) {
        baseMapper.deleteAll(tblName);
    }

    @Override
    public void batchInsert(List<TblErrorLogs> list) {
        if (list != null && list.size() > 0) {
            baseMapper.batchInsert(list);
        }
    }
}




