package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRzdqyxsnrzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Entity com.bdsoft.largescreen.skgl.entity.DpSkglRzdqyxsnrzbb
 */
@Repository
public interface DpSkglRzdqyxsnrzbbMapper extends BaseMapper<DpSkglRzdqyxsnrzbb> {
    /**
     * 删除时空规律-日重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglRzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-日重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglRzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);
}




