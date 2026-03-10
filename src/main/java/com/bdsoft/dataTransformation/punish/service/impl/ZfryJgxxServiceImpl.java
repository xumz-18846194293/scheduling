package com.bdsoft.dataTransformation.punish.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.ZfryJgxx;
import com.bdsoft.dataTransformation.punish.mapper.ZfryJgxxMapper;
import com.bdsoft.dataTransformation.punish.service.IZfryJgxxService;
import org.springframework.stereotype.Service;

/**
 * 机构信息serviceImpl
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName ZfryJgxxServiceImpl.java
 * @createTime 2024年01月10日 11:35:00
 */
@Service
@DS("slave_6")
public class ZfryJgxxServiceImpl extends ServiceImpl<ZfryJgxxMapper, ZfryJgxx> implements IZfryJgxxService {
}
