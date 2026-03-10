package com.bdsoft.dataTransformation.inspect.mapper;

import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SfjMapper {
    //查询司法局检查基本信息数据
    List<ZfjcJcjbxx> getSfjJcxx();

    //查询司法局一般案件当事人数据
    List<PunishCaseParty> getSfjDsrxx();

    //入库司法局处罚立案信息
    List<PunishCaseInfoSfj> getsfjCfxx(String Date);
}
