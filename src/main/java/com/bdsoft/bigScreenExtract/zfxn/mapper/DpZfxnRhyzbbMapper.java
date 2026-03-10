package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRhyzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRhyzbb
 */
@Repository
public interface DpZfxnRhyzbbMapper extends BaseMapper<DpZfxnRhyzbb> {
    /**
     * 删除表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnRhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入表
     * @param startTime
     * @param endTime
     */
    void getsetZfxnRhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




