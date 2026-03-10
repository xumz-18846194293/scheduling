package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNhyzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnNhyzbbService extends IService<DpZfxnNhyzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNhy(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetZfxnNhy();
}
