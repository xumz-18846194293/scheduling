package com.bdsoft.mq.service;

/**
 * 描述：ActiveMQ 消息发送接口
 * @author 徐明志
 * @version 1.0
 * @date 2022年5月10日
 */
public interface MessageProducer {
    //发送Topic消息
    public void sendTopic(String msg);

    //发送Queue消息
    public void sendQueue(String msg);

    //省际客运的违法识别模型发送Queue消息
    public void sendGPSIllegalPassengerTransportationQueue(String msg);


}
