package com.bdsoft.dataTransformation.punish.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.bdsoft.dataTransformation.punish.mapper.DsrDataMapper;
import com.bdsoft.dataTransformation.punish.service.DsrDataService;
import com.bdsoft.util.PassageOfTimeUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
//@DS("slave_3")
public class DsrDataServiceimpl implements DsrDataService {

//    @Resource
//    PassageOfTimeUtil passageOfTimeUtil;
//
//    @Resource
//    private DsrDataMapper dsrDataMapper;
//
//    //时间偏移
//    @Value("${passageOfTime}")
//    private Integer minute;

    @Override
    public List<Map> getDsr() {
//        Date date = new Date();
//        DateTime dateTime = DateUtil.offsetMinute(date, -10);
//        String Date = DateUtil.format(dateTime, "yyyyMMddHHmm");
//        return dsrDataMapper.getDsr(Date);
        return new ArrayList<>();
    }
}
