package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.mapper.TreenodeMapper;
import com.bdsoft.dataTransformation.inspect.service.ITreenodeService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.dataTransformation.inspect.service.impl
 * @Author: lyc
 * @CreateTime: 2023-03-01  19:50
 * @Description: TODO
 * @Version: 1.0
 */
@Service
@DS("slave_1")
public class TreenodeServiceImpl implements ITreenodeService {

    @Resource
    private TreenodeMapper treenodeMapper;
    @Override
    public List<Map> getTreenodeData() {
        return treenodeMapper.getTreenodeData();
    }

    @Override
    public List<Map> manualMaintenanceTreenodeData(String staDate, String endDate) {
        return null;
    }
}