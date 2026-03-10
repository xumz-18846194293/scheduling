package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzdzbb
 */
@Repository
public interface DpZfxnNzdzbbMapper extends BaseMapper<DpZfxnNzdzbb> {
    /**
     * 删除表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入表
     * @param startTime
     * @param endTime
     */
    void getSetZfxnNzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




