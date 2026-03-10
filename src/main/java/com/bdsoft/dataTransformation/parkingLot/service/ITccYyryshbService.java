package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccYyryshb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccYyryshbService extends IService<TccYyryshb> {
    //入库停车场相关——押运人员审核表数据
    void setTccYyryshbData();
}
