package com.dbsoft.exception;

import org.springframework.http.HttpStatus;

public class BaseException extends RuntimeException {

    private final ErrorMessage errorMessage;
    private final HttpStatus httpStatus;

    public BaseException(ErrorMessage errorMessage, HttpStatus httpStatus) {
        super(errorMessage.prepareErrorMessage());
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }

    public ErrorMessage getErrorMessage() {
        return errorMessage;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
