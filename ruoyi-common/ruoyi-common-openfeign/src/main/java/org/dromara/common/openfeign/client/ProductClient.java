package org.dromara.common.openfeign.client;

import org.dromara.common.core.domain.R;
import org.dromara.common.openfeign.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 系统服务 Feign 客户端
 *
 * @author ruoyi
 */
@FeignClient(
        name = "ruoyi-product",
        configuration = FeignClientConfig.class,
        fallbackFactory = ProductClientFallbackFactory.class
)
public interface ProductClient {
    @GetMapping("/brand/all")
    String getAllBrands();
}
