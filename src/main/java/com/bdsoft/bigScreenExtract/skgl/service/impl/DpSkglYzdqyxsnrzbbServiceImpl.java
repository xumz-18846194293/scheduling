package com.bdsoft.bigScreenExtract.skgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglRxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglYzdqyxsnrzbb;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglNxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglRxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglYzdqyxsnrzbbMapper;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglNxsnrzbbService;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglRxsnrzbbService;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglYzdqyxsnrzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSkglYzdqyxsnrzbbServiceImpl extends ServiceImpl<DpSkglYzdqyxsnrzbbMapper, DpSkglYzdqyxsnrzbb>
    implements DpSkglYzdqyxsnrzbbService {

    @Autowired
    private DpSkglYzdqyxsnrzbbMapper dpSkglYzdqyxsnrzbbMapper;

    @Override
    public void deleteYzdqyxsnrzbb(String startTime, String endTime) {
        dpSkglYzdqyxsnrzbbMapper.deleteSkglYzdqyxsnrzbb(startTime,endTime);
    }

    @Override
    public void getsetYzdqyxsnrzbb(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除数据
        deleteYzdqyxsnrzbb(startTime,endTime);
        //查询插入
        dpSkglYzdqyxsnrzbbMapper.getsetSkglYzdqyxsnrzbb(startTime,endTime);
    }
}




