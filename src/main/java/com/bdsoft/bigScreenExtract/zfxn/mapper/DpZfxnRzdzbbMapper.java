package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRzdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRzdzbb
 */
@Repository
public interface DpZfxnRzdzbbMapper extends BaseMapper<DpZfxnRzdzbb> {
    /**
     * 删除表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnRzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入表
     * @param startTime
     * @param endTime
     */
    void getsetZfxnRzd(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




