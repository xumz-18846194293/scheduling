package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccClrcb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccClrcbService extends IService<TccClrcb> {
    //入库停车场相关——车辆入场表数据
    void setTccClrcbData();
}
