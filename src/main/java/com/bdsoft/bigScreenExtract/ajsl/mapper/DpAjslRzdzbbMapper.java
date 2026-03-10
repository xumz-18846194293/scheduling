package com.bdsoft.bigScreenExtract.ajsl.mapper;

import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Entity com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdzbb
 */
@Repository
public interface DpAjslRzdzbbMapper extends BaseMapper<DpAjslRzdzbb>{

    /**
     * 删除案件审理-日支队指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteAjslRzdzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入案件审理-日支队指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetAjslRzdzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




