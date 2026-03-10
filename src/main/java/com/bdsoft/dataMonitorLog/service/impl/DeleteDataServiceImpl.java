package com.bdsoft.dataMonitorLog.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataMonitorLog.mapper.DeleteDataMapper;
import com.bdsoft.dataMonitorLog.service.DeleteDataService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.dataMonitorLog.service.impl
 * @Author: lyc
 * @CreateTime: 2022-12-27  18:20
 * @Description: TODO
 * @Version: 1.0
 */

@Service
@DS("slave_7")
public class DeleteDataServiceImpl implements DeleteDataService {

    @Resource
    private DeleteDataMapper deleteDataMapper;


    /*
     * @description:动态sql删除表数据
     * @author: lyc
     * @date: 2022/12/28 17:11
     * @param: tableName:表名,tableId：主键字段名,ids 主键集合
     * @return:
     **/
    @Override
    public void deleteData(String tableName, String tableId,  List<String> ids) {
        System.out.println("ids:" + ids);
        deleteDataMapper.deleteData(tableName,tableId,ids);
    }
}