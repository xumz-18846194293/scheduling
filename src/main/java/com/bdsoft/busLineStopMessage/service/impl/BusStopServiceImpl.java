package com.bdsoft.busLineStopMessage.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bdsoft.busLineStopMessage.entity.BusLineStopMessage;
import com.bdsoft.busLineStopMessage.mapper.BusStopMapper;
import com.bdsoft.busLineStopMessage.service.BusStopService;
import org.springframework.stereotype.Service;

/**
 * @program: scheduling
 * @description: 公交站点信息获取
 * @author: gyq
 * @create: 2022-03-23 15:37
 **/
@Service
public class BusStopServiceImpl extends ServiceImpl<BusStopMapper, BusLineStopMessage> implements BusStopService {
}
