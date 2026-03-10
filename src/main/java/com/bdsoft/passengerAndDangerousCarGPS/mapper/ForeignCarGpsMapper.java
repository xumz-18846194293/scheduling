package com.bdsoft.passengerAndDangerousCarGPS.mapper;

import com.bdsoft.passengerAndDangerousCarGPS.entity.ForeignCarGps;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * 外埠进京车辆GPS Mapper 接口
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-27
 */
public interface ForeignCarGpsMapper extends BaseMapper<ForeignCarGps> {
    public List<ForeignCarGps> queryForeignCarTrackGPS(String numberPlates,String startDate,String endDate);
}
