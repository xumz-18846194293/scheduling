package com.bdsoft.bigScreenExtract.skgl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglYzdqyxsnrzbb;

/**
 *
 */
public interface DpSkglYzdqyxsnrzbbService extends IService<DpSkglYzdqyxsnrzbb>{
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteYzdqyxsnrzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetYzdqyxsnrzbb();

}
