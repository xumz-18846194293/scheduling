package com.bdsoft.dataMonitorLog.service;

import com.bdsoft.dataMonitorLog.entity.SysSyncDelLog;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 各包推送数据到前置机需删除记录日志表 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-27
 */
public interface ISysSyncDelLogService extends IService<SysSyncDelLog> {
    /*
     * @description: 查询删除各包推送数据到前置机需删除记录数据
     * @author: lyc
     * @date: 2022/12/27 17:14
     * @param:
     * @return:
     **/
    List<SysSyncDelLog> delSysSyncDelLogData();
}
