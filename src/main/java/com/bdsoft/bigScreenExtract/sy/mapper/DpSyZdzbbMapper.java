package com.bdsoft.bigScreenExtract.sy.mapper;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyZdzbb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * @Entity com.bdsoft.bigScreenExtract.sy.entity.DpSyZdzbb
 */
@Repository
public interface DpSyZdzbbMapper extends BaseMapper<DpSyZdzbb> {
    /**
     * 删除首页-支队指标表
     *
     */
    void deleteSyZdzd();

    /**
     * 查询插入首页-支队指标表
     *
     */
    void getSetSyZdZD();

    /**
     * 更新首页考试通过人数-演示数据
     *
     */
    void updateKstgrs();

    /**
     * 更新首页参加考试人数-演示数据
     *
     */
    void updateCjksrs();
}




