package com.bdsoft.bigScreenExtract.sy.service;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyNzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSyNzbbService extends IService<DpSyNzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteSyNzd(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetSyNzd();
}
