package com.bdsoft.bigScreenExtract.sy.service;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSyYzdzbbService extends IService<DpSyYzdzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteSyYzd(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetSyYzd();
}
