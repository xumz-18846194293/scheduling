package com.bdsoft.bigScreenExtract.sy.mapper;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyYhyzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.sy.entity.DpSyYhyzbb
 */
@Repository
public interface DpSyYhyzbbMapper extends BaseMapper<DpSyYhyzbb> {
    /**
     * 删除首页-年行业指标表
     * @param startTime
     * @param endTime
     */
    void deleteSyYhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入首页-年行业指标表
     * @param startTime
     * @param endTime
     */
    void getSetSyYhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




