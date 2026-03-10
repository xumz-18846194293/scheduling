package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglYzdqyxsnrzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.largescreen.skgl.entity.DpSkglYzdqyxsnrzbb
 */
@Repository
public interface DpSkglYzdqyxsnrzbbMapper extends BaseMapper<DpSkglYzdqyxsnrzbb> {
    /**
     * 删除时空规律-月重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglYzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-月重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglYzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}



