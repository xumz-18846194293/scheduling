package com.bdsoft.dataTransformation.punish.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;

import java.util.List;
import java.util.Map;

public interface IPunishCasePartyZdService extends IService<PunishCaseParty> {
    void SetPunishCasePartyZd();


    List<Map> getTest();
}
