package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.wl.TPenaltyTemplate;
import com.bdsoft.caseShare.mapper.TPenaltyTemplateMapper;
import com.bdsoft.caseShare.service.TPenaltyTemplateService;
import org.springframework.stereotype.Service;

@Service
@DS("slave_2")
public class TPenaltyTemplateServiceImpl extends ServiceImpl<TPenaltyTemplateMapper, TPenaltyTemplate>
        implements TPenaltyTemplateService {

}
