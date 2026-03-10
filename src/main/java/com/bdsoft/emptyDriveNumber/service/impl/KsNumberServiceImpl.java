package com.bdsoft.emptyDriveNumber.service.impl;

import com.bdsoft.emptyDriveNumber.entity.KsNumber;
import com.bdsoft.emptyDriveNumber.mapper.KsNumberMapper;
import com.bdsoft.emptyDriveNumber.service.IKsNumberService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 空驶订单表 服务实现类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-09
 */
@Service
public class KsNumberServiceImpl extends ServiceImpl<KsNumberMapper, KsNumber> implements IKsNumberService {

}
