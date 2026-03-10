package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyNyzdzbb;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyNyzdzbbMapper;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyNzbbMapper;
import com.bdsoft.bigScreenExtract.sy.service.DpSyNyzdzbbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
* @author pc
* @description 针对表【DP_SY_NYZDZBB(大屏首页-大屏-首页-年或月支队指标表)】的数据库操作Service实现
* @createDate 2022-06-23 15:11:41
*/
@Service
@DS("slave_1")
public class DpSyNyzdzbbServiceImpl extends ServiceImpl<DpSyNyzdzbbMapper, DpSyNyzdzbb>
    implements DpSyNyzdzbbService{

    @Autowired
    private DpSyNyzdzbbMapper dpSyNyzdzbbMapper;

    @Override
    public void deleteSyNyzdzbb(String startTime, String endTime) {
        dpSyNyzdzbbMapper.deleteSyNyzdzbb(startTime,endTime);
    }

    @Override
    public void getSetSyNyzdzbb() {
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_year, TimeConstant.year);
        Map timeMonth = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        String endTimeNy = String.valueOf(timeMonth.get("endTime"));
        //删除表
        deleteSyNyzdzbb(startTime,endTime);
        //更新表
        List<DpSyNyzdzbb> insertList = new ArrayList<>();
        //年份
        List<DpSyNyzdzbb> oneList;
        for(int i = Integer.valueOf(startTime);i<=Integer.valueOf(endTime);i++){
            oneList = dpSyNyzdzbbMapper.getSetZfxnNzd(String.valueOf(i));
            insertList.addAll(oneList);
        }
        //当前月
        oneList = dpSyNyzdzbbMapper.getSetZfxnNzd(endTimeNy);
        insertList.addAll(oneList);

        saveBatch(insertList);
    }
}




