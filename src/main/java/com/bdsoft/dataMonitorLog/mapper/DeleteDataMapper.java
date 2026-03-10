package com.bdsoft.dataMonitorLog.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Mapper
public interface DeleteDataMapper {
    /*
     * @description:动态sql删除表数据
     * @author: lyc
     * @date: 2022/12/28 17:11
     * @param: tableName:表名,tableId：主键字段名,ids 主键集合
     * @return:
     **/
    void deleteData(@Param("tableName")String tableName, @Param("tableId")String tableId, @Param("ids") List<String> ids);
}
