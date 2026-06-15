/** 2.0 */
package com.example.baseplatform.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BusinessExceptionTest {

    @Test
    void should_store_message() {
        BusinessException ex = new BusinessException("业务失败");
        assertEquals("业务失败", ex.getMessage());
    }
}
