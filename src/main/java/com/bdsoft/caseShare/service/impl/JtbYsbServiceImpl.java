package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.jtb.JtbYsb;
import com.bdsoft.caseShare.mapper.JtbYsbMapper;
import com.bdsoft.caseShare.service.JtbYsbService;
import org.springframework.stereotype.Service;

@Service
@DS("slave_1")
public class JtbYsbServiceImpl extends ServiceImpl<JtbYsbMapper, JtbYsb> implements JtbYsbService {

}




