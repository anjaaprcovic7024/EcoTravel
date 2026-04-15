package org.example.adventures.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class FeignClientInterceptor implements RequestInterceptor {

    private static final String TRACE_ID_HEADER = "X-Trace-Id";
    private static final String API_KEY_HEADER = "X-API-KEY";
    private static final String USER_ROLE_HEADER = "X-User-Role";
    private static final String AUTH_USER_HEADER = "X-Authenticated-User";

    @Override
    public void apply(RequestTemplate template) {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            propagateHeader(template, request, TRACE_ID_HEADER);
            propagateHeader(template, request, API_KEY_HEADER);
            propagateHeader(template, request, USER_ROLE_HEADER);
            propagateHeader(template, request, AUTH_USER_HEADER);
        }
    }

    private void propagateHeader(RequestTemplate template, HttpServletRequest request, String headerName) {
        String value = request.getHeader(headerName);
        if (value != null) {
            template.header(headerName, value);
        }
    }
}