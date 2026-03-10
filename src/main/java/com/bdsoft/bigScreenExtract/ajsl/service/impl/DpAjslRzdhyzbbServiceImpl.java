package com.bdsoft.bigScreenExtract.ajsl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdhyzbb;
import com.bdsoft.bigScreenExtract.ajsl.service.DpAjslRzdhyzbbService;
import com.bdsoft.bigScreenExtract.ajsl.mapper.DpAjslRzdhyzbbMapper;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpAjslRzdhyzbbServiceImpl extends ServiceImpl<DpAjslRzdhyzbbMapper, DpAjslRzdhyzbb>
    implements DpAjslRzdhyzbbService{

    @Autowired
    private DpAjslRzdhyzbbService dpAjslRzdhyzbbService;

    @Autowired
    private DpAjslRzdhyzbbMapper dpAjslRzdhyzbbMapper;

    @Override
    public void deletRzdhyzbbData(String startTime, String endTime) {
        dpAjslRzdhyzbbMapper.deleteAjslRzdhyzbb(startTime, endTime);
    }

    @Override
    public void getsetRzdhyzbbData(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //删除表数据
        dpAjslRzdhyzbbService.deletRzdhyzbbData(startTimeHyphen,endTimeHyphen);
        //查询更新数据
        dpAjslRzdhyzbbMapper.getsetAjslRzdhyzbb(startTime,endTime);

    }
}




