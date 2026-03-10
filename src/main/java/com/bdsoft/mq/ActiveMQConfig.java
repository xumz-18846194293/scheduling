package com.bdsoft.mq;

import org.apache.activemq.command.ActiveMQQueue;
import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;

import javax.jms.Queue;
import javax.jms.Topic;

/**
 * 描述：ActiveMQ配置类
 * @author 徐明志
 * @version 1.0
 * @date 2022年5月10日
 */
@EnableJms
@Configuration
public class ActiveMQConfig {

    @Bean
    public Queue queue(){
        return new ActiveMQQueue("gps_queue_message");
    }

    /**
     * @description: 省际客运的违法识别模型发送Queue消息
     * @author 徐明志
     * @date 2023/9/1 9:13
     * @version 1.0
     */
    @Bean
    public Queue IllegalPassengerTransportationQueue(){
        return new ActiveMQQueue("gps_ipt_queue_message");
    }

    @Bean
    public  Topic topic(){
        return new ActiveMQTopic("gps_topic_message");
    }
}
