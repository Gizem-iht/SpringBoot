package com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class PostNotFoundException extends BusinessException {
    public PostNotFoundException(String message) {

        super(message);
    }
}
