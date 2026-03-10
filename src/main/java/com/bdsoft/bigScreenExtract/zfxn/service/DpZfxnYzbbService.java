package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnYzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnYzbbService extends IService<DpZfxnYzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnYzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetZfxnYzbb();
}
