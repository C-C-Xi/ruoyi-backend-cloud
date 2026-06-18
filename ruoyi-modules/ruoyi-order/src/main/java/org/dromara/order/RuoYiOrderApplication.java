package org.dromara.order;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 系统模块
 *
 * @author ruoyi
 */
@EnableFeignClients(basePackages = "org.dromara.common.openfeign.client")
@EnableDubbo
@SpringBootApplication
public class RuoYiOrderApplication {
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(RuoYiOrderApplication.class);
        application.setApplicationStartup(new BufferingApplicationStartup(2048));
        application.run(args);
        System.out.println("(♥◠‿◠)ﾉﾞ  订单模块启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }
}
