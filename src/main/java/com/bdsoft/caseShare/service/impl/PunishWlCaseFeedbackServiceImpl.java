package com.bdsoft.caseShare.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.caseShare.entity.wl.PunishWlCaseFeedback;
import com.bdsoft.caseShare.mapper.PunishWlCaseFeedbackMapper;
import com.bdsoft.caseShare.service.PunishWlCaseFeedbackService;
import org.springframework.stereotype.Service;

/**
 * @author shiwei
 * @description 针对表【PUNISH_WL_CASE_FEEDBACK的数据库操作Service实现
 * @createDate 2022-10-25 14:12:27
 */
@Service
@DS("slave_1")
public class PunishWlCaseFeedbackServiceImpl extends ServiceImpl<PunishWlCaseFeedbackMapper, PunishWlCaseFeedback> implements PunishWlCaseFeedbackService {

}




