package com.bdsoft.caseShare.mapper;

import com.bdsoft.caseShare.entity.common.TblErrorLogs;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author drh
* @description 针对表【TBL_ERROR_LOGS(推送失败处理表)】的数据库操作Mapper
* @createDate 2022-10-25 14:12:27
* @Entity com.bdsoft.caseShare.entity.common.TblErrorLogs
*/
@Repository
public interface TblErrorLogsMapper extends BaseMapper<TblErrorLogs> {
    /**
     * 查询失败案件id
     * @param tblName
     * @return
     */
    List<String> selectErrorCaseIds(@Param("tblName") String tblName);

    /**
     * 逻辑删除案件
     * @param tblName
     */
    void deleteAll(@Param("tblName") String tblName);

    /**
     * 新增失败案件
     * @param list
     */
    void batchInsert(List<TblErrorLogs> list);
}




