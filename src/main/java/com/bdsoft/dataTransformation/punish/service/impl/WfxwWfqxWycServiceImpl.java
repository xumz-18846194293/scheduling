package com.bdsoft.dataTransformation.punish.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.codeTable.mapper.WfxwDrsjMapper;
import com.bdsoft.dataTransformation.punish.entity.WfxwWfqxWyc;
import com.bdsoft.dataTransformation.punish.mapper.WfxwWfqxWycMapper;
import com.bdsoft.dataTransformation.punish.service.IWfxwWfqxWycService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 违法行为违法情形表-网约车系统 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Service
@DS("slave_4")
public class WfxwWfqxWycServiceImpl extends ServiceImpl<WfxwWfqxWycMapper, WfxwWfqxWyc> implements IWfxwWfqxWycService {

    @Autowired
    private WfxwDrsjMapper wfxwMapper;

    @Override
    public List<Map> getWfxwWfqxWyc() {
        return wfxwMapper.getWfxwWfqxWyc();
    }
}
