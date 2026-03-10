package com.bdsoft.addressTranslation.mapper;

import com.bdsoft.addressTranslation.entity.PunishCaseInfoZh;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * 处罚案件信息表 Mapper 接口
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-29
 */
public interface PunishCaseInfoZhMapper extends BaseMapper<PunishCaseInfoZh> {

    List<PunishCaseInfoZh> getPunishCaseInfoData();
}
