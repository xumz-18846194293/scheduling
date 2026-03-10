package com.bdsoft.dataMonitorLog.service;

import com.bdsoft.dataMonitorLog.entity.SysSyncLog;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Date;
import java.util.List;

/**
* @author drh
* @description 针对表【SYS_SYNC_LOG(各包推送数据到前置机记录日志表)】的数据库操作Service
* @createDate 2022-12-23 16:41:52
*/
public interface SysSyncLogService extends IService<SysSyncLog> {

    /**
     * 查询SYS_SYNC_LOG数据
     * @param date
     * @return
     */
    List<SysSyncLog> selectSysSyncLog(Date date);
}
