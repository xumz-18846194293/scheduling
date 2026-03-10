package com.bdsoft.bigScreenExtract.jsjb.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.jsjb.entity.DpJsjbRzdhyzbb;
import com.bdsoft.bigScreenExtract.jsjb.mapper.DpJsjbRzdhyzbbMapper;
import com.bdsoft.bigScreenExtract.jsjb.service.DpJsjbRzdhyzbbService;
import com.bdsoft.bigScreenExtract.skgl.service.DpSkglRxsnrzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author pc
 * @description 针对表【DP_JSJB_RZDHYZBB(大屏-接诉即办-日支队行业指标表)】的数据库操作Service实现
 * @createDate 2022-05-11 09:54:44
 */
@Service
@DS("slave_1")
public class DpJsjbRzdhyzbbServiceImpl extends ServiceImpl<DpJsjbRzdhyzbbMapper, DpJsjbRzdhyzbb>
        implements DpJsjbRzdhyzbbService {
    @Autowired
    private DpJsjbRzdhyzbbMapper dpJsjbRzdhyzbbMapper;

    @Autowired
    private DpJsjbRzdhyzbbService dpJsjbRzdhyzbbService;

    @Override
    public void deleteJsjbRzdhyzbb(String startTime, String endTime) {
        dpJsjbRzdhyzbbMapper.deleteJsjbRzdhyzbb(startTime, endTime);
    }

    @Override
    public void getsetJsjbRzdhyzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_date, TimeConstant.date);
        String startTime = String.valueOf(time.get("startTime"));
        String startTimeHyphen = String.valueOf(time.get("startTimeHyphen"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeHyphen = String.valueOf(time.get("endTimeHyphen"));
        //删除数据
        dpJsjbRzdhyzbbService.deleteJsjbRzdhyzbb(startTimeHyphen,endTimeHyphen);
        //查询插入
        dpJsjbRzdhyzbbMapper.getSetJsjbRzdhyzbb(startTime,endTime);
    }
}
