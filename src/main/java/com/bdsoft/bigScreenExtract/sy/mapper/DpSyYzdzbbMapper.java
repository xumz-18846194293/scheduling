package com.bdsoft.bigScreenExtract.sy.mapper;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.sy.entity.DpSyYzdzbb
 */
@Repository
public interface DpSyYzdzbbMapper extends BaseMapper<DpSyYzdzbb> {
    /**
     * 删除首页-月支队指标表
     * @param startTime
     * @param endTime
     */
    void deleteSyYzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入首页-月支队指标表-支队数据
     * @param startTime
     * @param endTime
     */
    void getSetSyYzdZD(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入首页-月支队指标表-大队数据
     * @param startTime
     * @param endTime
     */
    void getSetSyYzdDD(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * @description: 重置车辆信息
     * @author: shiwei
     * @date: 2022/8/12 12:08
     * @return void
     * @throws:
     **/
    void initZfcl();

    /**
     * @description: 更新车辆信息
     * @author: shiwei
     * @date: 2022/8/12 12:08
     * @param upYear
     * @param upMonth
     * @return void
     * @throws:
    **/
    void updateZfcl(@Param("upYear") String upYear, @Param("upMonth") String upMonth);
}




