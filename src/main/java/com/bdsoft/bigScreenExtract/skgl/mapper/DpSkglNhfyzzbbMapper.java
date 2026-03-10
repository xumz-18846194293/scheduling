package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb
 */
@Repository
public interface DpSkglNhfyzzbbMapper extends BaseMapper<DpSkglNhfyzzbb>{

    /**
     * 删除时空规律-年合法运政指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglNhfyzzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-年合法运政指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglNhfyzzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




