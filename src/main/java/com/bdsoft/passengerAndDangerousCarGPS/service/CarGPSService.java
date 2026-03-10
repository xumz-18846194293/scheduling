package com.bdsoft.passengerAndDangerousCarGPS.service;

import com.bdsoft.passengerAndDangerousCarGPS.entity.PassDangCarGps;

import java.util.List;

/**
 *  两客一危GPS数据 服务类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
public interface CarGPSService {

    /**
     * @description: 解析gps字符串
     * @author 徐明志
     * @date 2023/8/31 18:51
     * @version 1.0
     */
    public void analysisCarGps(String datastr);

    /**
     * @description: 保存gps数据到数据库与HBASE
     * @author 徐明志
     * @date 2023/8/31 18:52
     * @version 1.0
     */
    public void saveCarGPS(List<PassDangCarGps> passDangCarGpsList);

    /**
     * @description: 发送gps数据到mq数据共享
     * @author 徐明志
     * @date 2023/8/31 18:52
     * @version 1.0
     */
    public void sendingMQGPS(List<PassDangCarGps> passDangCarGpsList);

    /**
     * @description: 解析gps字符串为gps实体类
     * @author 徐明志
     * @date 2023/8/31 18:52
     * @version 1.0
     */
    public PassDangCarGps setSdCdcxsjCljcxxb(String objdata);
}
