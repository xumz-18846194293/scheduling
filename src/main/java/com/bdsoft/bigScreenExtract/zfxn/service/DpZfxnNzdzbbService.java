package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnNzdzbbService extends IService<DpZfxnNzdzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnNzd(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetZfxnNzd();
}
