package com.bdsoft.bigScreenExtract.sy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* @author pc
* @description 针对表【DP_SY_NYZDZBB(大屏首页-大屏-首页-年或月支队指标表)】的数据库操作Mapper
* @createDate 2022-06-23 15:11:41
* @Entity com.bdsoft.largescreen.sy.entity.DpSyNyzdzbb
*/
@Repository
public interface DpSyNyzdzbbMapper extends BaseMapper<DpSyNyzdzbb> {
    /**
     * 删除首页-年或月支队指标表
     * @param startTime
     * @param endTime
     */
    void deleteSyNyzdzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询首页-年或月支队指标表
     * @param ny
     */
    List<DpSyNyzdzbb> getSetZfxnNzd(@Param("ny") String ny);
}




