package com.bdsoft.bigScreenExtract.sy.service;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyYhyzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSyYhyzbbService extends IService<DpSyYhyzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deleteSyYhy(String startTime,String endTime);

    /**
     * 获取更新表数据
     */
    void getSetSyYhy();
}
