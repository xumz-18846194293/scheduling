package com.bdsoft.bigScreenExtract.ajsl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.entity.DpAjslRzdzbb;
import com.bdsoft.bigScreenExtract.ajsl.service.DpAjslRzdzbbService;
import com.bdsoft.bigScreenExtract.ajsl.mapper.DpAjslRzdzbbMapper;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpAjslRzdzbbServiceImpl extends ServiceImpl<DpAjslRzdzbbMapper, DpAjslRzdzbb>
    implements DpAjslRzdzbbService{

    @Autowired
    private DpAjslRzdzbbMapper dpAjslRzdzbbMapper;

    @Autowired
    private DpAjslRzdzbbService dpAjslRzdzbbService;

    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    @Override
    public void deletRzdzbbData(String startTime,String endTime){
        dpAjslRzdzbbMapper.deleteAjslRzdzbb(startTime,endTime);
    }

    /**
     * 查询插入表数据
     */
    @Override
    public void getsetRzdzbbData(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //抽取数据前先删除
        dpAjslRzdzbbService.deletRzdzbbData(startTimeHyphen,endTimeHyphen);
        //抽取数据
        dpAjslRzdzbbMapper.getsetAjslRzdzbb(startTime,endTime);
    }
}




