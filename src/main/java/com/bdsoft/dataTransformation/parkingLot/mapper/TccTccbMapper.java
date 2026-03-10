package com.bdsoft.dataTransformation.parkingLot.mapper;

import com.bdsoft.dataTransformation.parkingLot.entity.TccTccb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
public interface TccTccbMapper extends BaseMapper<TccTccb> {

    void delTccTccbData(String Date);
}
