package com.dbsoft.security;

import com.dbsoft.security.MessageType.MessageType;

public class ErrorMessage {

    private String ofStatic;

    private MessageType messageType;

    public ErrorMessage(MessageType messageType) {
        this.messageType = messageType;
    }

    public String prepareErrorMessage() {

        StringBuilder builder = new StringBuilder();
        builder.append(messageType.getMessage());
        if(this.ofStatic != null) {
            builder.append(" :"+ofStatic);
        }
        return builder.toString();
    }

}
