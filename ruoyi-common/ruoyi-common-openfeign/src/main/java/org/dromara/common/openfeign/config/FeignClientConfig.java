package org.dromara.common.openfeign.config;

import feign.Logger;
import feign.Request;
import feign.Retryer;
import org.springframework.context.annotation.Bean;

/**
 * Feign 配置类
 *
 * @author ruoyi
 */
public class FeignClientConfig {

    /**
     * Feign 日志级别
     */
    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    /**
     * Feign 重试配置
     */
    @Bean
    public Retryer feignRetryer() {
        // 重试间隔 100ms，最大重试间隔 1000ms，最大重试次数 3 次
        return new Retryer.Default(100, 1000, 3);
    }

    /**
     * Feign 请求配置
     */
    @Bean
    public Request.Options requestOptions() {
        // 连接超时 10 秒，读取超时 10 秒
        return new Request.Options(10000, 10000);
    }
}
