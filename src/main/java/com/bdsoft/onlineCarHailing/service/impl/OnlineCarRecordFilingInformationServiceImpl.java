package com.bdsoft.onlineCarHailing.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.onlineCarHailing.entity.OnlineCarRecordFilingInformation;
import com.bdsoft.onlineCarHailing.mapper.OnlineCarRecordFilingInformationMapper;
import com.bdsoft.onlineCarHailing.model.OnlineCarRecordFilingInformationModel;
import com.bdsoft.onlineCarHailing.service.IOnlineCarRecordFilingInformationService;
import com.bdsoft.util.ResultData;
import com.bdsoft.util.sm2.ScheDulingSM2Utils;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 网约车人车备案信息表 服务实现类
 * </p>
 *
 * @author 徐明志
 * @since 2026-01-12
 */
@Service
public class OnlineCarRecordFilingInformationServiceImpl extends ServiceImpl<OnlineCarRecordFilingInformationMapper, OnlineCarRecordFilingInformation> implements IOnlineCarRecordFilingInformationService {

    /**
     * 网约车备案信息推送接口
     * @param carRecordFilingnModel
     * @return
     */
    @Override
    public ResultData receive(OnlineCarRecordFilingInformationModel carRecordFilingnModel) throws IOException {
        DecryptCarFilingInfo(carRecordFilingnModel);//解密字符串

        //处理到期数据
        QueryWrapper<OnlineCarRecordFilingInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("DRIVER_ID_CODE",carRecordFilingnModel.getDriverIdCode());
        queryWrapper.eq("PLATFORM_NAME",carRecordFilingnModel.getPlatformName());
        queryWrapper.eq("IS_EXPIRED",0);
        List<OnlineCarRecordFilingInformation> carRecordFilingInformationsList = this.list(queryWrapper);
        if(carRecordFilingInformationsList!=null && carRecordFilingInformationsList.size() > 0){
            for(OnlineCarRecordFilingInformation carRecordFilingInformation : carRecordFilingInformationsList){
                if(StrUtil.isNotEmpty(carRecordFilingnModel.getVehicleLicense()) && carRecordFilingnModel.getVehicleLicense().equals(carRecordFilingInformation.getVehicleLicense())){
                    carRecordFilingInformation.setIsExpired(1);
                    carRecordFilingInformation.setExpirationTime(new Date());
                    updateById(carRecordFilingInformation);
                }
            }
        }

        //保存数据处理
        OnlineCarRecordFilingInformation onlineCarRecordFilingInformation = new OnlineCarRecordFilingInformation();
        onlineCarRecordFilingInformation.setUuid(IdUtil.simpleUUID());
        BeanUtil.copyProperties(carRecordFilingnModel, onlineCarRecordFilingInformation);
        onlineCarRecordFilingInformation.setCreateTime(new Date());
        onlineCarRecordFilingInformation.setIsExpired(0);
        save(onlineCarRecordFilingInformation);
        return new ResultData("备案信息接收成功");
    }




    /**
     * 解密网约车备案信息  姓名，身份证号，联系电话
     * @param carRecordFilingnModel
     * @return
     */
    public OnlineCarRecordFilingInformationModel DecryptCarFilingInfo(OnlineCarRecordFilingInformationModel carRecordFilingnModel) throws IOException {
        Console.log("--解密网约车备案信息----解密原始数据--DriverName：" + carRecordFilingnModel.getDriverName()+"-- DriverIdCode:"+ carRecordFilingnModel.getDriverIdCode()+"-- Phone:"+ carRecordFilingnModel.getPhone());
        carRecordFilingnModel.setDriverName(ScheDulingSM2Utils.decryptString(carRecordFilingnModel.getDriverName()));
        carRecordFilingnModel.setDriverIdCode(ScheDulingSM2Utils.decryptString(carRecordFilingnModel.getDriverIdCode()));
        carRecordFilingnModel.setPhone(ScheDulingSM2Utils.decryptString(carRecordFilingnModel.getPhone()));
        Console.log("--解密网约车备案信息----解密原始数据--DriverName：" + carRecordFilingnModel.getDriverName()+"-- DriverIdCode:"+ carRecordFilingnModel.getDriverIdCode()+"-- Phone:"+ carRecordFilingnModel.getPhone());
        return carRecordFilingnModel;
    }
}
