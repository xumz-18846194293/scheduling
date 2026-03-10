package com.bdsoft.addressTranslation.service;

import com.bdsoft.addressTranslation.entity.PunishCaseInfoZh;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 处罚案件信息表 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-29
 */
public interface IPunishCaseInfoZhService extends IService<PunishCaseInfoZh> {

    List<PunishCaseInfoZh> getPunishCaseInfoData();
}
