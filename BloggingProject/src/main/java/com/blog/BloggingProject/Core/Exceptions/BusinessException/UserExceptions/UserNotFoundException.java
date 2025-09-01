package com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class UserNotFoundException extends BusinessException {
    public UserNotFoundException(String message) {

        super(message);
    }
}
