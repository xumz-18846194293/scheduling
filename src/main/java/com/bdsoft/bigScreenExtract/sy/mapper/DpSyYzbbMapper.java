package com.bdsoft.bigScreenExtract.sy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.sy.entity.DpSyNzbb
 */
@Repository
public interface DpSyYzbbMapper extends BaseMapper<DpSyYzbb> {
    /**
     * 删除首页-月指标表
     * @param startTime
     * @param endTime
     */
    void deleteSyYzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入首页-月指标表
     * @param startTime
     * @param endTime
     */
    void getSetSyYzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




