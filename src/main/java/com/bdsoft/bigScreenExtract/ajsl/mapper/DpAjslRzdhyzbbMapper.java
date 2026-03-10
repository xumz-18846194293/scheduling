package com.bdsoft.bigScreenExtract.ajsl.mapper;

import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdhyzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdhyzbb
 */
@Repository
public interface DpAjslRzdhyzbbMapper extends BaseMapper<DpAjslRzdhyzbb> {

    /**
     * 删除案件审理-日支队行业指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteAjslRzdhyzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入案件审理-日支队行业指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetAjslRzdhyzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);


}




