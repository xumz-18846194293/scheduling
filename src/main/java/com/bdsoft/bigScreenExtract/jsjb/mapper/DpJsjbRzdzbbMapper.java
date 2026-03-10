package com.bdsoft.bigScreenExtract.jsjb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDZBB(大屏-接诉即办-日支队指标表)】的数据库操作Mapper
* @createDate 2022-05-11 09:42:17
* @Entity com.bdsoft.largescreen.jsjb.entity.DpJsjbRzdzbb
*/
@Repository
public interface DpJsjbRzdzbbMapper extends BaseMapper<DpJsjbRzdzbb> {
    /**
     * 删除接诉即办-日支队指标表
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入接诉即办-日支队指标表
     * @param startTime
     * @param endTime
     */
    void getSetJsjbRzdzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);
}




