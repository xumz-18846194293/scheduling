package com.bdsoft;


import cn.hutool.core.lang.Console;
import cn.hutool.cron.CronUtil;
import com.bdsoft.util.CommonUtils;
//import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@SpringBootApplication
@MapperScan({"com.bdsoft.**.mapper"})
@EnableTransactionManagement
//@EnableEncryptableProperties //开启加密注解
public class SchedulingApplication {

    public static void main(String[] args) {
        SpringApplication.run(SchedulingApplication.class, args);
    }

    /**
     * @description: 启动定时任务
     * @author 徐明志
     * @date 2023/9/5 11:02
     * @version 1.0
     */
    @Bean
    public void scheduledTaskInitiation(){
        CronUtil.setCronSetting(CommonUtils.getcronConfig());
        CronUtil.setMatchSecond(true);
        CronUtil.start();
        Console.log("！！！！！系统启动成功！！！！！！！");
    }

    /**
     * 配置视图层
     */
    @Bean
    public InternalResourceViewResolver setupViewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/page/");
        resolver.setSuffix(".jsp");
        return resolver;
    }
}
