package com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class CategoryAlreadyExistException extends BusinessException {
    public CategoryAlreadyExistException(String message) {
        super(message);
    }
}
