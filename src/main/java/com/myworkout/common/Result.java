package com.myworkout.common;

import lombok.Data;

/**
 * 统一 API 响应包装类
 *
 * @param <T> 返回数据类型
 */
@Data
public class Result<T> {

    /** 状态码：200 成功，其他失败 */
    private Integer code;

    /** 提示信息 */
    private String message;

    /** 核心数据 */
    private T data;

    private Result() {}

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> fail(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    public static <T> Result<T> fail(String message) {
        return fail(500, message);
    }
}
