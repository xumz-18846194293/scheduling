package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.punish.mapper.DsrDataMapper;
import com.bdsoft.dataTransformation.punish.mapper.HjCfjczkspMapper;
import com.bdsoft.dataTransformation.punish.service.HjCfjczkspService;
import com.bdsoft.util.PassageOfTimeUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
@DS("slave_4")
public class HjCfjczkspServiceImpl implements HjCfjczkspService {

    @Resource
    private HjCfjczkspMapper hjCfjczkspMapper;
    @Resource
    PassageOfTimeUtil passageOfTimeUtil;

    //时间偏移
    @Value("${passageOfTime}")
    private Integer minute;
    @Override
    public List<Map> getHjCfjczksp(String lastUpTime) {
//        Date date = new Date();
//        String Date = DateUtil.offsetMinute(date, -10).toString();

//        return hjCfjczkspMapper.getHjCfjczksp(Date);
        return hjCfjczkspMapper.getHjCfjczksp(lastUpTime);
//        return hjCfjczkspMapper.getHjCfjczksp("2023-12-01 00:00:00");
    }

    @Override
    public List<Map> getHjCfjczkspWithDate(String startDate, String endDate) {
        return hjCfjczkspMapper.getHjCfjczkspWithDate(startDate + "00:00:00", endDate + "00:00:00");
    }
}
