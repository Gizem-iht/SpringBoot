package com.blog.BloggingProject.Core.Exceptions;


import com.blog.BloggingProject.Core.Utilities.ErrorDataResult;
import com.blog.BloggingProject.Core.Exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler  {

    @ExceptionHandler
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ErrorDataResult<Object> handleBusinessException(BusinessException businessException){

        ErrorDataResult<Object> error = new ErrorDataResult<>(businessException.getMessage(), businessException.getClass().getSimpleName()+".Error");

        return error;
    }


}

