package com.bdsoft.mq.service.impl;

import com.bdsoft.mq.service.MessageProducer;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.jms.Queue;
import javax.jms.Topic;

/**
 * 描述：ActiveMQ 消息发送类
 * @author 徐明志
 * @version 1.0
 * @date 2022年5月10日
 */
@Service
public class MessageProducerImpl implements MessageProducer {


    @Resource
    private JmsMessagingTemplate jmsMessagingTemplate;//JMS模板

    @Resource
    private Topic topic;

    @Resource
    private Queue queue;

    @Resource
    private Queue IllegalPassengerTransportationQueue;

    /*
    * Topic 消息发送
    * */
    @Override
    public void sendTopic(String msg) {
        this.jmsMessagingTemplate.convertAndSend(this.topic,msg);
    }

    /*
     * Queue 消息发送
     * */
    @Override
    public void sendQueue(String msg) {
        this.jmsMessagingTemplate.convertAndSend(this.queue,msg);
    }

    @Override
    public void sendGPSIllegalPassengerTransportationQueue(String msg) {
        this.jmsMessagingTemplate.convertAndSend(this.IllegalPassengerTransportationQueue,msg);
    }

}
