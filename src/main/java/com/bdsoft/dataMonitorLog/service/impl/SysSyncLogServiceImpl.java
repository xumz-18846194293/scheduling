package com.bdsoft.dataMonitorLog.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataMonitorLog.entity.SysSyncLog;
import com.bdsoft.dataMonitorLog.service.SysSyncLogService;
import com.bdsoft.dataMonitorLog.mapper.SysSyncLogMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
* @author drh
* @description 针对表【SYS_SYNC_LOG(各包推送数据到前置机记录日志表)】的数据库操作Service实现
* @createDate 2022-12-23 16:41:52
*/
@Service
@DS("slave_7")
public class SysSyncLogServiceImpl extends ServiceImpl<SysSyncLogMapper, SysSyncLog>
    implements SysSyncLogService{

    @Override
    public List<SysSyncLog> selectSysSyncLog(Date date) {
        QueryWrapper<SysSyncLog> queryWrapper = new QueryWrapper<>();
        return baseMapper.selectList(queryWrapper.ge("CREATE_DATE",date));
    }
}




