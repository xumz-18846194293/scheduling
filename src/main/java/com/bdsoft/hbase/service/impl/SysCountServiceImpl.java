package com.bdsoft.hbase.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.entity.SysCount;
import com.bdsoft.hbase.enums.DataTypeEnum;
import com.bdsoft.hbase.mapper.SysCountMapper;
import com.bdsoft.hbase.service.ISysCountService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <p>
 * 系统计数表 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-18
 */
@Service
public class SysCountServiceImpl extends ServiceImpl<SysCountMapper, SysCount> implements ISysCountService {

    /**
     * HBASE 数据记录数
     * @param tableValue
     * @param count
     */
    @Override
    public void setSysCount(String tableValue, Integer count, String day) {
        SysCount sysCount = new SysCount();
        switch (tableValue){
            case DataTypeConstant.ONLINE_CAR_HAILING_GPS:
                sysCount.setTableName(DataTypeEnum.ONLINE_CAR_HAILING_GPS.getName());
                break;
            case DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION:
                sysCount.setTableName(DataTypeEnum.ONLINE_CAR_SINGLE_OPERATION.getName());
                break;
            case DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS.getName());
                break;
            case DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_WX:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_WX.getName());
                break;
            case DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_SJ:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_SJ.getName());
                break;
            case DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_LY:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_LY.getName());
                break;

            case DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_QW:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_LY.getName());
                break;

            case DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_PUBLIC:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_LY.getName());
                break;

            case DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_SJKYWF:
                sysCount.setTableName(DataTypeEnum.PASSENGER_DANGEROUS_CAR_GPS_LY.getName());
                break;
        }
        sysCount.setUuid(IdUtil.simpleUUID());
        sysCount.setTableValue(tableValue);
        sysCount.setCreateTime(new Date());
        sysCount.setCount(count);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            sysCount.setStatDate(simpleDateFormat.parse(day));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        this.saveOrUpdate(sysCount);
    }

}
