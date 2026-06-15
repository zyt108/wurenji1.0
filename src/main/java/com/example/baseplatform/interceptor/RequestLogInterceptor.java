/** 2.0 */
package com.example.baseplatform.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 请求日志拦截器，打印 method、uri、耗时。
 */
public class RequestLogInterceptor implements HandlerInterceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(RequestLogInterceptor.class);
    private static final String START_TIME_ATTR = "requestStartTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute(START_TIME_ATTR, System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        Object startObj = request.getAttribute(START_TIME_ATTR);
        long cost = 0L;
        if (startObj instanceof Long) {
            cost = System.currentTimeMillis() - (Long) startObj;
        }
        LOGGER.info("request method={} uri={} cost={}ms", request.getMethod(), request.getRequestURI(), cost);
    }
}
