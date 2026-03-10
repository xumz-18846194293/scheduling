package com.bdsoft.dataMonitorLog.mapper;

import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * @ClassName: ActualPushDataMapper
 * @Author
 * @Date 2022/12/26
 * @Version 1.0
 */
@Repository
public interface ActualPushDataMapper {
    /**
     * 根据表名，id集合，查询原表数据
     * @param map
     * @return
     */
    List<String> selectActualPushData(Map<String,Object> map) throws SQLException;
}
