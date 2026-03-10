package com.bdsoft.dataMonitorLog.mapper;

import com.bdsoft.dataMonitorLog.entity.SysSyncDelLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 各包推送数据到前置机需删除记录日志表 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-27
 */
@Mapper
public interface SysSyncDelLogMapper extends BaseMapper<SysSyncDelLog> {
    /*
     * @description: 查询各包推送数据到前置机需删除记录数据
     * @author: lyc
     * @date: 2022/12/27 17:14
     * @param:
     * @return:
     **/
    List<SysSyncDelLog> getSysSyncDelLogData();
}
