package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccJjdb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccJjdbService extends IService<TccJjdb> {
    //入库停车场相关——交接单表数据
    void setTccJjdbData();
}
