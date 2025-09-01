package com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions;

import com.blog.BloggingProject.Core.Exception.BusinessException;

public class CategoryNotFoundException extends BusinessException {
    public CategoryNotFoundException(String message) {

        super(message);
    }
}
