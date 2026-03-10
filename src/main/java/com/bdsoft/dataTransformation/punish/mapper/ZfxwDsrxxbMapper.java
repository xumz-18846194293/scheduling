package com.bdsoft.dataTransformation.punish.mapper;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.bdsoft.dataTransformation.punish.entity.ZfxwDsrxxb;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-24
 */
public interface ZfxwDsrxxbMapper extends BaseMapper<ZfxwDsrxxb> {

    void delZfxwDsrxxbData();

    List<PunishCaseParty> getPunishCasePartyData(String Date);

    List<PunishCaseParty> getPunishCasePartyDataWithDate(String startDate, String endDate);


    String getLastUpdateTime();
}
