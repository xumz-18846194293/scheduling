package com.bdsoft.dataTransformation.punish.service;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.entity.ZfxwDsrxxb;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-24
 */
public interface IZfxwDsrxxbService extends IService<ZfxwDsrxxb> {

    void setZfxwDsrxxbData();

    void delZfxwDsrxxbData();

    List<PunishCaseParty> getPunishCasePartyData(String lastUpTime);

    List<PunishCaseParty> getPunishCasePartyDataWithDate(String startDate, String endDate);

    void setZfxwDsrxxbDataWithDate(String startDate, String endDate);
}
