package com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class EmailAlreadyExistException extends BusinessException {
    public EmailAlreadyExistException(String message) {
        super(message);
    }
}
