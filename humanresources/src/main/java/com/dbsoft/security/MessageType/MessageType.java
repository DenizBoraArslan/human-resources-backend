package com.dbsoft.security.MessageType;

import lombok.Getter;

@Getter
public enum MessageType {

    NO_RECORD_EXIST("404", "No record found ");

    private String code;
    private String message;

    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }


}
