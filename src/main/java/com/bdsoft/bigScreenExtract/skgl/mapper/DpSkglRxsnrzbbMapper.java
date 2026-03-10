package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRxsnrzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRxsnrzbb
 */
@Repository
public interface DpSkglRxsnrzbbMapper extends BaseMapper<DpSkglRxsnrzbb> {
    /**
     * 删除时空规律-年显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglRxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-年显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglRxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




