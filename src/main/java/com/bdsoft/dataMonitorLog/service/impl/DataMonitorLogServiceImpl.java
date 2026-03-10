package com.bdsoft.dataMonitorLog.service.impl;

import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;
import com.bdsoft.dataMonitorLog.mapper.DataMonitorLogMapper;
import com.bdsoft.dataMonitorLog.service.DataMonitorLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @ClassName: DataMonitorLogServiceImpl
 * @Author
 * @Date 2022/12/19
 * @Version 1.0
 */
@Service
public class DataMonitorLogServiceImpl implements DataMonitorLogService {

    @Autowired
    private DataMonitorLogMapper dataMonitorLogMapper;

    @Override
    public void batchInsertSysMonitorLog(List<SysMonitorLog> list) {
        dataMonitorLogMapper.batchInsertSysMonitorLog(list);
    }
}
