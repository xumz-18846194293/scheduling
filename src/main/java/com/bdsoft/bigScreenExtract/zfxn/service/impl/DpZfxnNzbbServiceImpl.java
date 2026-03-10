package com.bdsoft.bigScreenExtract.zfxn.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNzbb;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnNhyzbbMapper;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnNzbbService;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnNzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpZfxnNzbbServiceImpl extends ServiceImpl<DpZfxnNzbbMapper, DpZfxnNzbb>
    implements DpZfxnNzbbService{

    @Autowired
    private DpZfxnNzbbService dpZfxnNzbbService;

    @Autowired
    private DpZfxnNzbbMapper dpZfxnNzbbMapper;

    @Override
    public void deleteZfxnNzb(String startTime, String endTime) {
        dpZfxnNzbbMapper.deleteZfxnNzb(startTime,endTime);
    }

    @Override
    public void getSetZfxnNzb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpZfxnNzbbService.deleteZfxnNzb(startTime,endTime);
        //更新插入表
        dpZfxnNzbbMapper.getSetZfxnNzb(startTime,endTime);
    }
}




