package com.bdsoft.dataMonitorLog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataMonitorLog.entity.SysMonitorLog;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @ClassName: DataMonitorLogMapper
 * @Author
 * @Date 2022/12/19
 * @Version 1.0
 */
@Repository
public interface DataMonitorLogMapper extends BaseMapper<SysMonitorLog> {
    /**
     * 批量插入监测指标数据
     * @param list
     */
    void batchInsertSysMonitorLog(List<SysMonitorLog> list);
}
