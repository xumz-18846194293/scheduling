package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzbb
 */
@Repository
public interface DpZfxnNzbbMapper extends BaseMapper<DpZfxnNzbb> {
    /**
     * 删除表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNzb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入表
     * @param startTime
     * @param endTime
     */
    void getSetZfxnNzb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




