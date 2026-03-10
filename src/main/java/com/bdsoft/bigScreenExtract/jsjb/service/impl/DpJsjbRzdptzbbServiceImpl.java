package com.bdsoft.bigScreenExtract.jsjb.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdptzbb;
import com.bdsoft.bigScreenExtract.jsjb.mapper.DpJsjbRzdptzbbMapper;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdptzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author pc
 * @description 针对表【DP_JSJB_RZDPTZBB(大屏-接诉即办-日支队平台指标表)】的数据库操作Service实现
 * @createDate 2022-05-11 17:35:10
 */
@Service
@DS("slave_1")
public class DpJsjbRzdptzbbServiceImpl extends ServiceImpl<DpJsjbRzdptzbbMapper, DpJsjbRzdptzbb>
        implements DpJsjbRzdptzbbService {
    @Autowired
    private DpJsjbRzdptzbbMapper dpJsjbRzdptzbbMapper;

    @Override
    public void deleteJsjbRzdptzbb(String startTime, String endTime) {
        dpJsjbRzdptzbbMapper.deleteJsjbRzdptzbb(startTime, endTime);
    }

    @Override
    public void getsetJsjbRzdptzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //抽取数据前先删除
        deleteJsjbRzdptzbb(startTimeHyphen,endTimeHyphen);
        //抽取数据
        dpJsjbRzdptzbbMapper.getSetJsjbRzdptzbb(startTime,endTime);
    }
}




