package org.dromara.common.openfeign.client;

import lombok.Data;
import org.dromara.common.core.domain.R;
import org.springframework.cloud.openfeign.FallbackFactory;

@Data
public class ProductClientFallbackFactory implements FallbackFactory<ProductClient> {
    @Override
    public ProductClient create(Throwable throwable) {
        return new ProductClient() {
            @Override
            public String getAllBrands() {
                return null;
            }
        };
    }
}
