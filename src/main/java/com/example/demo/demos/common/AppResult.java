package com.example.demo.demos.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 应用结果
 *
 * @author 王成伟
 * Created on 2021/7/15.@date 2025/07/21
 */
@Data
public class AppResult<T> {
    private int code;
    private String msg;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private T data;// 数据
}
