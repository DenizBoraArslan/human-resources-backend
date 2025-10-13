package com.dbsoft.exception;

import com.dbsoft.exception.excepiton_enums.ExceptionEnums;

public class ErrorMessage {

    private String ofStatic;

    private ExceptionEnums messageType;

   /* public ErrorMessage(String ofStatic, ExceptionEnums messageType) {
        this.ofStatic = ofStatic;
        this.messageType = messageType;
    }*/

    public ErrorMessage(ExceptionEnums messageType) {
        this.messageType = messageType;
    }

    public String prepareErrorMessage() {

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(messageType.getMessageType());

        if(this.ofStatic != null) {
            stringBuilder.append(" :"+ofStatic);
        }
        return stringBuilder.toString();

    }

}
