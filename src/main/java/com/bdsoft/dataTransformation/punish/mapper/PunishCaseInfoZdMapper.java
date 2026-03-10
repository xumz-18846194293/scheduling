package com.bdsoft.dataTransformation.punish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PunishCaseInfoZdMapper extends BaseMapper<PunishCaseInfo> {
    void deletePunishCaseInfoZdData();


}
