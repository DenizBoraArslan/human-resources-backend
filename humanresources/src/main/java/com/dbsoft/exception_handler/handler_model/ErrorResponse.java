package com.dbsoft.exception_handler.handler_model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse<E> {

    private String path;
    private int status;
    private LocalDateTime timestamp;
    private E message;

}
