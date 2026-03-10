package com.bdsoft.dataTransformation.punish.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;

public interface IPunishCaseInfoSfjService extends IService<PunishCaseInfoSfj> {
    //入库司法局处罚立案信息
    void setSfjCfxx();
}
