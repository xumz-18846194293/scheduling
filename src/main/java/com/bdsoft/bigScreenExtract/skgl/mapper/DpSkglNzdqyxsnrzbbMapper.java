package com.bdsoft.bigScreenExtract.skgl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNzdqyxsnrzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author pc
* @description 针对表【DP_SKGL_NZDQYXSNRZBB(大屏-时空规律-年重点区域显示内容指标表)】的数据库操作Mapper
* @createDate 2022-05-22 17:21:19
* @Entity com.bdsoft.largescreen.skgl.entity.DpSkglNzdqyxsnrzbb
*/
@Repository
public interface DpSkglNzdqyxsnrzbbMapper extends BaseMapper<DpSkglNzdqyxsnrzbb> {
    /**
     * 删除时空规律-年重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void deleteSkglNzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入时空规律-年重点区域显示内容指标表表数据
     * @param startTime
     * @param endTime
     */
    void getsetSkglNzdqyxsnrzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);
}




