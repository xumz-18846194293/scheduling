package com.bdsoft.bigScreenExtract.skgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglNxsnrzbbService;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglNxsnrzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSkglNxsnrzbbServiceImpl extends ServiceImpl<DpSkglNxsnrzbbMapper, DpSkglNxsnrzbb>
    implements DpSkglNxsnrzbbService{

    @Autowired
    private DpSkglNxsnrzbbService dpSkglNxsnrzbbService;

    @Autowired
    private DpSkglNxsnrzbbMapper dpSkglNxsnrzbbMapper;

    @Override
    public void deleteNxsnrzbb(String startTime, String endTime) {
        dpSkglNxsnrzbbMapper.deleteSkglNxsnrzbb(startTime,endTime);
    }

    @Override
    public void getsetNxsnrzbb(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表数据
        deleteNxsnrzbb(startTime,endTime);
        dpSkglNxsnrzbbMapper.getsetSkglNxsnrzbb(startTime,endTime);
    }
}




