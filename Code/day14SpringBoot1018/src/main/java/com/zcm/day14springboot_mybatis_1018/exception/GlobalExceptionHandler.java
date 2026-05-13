package com.zcm.day14springboot_mybatis_1018.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Created with IntelliJ IDEA.
 *
 * @author： ZhangChenMing
 * @date： 周六 2025-10-18
 * @description：
 * @modifiedBy：
 * @version:
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    // 处理 IllegalArgumentException（枚举转换失败时抛出）
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleEnumConversionError(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body("性别值无效");
    }
}
