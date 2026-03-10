package com.bdsoft.caseShare.service;

import com.bdsoft.caseShare.entity.common.TblErrorLogs;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author drh
* @description 针对表【TBL_ERROR_LOGS(推送失败处理表)】的数据库操作Service
* @createDate 2022-10-25 14:12:27
*/
public interface TblErrorLogsService extends IService<TblErrorLogs> {
    /**
     * 查询失败的案件id
     * @return
     */
    List<String> selectErrorCaseIds(String tblName);

    /**
     * 逻辑删除日志表中的失败案件
     */
    void batchDelete(String tblName);

    /**
     * 批量新增
     * @param list
     */
    void batchInsert(List<TblErrorLogs> list);
}
