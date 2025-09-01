package com.blog.BloggingProject.Core.Exceptions.BusinessException;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class NoDataFoundException extends BusinessException {
    public NoDataFoundException(String message) {
        super(message);
    }
}
