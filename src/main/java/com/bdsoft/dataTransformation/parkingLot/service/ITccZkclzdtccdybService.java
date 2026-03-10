package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccZkclzdtccdyb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 暂扣车辆支队停车场对应表 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccZkclzdtccdybService extends IService<TccZkclzdtccdyb> {

    void setTccZkclzdtccdybData();
}
