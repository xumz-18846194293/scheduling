package com.bdsoft.bigScreenExtract.skgl.service;

import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRxsnrzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSkglRxsnrzbbService extends IService<DpSkglRxsnrzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteRxsnrzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetRxsnrzbb();
}
