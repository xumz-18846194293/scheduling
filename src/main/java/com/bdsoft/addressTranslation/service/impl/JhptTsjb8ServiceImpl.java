package com.bdsoft.addressTranslation.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.addressTranslation.entity.JhptTsjb8;
import com.bdsoft.addressTranslation.mapper.JhptTsjb8Mapper;
import com.bdsoft.addressTranslation.service.IJhptTsjb8Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 投诉举报8月份数据 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2023-10-20
 */
@Service
@DS("slave_1")
public class JhptTsjb8ServiceImpl extends ServiceImpl<JhptTsjb8Mapper, JhptTsjb8> implements IJhptTsjb8Service {

}
