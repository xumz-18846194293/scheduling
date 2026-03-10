package com.bdsoft.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.system.entity.SysLog;

import java.util.List;
import java.util.Map;


/**
 * <p>
 * 订单日志表 服务类
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
public interface ISysLogService extends IService<SysLog> {
    List<SysLog> getLogData(Map<String,Object> map);

    void saveLog(SysLog sysLog);
}
