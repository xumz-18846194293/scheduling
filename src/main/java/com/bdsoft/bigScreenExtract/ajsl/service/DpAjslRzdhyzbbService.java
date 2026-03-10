package com.bdsoft.bigScreenExtract.ajsl.service;

import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdhyzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpAjslRzdhyzbbService extends IService<DpAjslRzdhyzbb> {
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deletRzdhyzbbData(String startTime,String endTime);

    /**
     * 查询插入表数据
     */
    void getsetRzdhyzbbData();
}
