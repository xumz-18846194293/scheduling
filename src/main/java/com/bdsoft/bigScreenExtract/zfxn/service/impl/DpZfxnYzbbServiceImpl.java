package com.bdsoft.bigScreenExtract.zfxn.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnYzbb;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnYzbbService;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnYzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpZfxnYzbbServiceImpl extends ServiceImpl<DpZfxnYzbbMapper, DpZfxnYzbb>
    implements DpZfxnYzbbService{

    @Autowired
    private DpZfxnYzbbService dpZfxnYzbbService;

    @Autowired
    private DpZfxnYzbbMapper dpZfxnYzbbMapper;

    @Override
    public void deleteZfxnYzbb(String startTime, String endTime) {
        dpZfxnYzbbMapper.deleteZfxnYzbb(startTime, endTime);
    }

    @Override
    public void getSetZfxnYzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpZfxnYzbbService.deleteZfxnYzbb(startTime,endTime);
        //查询插入表
        dpZfxnYzbbMapper.getSetZfxnYzbb(startTime,endTime);
    }
}




