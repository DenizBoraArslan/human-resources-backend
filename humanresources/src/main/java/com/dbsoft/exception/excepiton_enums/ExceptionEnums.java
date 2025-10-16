package com.dbsoft.exception.excepiton_enums;

import lombok.Getter;

@Getter
public enum ExceptionEnums {

    NO_RECORD_EXIST("",""),
    USERNAME_ALREADY_EXIST("409","username already exists"),
    USER_NOT_FOUND("404","user not found"),
    EMPLOYEE_NOT_FOUND("404","employee not found"),
    USER_ALREADY_EXISTS("409","user already exists"),
    INVALID_USERNAME_OR_PASSWORD("","invalid username or password");

    private String code;
    private String messageType;

    ExceptionEnums(String code,String messageType){
        this.code=code;
        this.messageType=messageType;
    }

}
