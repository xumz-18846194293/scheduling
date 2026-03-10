package com.bdsoft.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.servlet.config.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 【描 述】：拦截器配置
 * 【环 境】：J2SE 1.8
 * 【详 细】：
 *
 */
@Configuration
public class InterceptorConfig extends WebMvcConfigurationSupport {

    /**
     * 配置拦截器例外
     *
     * @param registry 拦截配置
     */
    @Override
    protected void addInterceptors(InterceptorRegistry registry) {
        super.addInterceptors(registry);
    }

    /**
     * 配置加载资源
     *
     * @param registry 资源处理配置
     */
    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**").addResourceLocations("/static");
        super.addResourceHandlers(registry);
    }

    /**
     * 访问系统不添加方法名时，自动跳转页面设置
     *
     * @param registry 视图控制器配置
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("core/index");
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
        super.addViewControllers(registry);
    }


    /**
     * 处理controller直接返回string会乱码的问题
     */
    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(new StringHttpMessageConverter(StandardCharsets.UTF_8));
        addDefaultHttpMessageConverters(converters);
    }

}
