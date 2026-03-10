package com.bdsoft.bigScreenExtract.sy.service;

import com.bdsoft.bigScreenExtract.sy.entity.DpSyZdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpSyZdzbbService extends IService<DpSyZdzbb> {
    /**
     * 删除表数据
     *
     */
    void deleteSyZdzd();

    /**
     * 获取更新表数据
     */
    void getSetSyZdZD();
}
