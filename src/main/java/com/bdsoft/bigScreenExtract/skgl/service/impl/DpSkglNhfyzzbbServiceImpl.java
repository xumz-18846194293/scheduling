package com.bdsoft.bigScreenExtract.skgl.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.skgl.entity.DpSkglNhfyzzbb;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglNhfyzzbbService;
import com.bdsoft.bigScreenExtract.skgl.mapper.DpSkglNhfyzzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSkglNhfyzzbbServiceImpl extends ServiceImpl<DpSkglNhfyzzbbMapper, DpSkglNhfyzzbb>
    implements DpSkglNhfyzzbbService{
    @Autowired
    private DpSkglNhfyzzbbService dpSkglNhfyzzbbService;

    @Autowired
    private DpSkglNhfyzzbbMapper dpSkglNhfyzzbbMapper;

    /**
     * 删除表数据
     * @param startTime
     * @param endTime
     */
    @Override
    public void deleteNhfyzzbb(String startTime, String endTime) {
        dpSkglNhfyzzbbMapper.deleteSkglNhfyzzbb(startTime, endTime);
    }

    /**
     * 查询插入表数据
     */
    @Override
    public void getsetNhfyzzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表数据
        deleteNhfyzzbb(startTime,endTime);
        dpSkglNhfyzzbbMapper.getsetSkglNhfyzzbb(startTime,endTime);
    }
}




