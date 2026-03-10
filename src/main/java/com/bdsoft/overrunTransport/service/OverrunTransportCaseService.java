package com.bdsoft.overrunTransport.service;

import com.bdsoft.overrunTransport.entity.OverrunTransportCase;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 超限运输数据 服务类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-12
 */
public interface OverrunTransportCaseService extends IService<OverrunTransportCase> {

    //超限运输接收
    int setOverrunTransportCase(String json) throws Exception;
}
