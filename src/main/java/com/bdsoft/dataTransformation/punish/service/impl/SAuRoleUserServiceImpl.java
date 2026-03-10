package com.bdsoft.dataTransformation.punish.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.SAuRoleUser;
import com.bdsoft.dataTransformation.punish.mapper.SAuRoleUserMapper;
import com.bdsoft.dataTransformation.punish.service.SAuRoleUserService;
import org.springframework.stereotype.Service;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName SAuRoleUserServiceImpl.java
 * @createTime 2024年01月16日 18:44:00
 */
@Service
@DS("slave_1")
public class SAuRoleUserServiceImpl extends ServiceImpl<SAuRoleUserMapper, SAuRoleUser> implements SAuRoleUserService {
}
