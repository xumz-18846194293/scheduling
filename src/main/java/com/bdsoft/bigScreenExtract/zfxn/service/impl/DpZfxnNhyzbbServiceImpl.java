package com.bdsoft.bigScreenExtract.zfxn.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.zfxn.entity.DpZfxnNhyzbb;
import com.bdsoft.bigScreenExtract.zfxn.service.DpZfxnNhyzbbService;
import com.bdsoft.bigScreenExtract.zfxn.mapper.DpZfxnNhyzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpZfxnNhyzbbServiceImpl extends ServiceImpl<DpZfxnNhyzbbMapper, DpZfxnNhyzbb>
    implements DpZfxnNhyzbbService{

    @Autowired
    private DpZfxnNhyzbbService dpZfxnNhyzbbService;

    @Autowired
    private DpZfxnNhyzbbMapper dpZfxnNhyzbbMapper;

    @Override
    public void deleteZfxnNhy(String startTime, String endTime) {
        dpZfxnNhyzbbMapper.deleteZfxnNhy(startTime,endTime);
    }

    @Override
    public void getSetZfxnNhy() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpZfxnNhyzbbService.deleteZfxnNhy(startTime,endTime);
        //更新表
        dpZfxnNhyzbbMapper.getSetZfxnNhy(startTime,endTime);

    }
}




