package com.bdsoft.bigScreenExtract.sjzy.mapper;

import com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author Administrator
* @description 针对表【DP_SJZY_NZBB(大屏-数据资源-年指标表)】的数据库操作Mapper
* @createDate 2022-06-02 10:09:01
* @Entity com.bdsoft.bigScreenExtract.sjzy.entity.DpSjzyNzbb
*/
public interface DpSjzyNzbbMapper extends BaseMapper<DpSjzyNzbb> {

    DpSjzyNzbb getDpSjzyNzbbData();

    /**
     * 调用内部系统表格数据统计的存储过程
     */
    void extractNbxtStat();

    /**
     * 调用外部系统表格数据统计的存储过程
     */
    void extractWbxtStat();

    /**
     * 调用业务数据库表格统计的存储过程
     */
    void extractYwsjcStat();

    void extractZcsjtStat();

    void extractDngxkStat();

    void extractJcsjkStat();

    DpSjzyNzbb extractSjzyStat();
}




