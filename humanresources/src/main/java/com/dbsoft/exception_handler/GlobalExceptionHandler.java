package com.dbsoft.exception_handler;


import com.dbsoft.exception.BaseException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiError<?>> handlerBaseException(BaseException baseException, HttpServletRequest httpServletRequest){

        return ResponseEntity.status(baseException.getHttpStatus()).body(createApiError(baseException.getMessage(),httpServletRequest));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError<Map<String, List<String>>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest httpServletRequest){

        Map<String,List<String>> map = new HashMap<>();

        for (ObjectError error : ex.getBindingResult().getAllErrors()) {

            String fieldName = ((FieldError)error).getField();

            if(map.containsKey(fieldName)){
                map.put(fieldName,addValue(map.get(fieldName),error.getDefaultMessage()));
            }else{
                map.put(fieldName,addValue(new ArrayList<>(),error.getDefaultMessage()));
            }
        }
        return ResponseEntity.badRequest().body(createApiError(map,httpServletRequest));
    }
    private List<String> addValue(List<String> list,String value){
        list.add(value);
        return list;
    }

    public<E> ApiError<E> createApiError(E message,HttpServletRequest httpServletRequest){

        LocalDateTime now = LocalDateTime.now();

        ApiError<E> apiError = new ApiError<>();
        apiError.setMessage(message);
        apiError.setTimestamp(now);
        apiError.setPath(httpServletRequest.getRequestURL().toString());
        apiError.setStatus(HttpStatus.BAD_REQUEST.value());

        return apiError;
    }

}







