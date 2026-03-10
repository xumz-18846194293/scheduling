package com.bdsoft.dataTransformation.inspect.service;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;

import java.util.List;

public interface SfjService {
    //查询司法局检查基本信息数据
    List<ZfjcJcjbxx> getSfjJcxx();

    //查询司法局一般，简易案件当事人数据
    List<PunishCaseParty> getSfjDsrxx();

    //查询司法局处罚信息数据
    List<PunishCaseInfoSfj> getsfjCfxx();
}
