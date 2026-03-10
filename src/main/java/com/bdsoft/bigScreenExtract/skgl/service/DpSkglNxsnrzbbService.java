package com.bdsoft.bigScreenExtract.skgl.service;

import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNxsnrzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSkglNxsnrzbbService extends IService<DpSkglNxsnrzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteNxsnrzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetNxsnrzbb();
}
