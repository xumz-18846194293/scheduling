package com.bdsoft.bigScreenExtract.skgl.service;

import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSkglNhfyzzbbService extends IService<DpSkglNhfyzzbb>{
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteNhfyzzbb(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getsetNhfyzzbb();

}
