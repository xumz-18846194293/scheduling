package com.bdsoft.bigScreenExtract.jsjb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdhyzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDHYZBB(大屏-接诉即办-日支队行业指标表)】的数据库操作Mapper
* @createDate 2022-05-11 09:54:44
* @Entity com.bdsoft.largescreen.jsjb.entity.DpJsjbRzdhyzbb
*/
@Repository
public interface DpJsjbRzdhyzbbMapper extends BaseMapper<DpJsjbRzdhyzbb> {
    /**
     * 删除接诉即办-日支队行业指标表
     * @param startTime
     * @param endTime
     */
    void deleteJsjbRzdhyzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入接诉即办-日支队行业指标表
     * @param startTime
     * @param endTime
     */
    void getSetJsjbRzdhyzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);
}




