package com.bdsoft.bigScreenExtract.zfxn.mapper;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNhyzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNhyzbb
 */
@Repository
public interface DpZfxnNhyzbbMapper extends BaseMapper<DpZfxnNhyzbb> {
    /**
     * 删除标表
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 查询插入指标表
     * @param startTime
     * @param endTime
     */
    void getSetZfxnNhy(@Param("startTime") String startTime, @Param("endTime") String endTime);

}




