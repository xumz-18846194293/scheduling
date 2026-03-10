package com.bdsoft.passengerAndDangerousCarGPS.service;

import com.bdsoft.hbase.model.Coord;
import com.bdsoft.hbase.model.Track;
import com.bdsoft.hbase.vo.TrackVo;
import com.bdsoft.util.ResultData;

import java.util.List;
import java.util.Map;

public interface QueryGPSService {


    /**
     * @description: 轨迹查询
     * @author 徐明志
     * @date 2023/9/4 16:43
     * @version 1.0
     */
    ResultData queryTrack(TrackVo trackVo) throws Exception;

    /**
     * @description: 定位查询
     * @author 徐明志
     * @date 2023/9/4 16:43
     * @version 1.0
     */
    ResultData queryCoord(TrackVo trackVo) throws Exception;
    public List<Map<String, String>> queryGPSTrajectory(String vehicleLicense,String industryType,long starTimelong,long endTImelong) throws Exception;
    /**
     * @description: 查询巡游车轨迹方法
     * @author 徐明志
     * @date 2023/9/4 16:50
     * @version 1.0
     */
    public List<Map<String,String>> getXYCGJ(TrackVo trackVo) throws Exception;


    /**
     * @description: 查询巡游车定位方法
     * @author 徐明志
     * @date 2023/9/4 16:52
     * @version 1.0
     */
    public List<Map<String,String>> getXYCDW(TrackVo trackVo) throws Exception;
}
