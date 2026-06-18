package org.dromara.common.openfeign.config;

import feign.Logger;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenFeign 自动配置
 *
 * @author ruoyi
 */
@Configuration
@EnableFeignClients(basePackages = "org.dromara.common.openfeign.client")
public class FeignAutoConfig {
}
