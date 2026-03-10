package com.bdsoft.dataTransformation.other.service;

import com.bdsoft.dataTransformation.other.entity.TleisMviewParkCar1;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
public interface ITleisMviewParkCar1Service extends IService<TleisMviewParkCar1> {
    //入库处罚信息暂扣车辆数据
    void setTleisMviewParkCar1Data();

    void deleteTleisMviewParkCar1Data();
}
