package com.bdsoft.bigScreenExtract.jsjb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdptzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDPTZBB(大屏-接诉即办-日支队平台指标表)】的数据库操作Mapper
* @createDate 2022-05-11 17:35:10
* @Entity com.bdsoft.largescreen.jsjb.entity.DpJsjbRzdptzbb
*/
@Repository
public interface DpJsjbRzdptzbbMapper extends BaseMapper<DpJsjbRzdptzbb> {
    /**
     * 删除接诉即办-日支队平台指标表
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdptzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入接诉即办-日支队平台指标表
     * @param startTime
     * @param endTime
     */
    void getSetJsjbRzdptzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);
}




