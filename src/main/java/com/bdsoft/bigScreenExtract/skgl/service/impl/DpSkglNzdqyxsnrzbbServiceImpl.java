package com.bdsoft.bigScreenExtract.skgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNzdqyxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglNzdqyxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglNzdqyxsnrzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSkglNzdqyxsnrzbbServiceImpl extends ServiceImpl<DpSkglNzdqyxsnrzbbMapper, DpSkglNzdqyxsnrzbb>
    implements DpSkglNzdqyxsnrzbbService {

    @Autowired
    private DpSkglNzdqyxsnrzbbMapper dpSkglNzdqyxsnrzbbMapper;

    @Override
    public void deleteNzdqyxsnrzbb(String startTime, String endTime) {
        dpSkglNzdqyxsnrzbbMapper.deleteSkglNzdqyxsnrzbb(startTime,endTime);
    }

    @Override
    public void getsetNzdqyxsnrzbb(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除数据
        deleteNzdqyxsnrzbb(startTime,endTime);
        //查询插入
        dpSkglNzdqyxsnrzbbMapper.getsetSkglNzdqyxsnrzbb(startTime,endTime);
    }
}




