package com.dbsoft.exception_handler;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiError<T> {

    private Integer status;  // HTTP status kodu
    private T message;  // Hata mesajı veya detayları
    private LocalDateTime timestamp;// Hatanın oluştuğu an
    private String path;  // İstek yapılan endpoint

}
