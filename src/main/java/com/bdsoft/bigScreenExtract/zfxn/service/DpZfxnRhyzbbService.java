package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRhyzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnRhyzbbService extends IService<DpZfxnRhyzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnRhy(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetZfxnRhy();
}
