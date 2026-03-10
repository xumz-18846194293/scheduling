package com.bdsoft.system.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.system.entity.SysConfig;
import com.bdsoft.system.mapper.SysConfigMapper;
import com.bdsoft.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 系统配置表 服务实现类
 * </p>
 *
 * @author xmz
 * @since 2022-01-21
 */
@Service("iSysConfigService")
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements ISysConfigService {

    @Autowired
    private  SysConfigMapper sysConfigMapper;

    @Override
    public String getValueforName(String name) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("NAME",name);
        SysConfig sysConfig = sysConfigMapper.selectOne(queryWrapper);
        if(sysConfig == null){
            return null;
        }
        return sysConfig.getValue();
    }
}
