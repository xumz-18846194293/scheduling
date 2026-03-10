package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnNzbbService extends IService<DpZfxnNzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNzb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetZfxnNzb();
}
