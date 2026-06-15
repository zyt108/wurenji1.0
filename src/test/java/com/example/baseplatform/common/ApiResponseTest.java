/** 2.0 */
package com.example.baseplatform.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApiResponseTest {

    @Test
    void should_build_ok_response() {
        ApiResponse<String> response = ApiResponse.ok("data");

        assertTrue(response.isSuccess());
        assertEquals("OK", response.getMessage());
        assertEquals("data", response.getData());
    }

    @Test
    void should_build_fail_response() {
        ApiResponse<String> response = ApiResponse.fail("error");

        assertFalse(response.isSuccess());
        assertEquals("error", response.getMessage());
    }
}
