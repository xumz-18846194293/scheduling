package com.bdsoft.dataMonitorLog.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataMonitorLog.mapper.ActualPushDataMapper;
import com.bdsoft.dataMonitorLog.service.ActualPushDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * @ClassName: ActualPushDataServiceImpl
 * @Author
 * @Date 2022/12/26
 * @Version 1.0
 */
@Service
@DS("slave_4")
public class ActualPushDataServiceImpl implements ActualPushDataService {
    @Autowired
    private ActualPushDataMapper actualPushDataMapper;

    @Override
    public List<String> selectActualPushData(Map<String, Object> map) throws SQLException {
        return actualPushDataMapper.selectActualPushData(map);
    }
}
