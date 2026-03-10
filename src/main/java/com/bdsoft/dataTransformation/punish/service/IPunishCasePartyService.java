package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-17
 */
public interface IPunishCasePartyService extends IService<PunishCaseParty> {


    void SetPunishCaseParty();

    void deletePunishCaseParty();

    //入库司法局处罚当事人信息
    void setSfjDsrxx();

    void SetPunishCasePartyWithDate(String startDate, String endDate);
}
