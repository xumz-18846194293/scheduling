package com.bdsoft.dataMonitorLog.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataMonitorLog.mapper.DeleteDataMapper;
import com.bdsoft.dataMonitorLog.service.DeleteFxypService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.dataMonitorLog.service.impl
 * @Author: lyc
 * @CreateTime: 2023-08-17  17:59
 * @Description: 分析研判 数据源
 * @Version: 1.0
 */
@Service
@DS("slave_1")
public class DeleteFxypServiceImpl implements DeleteFxypService {

    @Resource
    private DeleteDataMapper deleteDataMapper;
    @Override
    public void deleteData(String tableName, String tableId, List<String> ids) {
        String laxxb = "";
        if ("AJID".equals(tableId)){
            tableId="case_num";
        }
        if ("GXSJSJ.ZFJC_JCJBXX".equals(tableName)){
            tableName="ZFJC_JCJBXX";
        }
        deleteDataMapper.deleteData(tableName,tableId,ids);
    }
}