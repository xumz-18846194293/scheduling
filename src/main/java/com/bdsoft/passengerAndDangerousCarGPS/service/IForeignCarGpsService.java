package com.bdsoft.passengerAndDangerousCarGPS.service;

import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.passengerAndDangerousCarGPS.entity.ForeignCarGps;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 外埠进京车辆GPS 服务类
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-27
 */
public interface IForeignCarGpsService extends IService<ForeignCarGps> {
    /**
     * 外埠进京车辆查询轨迹
     * @param trackVo
     * @return
     * @throws Exception
     */
    Track getIForeignCarTrackGPS(TrackVo trackVo) throws Exception;

    /**
     * 外埠进京车辆查询定位
     * @param trackVo
     * @return
     * @throws Exception
     */
    Coord getIForeignCarCoordGPS(TrackVo trackVo) throws Exception;

}
