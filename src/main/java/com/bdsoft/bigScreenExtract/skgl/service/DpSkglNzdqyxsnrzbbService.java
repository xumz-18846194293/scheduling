package com.bdsoft.bigScreenExtract.skgl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNzdqyxsnrzbb;

/**
 *
 */
public interface DpSkglNzdqyxsnrzbbService extends IService<DpSkglNzdqyxsnrzbb>{
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteNzdqyxsnrzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetNzdqyxsnrzbb();

}
