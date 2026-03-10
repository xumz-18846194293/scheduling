package com.bdsoft.onlineCarHailingGPS.service.impl;

import cn.hutool.core.lang.Console;
import com.bdsoft.hbase.constant.DataTypeConstant;
import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.httpapi.constant.JtwGPSConstant;
import com.bdsoft.onlineCarHailingGPS.entity.OnlineCarHailingGPS;
import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;
import com.bdsoft.onlineCarHailingGPS.service.SingleOperationService;
import com.bdsoft.system.controller.SystemController;
import com.bdsoft.util.CommonUtils;
import com.bdsoft.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


/**
 *  网约车单次运营 服务实现类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
@Service
public class SingleOperationServiceImpl implements SingleOperationService {

    @Resource
    private HBaseService hbaseService;

    @Autowired
    private RedisUtil redisUtil;

    /* * @Title: saveOnlineCarHailingGPS
     * @Description: 保存网约车单次运营方法
     * @param: [datastr]
     * @return: void
     * @author: 徐明志
     * @throws
     */

    @Override
    public void saveSingleOperation(List<SingleOperation> singleOperationList) {
        try {
            //处理UUID 格式为 时间戳_订单号
            for (SingleOperation SingleOperation:singleOperationList) {
                SingleOperation.setUuid(CommonUtils.getHbaseUuidSingle(SingleOperation.getOrderNo(),SingleOperation.getOffTime()));
            }

            redisUtil.setRedisCount(JtwGPSConstant.REDIS_KEY_HBASE_WYC_SINGLE_COUNT_PREFIX);
            int count =  hbaseService.putListData(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,singleOperationList,"data",SingleOperation.class,"uuid");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
