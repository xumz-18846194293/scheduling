package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccAjb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccAjbService extends IService<TccAjb> {
    //获取停车场案件表数据
    void setTccAjbDaTa();
}
