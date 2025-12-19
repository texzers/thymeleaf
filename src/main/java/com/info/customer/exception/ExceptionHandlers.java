package com.info.customer.exception;

import com.info.customer.pojo.Error;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlers {

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<?> usrAlreadyExist(UserAlreadyExist userAlreadyExist){
        Error error = new Error(501, userAlreadyExist.getMessage());
        return ResponseEntity.status(501).body(error);
    }

}
