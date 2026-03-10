package com.bdsoft.onlineCarHailingGPS.service;


import com.bdsoft.onlineCarHailingGPS.entity.SingleOperation;

import java.util.List;

/**
 *  网约车单次运营 服务类
 *
 * @author 徐明志
 * @since 2022-03-10
 */
public interface SingleOperationService {
    public void saveSingleOperation(List<SingleOperation> singleOperationList);
}
