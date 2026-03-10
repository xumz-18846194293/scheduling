package com.bdsoft.hbase.service;

import com.bdsoft.hbase.entity.SysCount;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 系统计数表 服务类
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-18
 */
public interface ISysCountService extends IService<SysCount> {

    public void setSysCount(String tableValue,Integer count, String day);
}
