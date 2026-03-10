package com.bdsoft.bigScreenExtract.jsjb.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdzbb;
import com.bdsoft.bigScreenExtract.jsjb.mapper.DpJsjbRzdzbbMapper;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
* @author pc
* @description 针对表【DP_JSJB_RZDZBB(大屏-接诉即办-日支队平台指标表)】的数据库操作Service实现
* @createDate 2022-05-11 09:42:17
*/
@Service
@DS("slave_1")
public class DpJsjbRzdzbbServiceImpl extends ServiceImpl<DpJsjbRzdzbbMapper, DpJsjbRzdzbb>
    implements DpJsjbRzdzbbService {

    @Autowired
    private DpJsjbRzdzbbMapper dpJsjbRzdzbbMapper;

    @Override
    public void deleteJsjbRzdzbb(String startTime, String endTime) {
        dpJsjbRzdzbbMapper.deleteJsjbRzdzbb(startTime, endTime);
    }

    @Override
    public void getsetJsjbRzdzbb() {//获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //抽取数据前先删除
        deleteJsjbRzdzbb(startTimeHyphen,endTimeHyphen);
        //抽取数据
        dpJsjbRzdzbbMapper.getSetJsjbRzdzbb(startTime,endTime);

    }
}




