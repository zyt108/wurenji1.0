/** 2.0 */
package com.example.baseplatform.common;

/**
 * 统一 API 响应包装。
 *
 * @param <T> 响应数据类型
 */
public class ApiResponse<T> {

    private final boolean success;
    private final String message;
    private final T data;

    /**
     * 构造响应对象。
     *
     * @param success 是否成功
     * @param message 消息
     * @param data    数据
     */
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    /**
     * 创建成功响应。
     *
     * @param data 数据
     * @param <T>  数据类型
     * @return 成功响应
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, "OK", data);
    }

    /**
     * 创建失败响应。
     *
     * @param message 错误信息
     * @param <T>     数据类型
     * @return 失败响应
     */
    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, message, null);
    }

    /**
     * 是否成功。
     *
     * @return 是否成功
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * 获取消息。
     *
     * @return 消息
     */
    public String getMessage() {
        return message;
    }

    /**
     * 获取数据。
     *
     * @return 数据
     */
    public T getData() {
        return data;
    }
}
