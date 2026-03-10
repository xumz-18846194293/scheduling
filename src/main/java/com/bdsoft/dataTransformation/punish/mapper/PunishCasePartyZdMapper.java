package com.bdsoft.dataTransformation.punish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PunishCasePartyZdMapper extends BaseMapper<PunishCaseParty> {
    void deletePunishCasePartyZd();

    List<Map> getTest();
}
