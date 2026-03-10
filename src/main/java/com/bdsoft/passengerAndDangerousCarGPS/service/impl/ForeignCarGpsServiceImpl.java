package com.bdsoft.passengerAndDangerousCarGPS.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.util.mapUtil;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.passengerAndDangerousCarGPS.entity.ForeignCarGps;
import com.bdsoft.passengerAndDangerousCarGPS.mapper.ForeignCarGpsMapper;
import com.bdsoft.passengerAndDangerousCarGPS.service.IForeignCarGpsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.positionSwitchUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 外埠进京车辆GPS 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-27
 */
@Service
public class ForeignCarGpsServiceImpl extends ServiceImpl<ForeignCarGpsMapper, ForeignCarGps> implements IForeignCarGpsService {

    @Autowired
    private ForeignCarGpsMapper foreignCarGpsMapper;

    /**
     * 外埠进京车辆查询轨迹
     * @param trackVo
     * @return
     * @throws Exception
     */
    @Override
    public Track getIForeignCarTrackGPS(TrackVo trackVo) throws Exception {
        Track track = new Track();
        List<Map<String, String>> jwdList = new ArrayList<>();

//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("numberPlates",trackVo.getVehicleLicense());
//        queryWrapper.orderByDesc("gpsTime");
//        queryWrapper.between("gpsTime",trackVo.getStartDate(),trackVo.getEndDate());
//        queryWrapper.orderByDesc("gpsTime");
        List<ForeignCarGps> foreignCarGpsList = foreignCarGpsMapper.queryForeignCarTrackGPS(trackVo.getVehicleLicense(),trackVo.getStartDate(),trackVo.getEndDate());
//        List<ForeignCarGps> foreignCarGpsList = list(queryWrapper);
        for (ForeignCarGps foreignCarGps : foreignCarGpsList) {
            //判断坐标是否在中国境内
            /*if(!mapUtil.isInChina("WGS-84",Double.valueOf(foreignCarGps.getLongitude()),Double.valueOf(foreignCarGps.getLatitude()))){
                continue;
            }*/
            //定位经纬度 装载
            Map<String, String> jwdmap = new HashMap<>();
            jwdmap = CommonUtils.GPSformatConversion("WGS-84", foreignCarGps.getLongitude(), foreignCarGps.getLatitude());
            //方位
            jwdmap.put("FX", positionSwitchUtils.positionSwitch(trackVo.getIndustryType(), foreignCarGps.getAzimuth()));
            //车牌号
            jwdmap.put("CPH", trackVo.getVehicleLicense());
            //GPS 时间
            jwdmap.put("SJ", foreignCarGps.getGpsTime());
            //速度
            jwdmap.put("SD", foreignCarGps.getInstantaneousVelocity());

            jwdList.add(jwdmap);
        }
        track.setCph(trackVo.getVehicleLicense());
        //轨迹查询返回
        track.setCoordList(jwdList);
        return track;
    }

    /**
     * 外埠进京车辆查询定位
     * @param trackVo
     * @return
     * @throws Exception
     */
    @Override
    public Coord getIForeignCarCoordGPS(TrackVo trackVo) throws Exception {
        Coord coord = new Coord();
        List<Map<String, String>> jwdList = new ArrayList<>();

        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("numberPlates",trackVo.getVehicleLicense());
        queryWrapper.orderByDesc("gpsTime");
        ForeignCarGps foreignCarGps = getOne(queryWrapper);
        if(foreignCarGps == null){
            return coord;
        }
        //定位经纬度 装载
        Map<String, String> jwdmap = new HashMap<>();
        jwdmap.put("Lon",foreignCarGps.getLongitude());
        jwdmap.put("Lat",foreignCarGps.getLatitude());
        jwdmap.put("gpsTime",foreignCarGps.getGpsTime());

        coord.setCph(trackVo.getVehicleLicense());//车牌号
        coord.setZt("");//状态
        coord.setCs(foreignCarGps.getInstantaneousVelocity());//车速
        coord.setFw(foreignCarGps.getAzimuth());
        coord.setZhhcsj( foreignCarGps.getGpsTime());
        //定位经纬度 装载
        jwdList.add(jwdmap);
        return coord;
    }


}
