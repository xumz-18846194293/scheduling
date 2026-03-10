package com.bdsoft.dataMonitorLog.service;

import java.util.List;

public interface DeleteDataService {

    /*
     * @description:动态sql删除数据
     * @author: lyc 
     * @date: 2022/12/28 17:42
     * @param: tableName:表名,tableId:主键字段名,ids:主键集合
     * @return: 
     **/
    void deleteData(String tableName, String tableId, List<String> ids);
}
