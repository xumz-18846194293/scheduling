package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNxsnrzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNxsnrzbb
 */
@Repository
public interface DpSkglNxsnrzbbMapper extends BaseMapper<DpSkglNxsnrzbb> {

    /**
     * 删除时空规律-年显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglNxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-年显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglNxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




