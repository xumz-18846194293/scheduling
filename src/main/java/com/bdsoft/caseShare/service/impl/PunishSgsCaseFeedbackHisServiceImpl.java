package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.sgs.PunishSgsCaseFeedbackHis;
import com.bdsoft.caseShare.mapper.PunishSgsCaseFeedbackHisMapper;
import com.bdsoft.caseShare.service.PunishSgsCaseFeedbackHisService;
import org.springframework.stereotype.Service;

/**
 * @author shiwei
 * @description 针对表【PUNISH_SGS_CASE_FEEDBACK(立案信息补充表)】的数据库操作Service实现
 * @createDate 2022-10-25 14:12:27
 */
@Service
@DS("slave_1")
public class PunishSgsCaseFeedbackHisServiceImpl extends ServiceImpl<PunishSgsCaseFeedbackHisMapper, PunishSgsCaseFeedbackHis>
        implements PunishSgsCaseFeedbackHisService {
}




