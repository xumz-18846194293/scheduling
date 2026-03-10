package com.bdsoft.dataTransformation.punish.mapper;

import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 处罚案件信息表 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-06
 */
@Mapper
public interface PunishCaseInfoMapper extends BaseMapper<PunishCaseInfo> {

    void deletePunishCaseInfoData();

    String getLastUpdateTime();

    String lastLcfUpdateTime();
}
