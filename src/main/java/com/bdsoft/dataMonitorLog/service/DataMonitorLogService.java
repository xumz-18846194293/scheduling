package com.bdsoft.dataMonitorLog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;

import java.util.List;

/**
 * @ClassName: DataMonitorLogService
 * @Author
 * @Date 2022/12/19
 * @Version 1.0
 */
public interface DataMonitorLogService {
    /**
     * 批量插入监测指标数据
     * @param list
     */
    void batchInsertSysMonitorLog(List<SysMonitorLog> list);
}
