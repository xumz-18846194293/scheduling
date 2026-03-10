package com.bdsoft.bigScreenExtract.ajsl.service;

import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdzbb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 *
 */
public interface DpAjslRzdzbbService extends IService<DpAjslRzdzbb>{
    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    void deletRzdzbbData(String startTime,String endTime);

    /**
     * 查询插入表数据
     */
    void getsetRzdzbbData();

}
