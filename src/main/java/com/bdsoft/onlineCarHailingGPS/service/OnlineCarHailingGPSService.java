package com.bdsoft.onlineCarHailingGPS.service;

import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;

import java.util.List;

/**
 *  网约车GPS 服务类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
public interface OnlineCarHailingGPSService {
    public void saveOnlineCarHailingGPS(List<OnlineCarHailingGPS> carHailingGPSList);

    public void setWycGPSDataToRedis(List<OnlineCarHailingGPS> carHailingGPSList);

    void sendingMQGPS(List<OnlineCarHailingGPS> onlineCarHailingGPS);
}
