package com.bdsoft.system.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.system.entity.SysConfig;


/**
 * <p>
 * 系统配置表 服务类
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
public interface ISysConfigService extends IService<SysConfig> {

    public String getValueforName(String name);
}
