/** 2.0 */
package com.example.baseplatform.interceptor;

import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class RequestLogInterceptorTest {

    @Test
    void should_complete_request_logging() throws Exception {
        RequestLogInterceptor interceptor = new RequestLogInterceptor();
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/drones");
        MockHttpServletResponse response = new MockHttpServletResponse();

        assertTrue(interceptor.preHandle(request, response, new Object()));
        interceptor.afterCompletion(request, response, new Object(), null);
    }
}
