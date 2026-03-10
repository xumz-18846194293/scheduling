package com.bdsoft.bigScreenExtract.sy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzbb;

/**
 *
 */
public interface DpSyYzbbService extends IService<DpSyYzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteSyYzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetSyYzbb();
}
