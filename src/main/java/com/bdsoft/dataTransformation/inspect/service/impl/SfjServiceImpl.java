package com.bdsoft.dataTransformation.inspect.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.inspect.entity.ZfjcJcjbxx;
import com.bdsoft.dataTransformation.inspect.mapper.SfjMapper;
import com.bdsoft.dataTransformation.inspect.service.SfjService;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfo;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseInfoSfj;
import com.bdsoft.dataTransformation.punish.entity.PunishCaseParty;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @BelongsProject: scheduling
 * @BelongsPackage: com.bdsoft.dataTransformation.inspect.service.impl
 * @Author: lyc
 * @CreateTime: 2023-04-10  09:51
 * @Description: TODO
 * @Version: 1.0
 */
@Service
@DS("slave_8")
public class SfjServiceImpl implements SfjService {

    @Resource
    private SfjMapper sfjMapper;

    //查询司法局检查基本信息数据
    @Override
    public List<ZfjcJcjbxx> getSfjJcxx() {
        return sfjMapper.getSfjJcxx();
    }

    //查询司法局一般案件当事人数据
    @Override
    public List<PunishCaseParty> getSfjDsrxx() {
        return sfjMapper.getSfjDsrxx();
    }

    //查询司法局处罚信息数据
    @Override
    public List<PunishCaseInfoSfj> getsfjCfxx() {
        Date date = new Date();
        DateTime dateTime = DateUtil.offsetDay(date, -2);
        String Date = DateUtil.format(dateTime, "yyyy-MM-dd");
        List<PunishCaseInfoSfj> result = sfjMapper.getsfjCfxx(Date);
        return result;
    }

}