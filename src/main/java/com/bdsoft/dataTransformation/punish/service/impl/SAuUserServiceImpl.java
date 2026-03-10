package com.bdsoft.dataTransformation.punish.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.dataTransformation.punish.entity.SAuUser;
import com.bdsoft.dataTransformation.punish.mapper.SAuUserMapper;
import com.bdsoft.dataTransformation.punish.service.ISAuUserService;
import org.springframework.stereotype.Service;

@Service
@DS("slave_1")
public class SAuUserServiceImpl extends ServiceImpl<SAuUserMapper, SAuUser> implements ISAuUserService {

}

