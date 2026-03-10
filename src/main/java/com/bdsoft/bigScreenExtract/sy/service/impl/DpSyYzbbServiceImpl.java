package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzbb;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyYzbbMapper;
import com.bdsoft.bigScreenExtract.sy.service.DpSyYzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSyYzbbServiceImpl extends ServiceImpl<DpSyYzbbMapper, DpSyYzbb>
    implements DpSyYzbbService{

    @Autowired
    private DpSyYzbbService dpSyYzbbService;

    @Autowired
    private DpSyYzbbMapper dpSyYzbbMapper;

    @Override
    public void deleteSyYzbb(String startTime, String endTime) {
        dpSyYzbbMapper.deleteSyYzbb(startTime, endTime);
    }

    @Override
    public void getSetSyYzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpSyYzbbService.deleteSyYzbb(startTime,endTime);
        //更新表
        dpSyYzbbMapper.getSetSyYzbb(startTime,endTime);
    }
}




