package com.blog.BloggingProject.Core.Exceptions.BusinessException.CommentExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class CommentNotFoundException extends BusinessException {
    public CommentNotFoundException(String message) {

        super(message);
    }
}