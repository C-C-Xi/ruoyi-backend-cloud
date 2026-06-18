package org.dromara.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class FeignAuthInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate template) {
        // 1. 从当前请求上下文中获取 HttpServletRequest
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        System.out.println("attributes = " + attributes);
        // 2. 防御性判断，避免非 Web 环境（如定时任务）下抛出空指针异常
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            String token = request.getHeader("Authorization");
            String clientid = request.getHeader("clientid");
            String sameToken = request.getHeader("SA-SAME-TOKEN");

            // 3. 将 Token 透传到下游服务
            if (token != null) {
                template.header("Authorization", token);
            }
            if (clientid != null) {
                template.header("clientid", clientid    );
            }
            if (sameToken != null) {
                template.header("SA-SAME-TOKEN", sameToken);
            }
        }
    }
}