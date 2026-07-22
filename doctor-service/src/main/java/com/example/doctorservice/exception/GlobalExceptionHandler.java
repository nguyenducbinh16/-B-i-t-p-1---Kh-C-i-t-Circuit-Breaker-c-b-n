package com.medical.appointment.exception;

import com.medical.appointment.dto.ApiResponseError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleGenericException(Exception ex) {
        logger.error("❌ Lỗi hệ thống: {}", ex.getMessage());

        // Kiểm tra nếu lỗi là từ Service Client
        if (ex.getMessage() != null &&
                (ex.getMessage().contains("Patient Service") ||
                        ex.getMessage().contains("Doctor Service") ||
                        ex.getMessage().contains("quá tải"))) {

            ApiResponseError errorResponse = ApiResponseError.builder()
                    .status(HttpStatus.SERVICE_UNAVAILABLE.value())
                    .message("Hệ thống đang quá tải, yêu cầu của bạn đã được ghi nhận " +
                            "nhưng chưa thể hoàn tất kiểm tra kho. Vui lòng quay lại sau 1 phút.")
                    .error("Service Unavailable")
                    .timestamp(java.time.LocalDateTime.now())
                    .build();

            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(errorResponse);
        }

        ApiResponseError errorResponse = ApiResponseError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Đã xảy ra lỗi hệ thống: " + ex.getMessage())
                .error("Internal Server Error")
                .timestamp(java.time.LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }
}