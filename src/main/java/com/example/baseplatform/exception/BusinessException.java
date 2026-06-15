/** 2.0 */
package com.example.baseplatform.exception;

/**
 * 业务异常，用于可预期的业务失败场景。
 */
public class BusinessException extends RuntimeException {

    /**
     * 构造业务异常。
     *
     * @param message 错误信息
     */
    public BusinessException(String message) {
        super(message);
    }
}
