package org.dromara.starterTest;

import lombok.Data;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
//@EnableConfigurationProperties(MallProperties.class)
@ConditionalOnClass(LoadDataService.class)
public class MallStarterConfiguration {
    @Value("${mall.a}")
    private String data;
    @Value("${mall.h}")
    private String data2;
    @Bean
    @ConditionalOnMissingBean
    public LoadDataService loadDataService() {
        return new LoadDataService(data, data2);
    }
}
