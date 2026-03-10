package com.bdsoft.dataTransformation.punish.mapper;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-17
 */
@Mapper
public interface PunishCasePartyMapper extends BaseMapper<PunishCaseParty> {

    void deletePunishCaseParty();

    String getLastUpdateTime();
}
