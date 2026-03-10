package com.bdsoft.bigScreenExtract.zfxn.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnRzdzbb;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnRhyzbbService;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnRzdzbbService;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnRzdzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpZfxnRzdzbbServiceImpl extends ServiceImpl<DpZfxnRzdzbbMapper, DpZfxnRzdzbb>
    implements DpZfxnRzdzbbService{

    @Autowired
    private DpZfxnRzdzbbService dpZfxnRzdzbbService;

    @Autowired
    private DpZfxnRzdzbbMapper dpZfxnRzdzbbMapper;

    @Override
    public void deleteZfxnRzd(String startTime, String endTime) {
        dpZfxnRzdzbbMapper.deleteZfxnRzd(startTime, endTime);
    }

    @Override
    public void getsetZfxnRzd() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //删除表
        dpZfxnRzdzbbService.deleteZfxnRzd(startTimeHyphen,endTimeHyphen);
        //查询插入表
        dpZfxnRzdzbbMapper.getsetZfxnRzd(startTime,endTime);
    }
}




