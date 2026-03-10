package com.bdsoft.bigScreenExtract.sy.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.bigScreenExtract.ajsl.constants.TimeConstant;
import com.bdsoft.bigScreenExtract.ajsl.util.TransitionTime;
import com.bdsoft.bigScreenExtract.sy.entity.DpSyYzdzbb;
import com.bdsoft.bigScreenExtract.sy.service.DpSyYzdzbbService;
import com.bdsoft.bigScreenExtract.sy.mapper.DpSyYzdzbbMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/**
 *
 */
@Service
@DS("slave_1")
public class DpSyYzdzbbServiceImpl extends ServiceImpl<DpSyYzdzbbMapper, DpSyYzdzbb>
    implements DpSyYzdzbbService{

    @Autowired
    private DpSyYzdzbbService dpSyYzdzbbService;

    @Autowired
    private DpSyYzdzbbMapper dpSyYzdzbbMapper;

    @Override
    public void deleteSyYzd(String startTime, String endTime) {
        dpSyYzdzbbMapper.deleteSyYzd(startTime,endTime);
    }

    @Override
    public void getSetSyYzd(){
        //获取日期
        Map time = TransitionTime.getTime(TimeConstant.timeType_month, TimeConstant.month);
        String startTime = String.valueOf(time.get("startTime"));
        String endTime = String.valueOf(time.get("endTime"));
        //删除表
        dpSyYzdzbbService.deleteSyYzd(startTime,endTime);
        //更新表
        dpSyYzdzbbMapper.getSetSyYzdZD(startTime,endTime);
        dpSyYzdzbbMapper.getSetSyYzdDD(startTime,endTime);
        int month = Calendar.getInstance().get(Calendar.MONTH) + 1;
        String monthStr = "";
        if(month <= 9){
            monthStr = "0"+month;
        }else{
            monthStr = String.valueOf(month);
        }
        // 重置执法车辆
        dpSyYzdzbbMapper.initZfcl();
        for(int i=0;i<=5;i++){
            dpSyYzdzbbMapper.updateZfcl(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)-i),monthStr);
        }
    }
}




