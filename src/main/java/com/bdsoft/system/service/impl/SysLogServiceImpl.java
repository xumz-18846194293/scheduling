package com.bdsoft.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysLog;
import com.bdsoft.system.mapper.SysMapper;
import com.bdsoft.system.service.ISysLogService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 订单日志表 服务实现类
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
@Service
@DS("master")
public class SysLogServiceImpl extends ServiceImpl<SysMapper, SysLog> implements ISysLogService {

    @Override
    public List<SysLog> getLogData(Map<String,Object> map) {
        return baseMapper.getLogData(map);
    }

    @Override
    public void saveLog(SysLog sysLog) {
        baseMapper.insert(sysLog);
    }
}
