package com.olimpica.benefits.response;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {
    String timestamp;
    String message;
    String errorCode;
    List<FieldErrorResponse> fieldErrors;

    public ErrorResponse(String message, String errorCode, List<FieldErrorResponse> fieldErrors) {
        this.timestamp = LocalDateTime.now().toString();
        this.message = message;
        this.errorCode = errorCode;
        this.fieldErrors = fieldErrors;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public List<FieldErrorResponse> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(List<FieldErrorResponse> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }

}
