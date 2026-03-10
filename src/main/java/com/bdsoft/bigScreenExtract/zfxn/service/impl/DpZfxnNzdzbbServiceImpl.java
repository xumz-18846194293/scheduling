package com.bdsoft.bigScreenExtract.zfxn.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzdzbb;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnNzdzbbService;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnNzdzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpZfxnNzdzbbServiceImpl extends ServiceImpl<DpZfxnNzdzbbMapper, DpZfxnNzdzbb>
    implements DpZfxnNzdzbbService{

    @Autowired
    private DpZfxnNzdzbbService dpZfxnNzdzbbService;

    @Autowired
    private DpZfxnNzdzbbMapper dpZfxnNzdzbbMapper;

    @Override
    public void deleteZfxnNzd(String startTime, String endTime) {
        dpZfxnNzdzbbMapper.deleteZfxnNzd(startTime,endTime);
    }

    @Override
    public void getSetZfxnNzd() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpZfxnNzdzbbService.deleteZfxnNzd(startTime,endTime);
        //查询插入表
        dpZfxnNzdzbbMapper.getSetZfxnNzd(startTime,endTime);
    }
}




