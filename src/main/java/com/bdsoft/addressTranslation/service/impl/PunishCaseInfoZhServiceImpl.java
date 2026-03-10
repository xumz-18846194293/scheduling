package com.bdsoft.addressTranslation.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.addressTranslation.entity.PunishCaseInfoZh;
import com.bdsoft.addressTranslation.mapper.PunishCaseInfoZhMapper;
import com.bdsoft.addressTranslation.service.IPunishCaseInfoZhService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 处罚案件信息表 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-29
 */
@Service
@DS("slave_2")
public class PunishCaseInfoZhServiceImpl extends ServiceImpl<PunishCaseInfoZhMapper, PunishCaseInfoZh> implements IPunishCaseInfoZhService {
    @Resource
    private PunishCaseInfoZhMapper punishCaseInfoZhMapper;
    @Override
    public List<PunishCaseInfoZh> getPunishCaseInfoData() {
        return punishCaseInfoZhMapper.getPunishCaseInfoData();
    }
}
