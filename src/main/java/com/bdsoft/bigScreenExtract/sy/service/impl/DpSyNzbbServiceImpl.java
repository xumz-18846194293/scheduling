package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNzbb;
import com.bdsoft.bigScreenExtract.sy.service.DpSyNzbbService;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyNzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSyNzbbServiceImpl extends ServiceImpl<DpSyNzbbMapper, DpSyNzbb>
    implements DpSyNzbbService{

    @Autowired
    private DpSyNzbbService dpSyNzbbService;

    @Autowired
    private DpSyNzbbMapper dpSyNzbbMapper;

    @Override
    public void deleteSyNzd(String startTime, String endTime) {
        dpSyNzbbMapper.deleteSyNzd(startTime, endTime);
    }

    @Override
    public void getSetSyNzd() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpSyNzbbService.deleteSyNzd(startTime,endTime);
        //更新表
        dpSyNzbbMapper.getSetSyNzd(startTime,endTime);
    }
}




