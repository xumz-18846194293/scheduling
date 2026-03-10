package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 处罚案件信息表 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-06
 */
public interface IPunishCaseInfoService extends IService<PunishCaseInfo> {

    void setPunishCaseInfoData();


    void setPunishCaseInfoDataWithDate(String startDate, String endDate);

    String getLastUpdateTime();

    //对比处罚前置机与分析研判库数据量，对不上跑下当天数据
    void contrastPunsihInfo();
}
