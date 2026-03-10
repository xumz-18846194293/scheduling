package com.bdsoft.dataMonitorLog.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * @ClassName: ActualPushData
 * @Author
 * @Date 2022/12/26
 * @Version 1.0
 */
public interface ActualPushDataService {
    /**
     * 根据表名，id集合，查询原表数据
     * @param map
     * @return
     */
    List<String> selectActualPushData(Map<String,Object> map) throws SQLException;
}
