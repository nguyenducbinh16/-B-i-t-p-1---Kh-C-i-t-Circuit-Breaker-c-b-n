package com.medical.appointment.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ApiResponseError {
    private int status;
    private String message;
    private String error;
    private String timestamp;

    // Constructors
    public ApiResponseError() {}

    public ApiResponseError(int status, String message, String error) {
        this.status = status;
        this.message = message;
        this.error = error;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public ApiResponseError(int status, String message, String error, String timestamp) {
        this.status = status;
        this.message = message;
        this.error = error;
        this.timestamp = timestamp;
    }

    // Builder Pattern
    public static ApiResponseErrorBuilder builder() {
        return new ApiResponseErrorBuilder();
    }

    // GETTERS và SETTERS
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    // Builder Class
    public static class ApiResponseErrorBuilder {
        private int status;
        private String message;
        private String error;
        private String timestamp;

        public ApiResponseErrorBuilder status(int status) {
            this.status = status;
            return this;
        }

        public ApiResponseErrorBuilder message(String message) {
            this.message = message;
            return this;
        }

        public ApiResponseErrorBuilder error(String error) {
            this.error = error;
            return this;
        }

        public ApiResponseErrorBuilder timestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public ApiResponseErrorBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            return this;
        }

        public ApiResponseError build() {
            if (timestamp == null) {
                timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
            return new ApiResponseError(status, message, error, timestamp);
        }
    }
}