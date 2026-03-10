package com.bdsoft.bigScreenExtract.skgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRzdqyxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglNxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglRxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglRzdqyxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglNxsnrzbbService;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglRxsnrzbbService;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglRzdqyxsnrzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSkglRzdqyxsnrzbbServiceImpl extends ServiceImpl<DpSkglRzdqyxsnrzbbMapper, DpSkglRzdqyxsnrzbb>
    implements DpSkglRzdqyxsnrzbbService {

    @Autowired
    private DpSkglRzdqyxsnrzbbMapper dpSkglRzdqyxsnrzbbMapper;

    @Override
    public void deleteRzdqyxsnrzbb(String startTime, String endTime) {
        dpSkglRzdqyxsnrzbbMapper.deleteSkglRzdqyxsnrzbb(startTime,endTime);
    }

    @Override
    public void getsetRzdqyxsnrzbb(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //删除数据
        deleteRzdqyxsnrzbb(startTimeHyphen,endTimeHyphen);
        //查询插入
        dpSkglRzdqyxsnrzbbMapper.getsetSkglRzdqyxsnrzbb(startTime,endTime);
    }
}




