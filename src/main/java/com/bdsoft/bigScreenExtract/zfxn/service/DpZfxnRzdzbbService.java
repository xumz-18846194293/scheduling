package com.bdsoft.bigScreenExtract.zfxn.service;

import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRzdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpZfxnRzdzbbService extends IService<DpZfxnRzdzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteZfxnRzd(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetZfxnRzd();
}
