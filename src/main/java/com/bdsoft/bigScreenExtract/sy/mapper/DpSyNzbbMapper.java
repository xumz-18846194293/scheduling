package com.bdsoft.bigScreenExtract.sy.mapper;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyNzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.sy.entity.DpSyNzbb
 */
@Repository
public interface DpSyNzbbMapper extends BaseMapper<DpSyNzbb> {
    /**
     * 删除首页-年指标表
     * @param startTime
     * @param endTime
     */
    void deleteSyNzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入首页-年指标表
     * @param startTime
     * @param endTime
     */
    void getSetSyNzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




