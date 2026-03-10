package com.bdsoft.bigScreenExtract.skgl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRzdqyxsnrzbb;

/**
 *
 */
public interface DpSkglRzdqyxsnrzbbService extends IService<DpSkglRzdqyxsnrzbb>{
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteRzdqyxsnrzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetRzdqyxsnrzbb();

}
