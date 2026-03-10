package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnYzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnYzbb
 */
@Repository
public interface DpZfxnYzbbMapper extends BaseMapper<DpZfxnYzbb> {
    /**
     * 删除表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnYzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入表
     * @param startTime
     * @param endTime
     */
    void getSetZfxnYzbb(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




