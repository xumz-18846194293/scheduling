package com.bdsoft.hbase.config;

import com.bdsoft.hbase.service.HBaseService;
import com.bdsoft.hbase.factory.HBaseConfigFactory;
import org.springframework.context.annotation.Bean;

/**
 * JThink@JThink
 *
 * @author JThink
 * @version 0.0.1
 * desc： hbase auto configuration
 * date： 2016-11-16 11:11:27
 */
@org.springframework.context.annotation.Configuration
public class HbaseAutoConfiguration {
    @Bean
    public HBaseService getHbaseService() {
//        HBaseConfigFactory.getHBaseConfiguration()
        return new HBaseService(null);
    }

}
