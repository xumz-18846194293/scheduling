package com.bdsoft.dataTransformation.punish.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;

public interface IPunishCaseInfoZdService extends IService<PunishCaseInfo> {

    void setPunishCaseInfoZdData();

    /**
     * 指定时间段手动入库处罚案件立案信息到（GXZFZD）
     */
    void setPunishCaseInfoZdDataWithDate(String startDate,String endDate);


}
