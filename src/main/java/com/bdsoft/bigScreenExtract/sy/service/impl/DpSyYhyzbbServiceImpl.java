package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyYhyzbb;
import com.bdsoft.bigScreenExtract.sy.service.DpSyYhyzbbService;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyYhyzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSyYhyzbbServiceImpl extends ServiceImpl<DpSyYhyzbbMapper, DpSyYhyzbb>
    implements DpSyYhyzbbService{

    @Autowired
    private DpSyYhyzbbService dpSyYhyzbbService;

    @Autowired
    private DpSyYhyzbbMapper dpSyYhyzbbMapper;

    @Override
    public void deleteSyYhy(String startTime, String endTime){
        dpSyYhyzbbMapper.deleteSyYhy(startTime, endTime);
    }

    @Override
    public void getSetSyYhy() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpSyYhyzbbService.deleteSyYhy(startTime,endTime);
        //更新表
        dpSyYhyzbbMapper.getSetSyYhy(startTime,endTime);
    }
}




