package com.bdsoft.dataTransformation.parkingLot.service;

import com.bdsoft.dataTransformation.parkingLot.entity.TccNdysjeb;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface ITccNdysjebService extends IService<TccNdysjeb> {
    //入库停车场——年度预算金额表数据
    void setTccNdysjebbData();
}
