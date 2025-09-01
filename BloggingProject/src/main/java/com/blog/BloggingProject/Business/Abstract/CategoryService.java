package com.blog.BloggingProject.Business.Abstract;

import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.CategoryDto.CategoryListDto;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryCreateRequest;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryUpdateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;

import java.util.List;

public interface CategoryService {
    DataResult<List<CategoryListDto>> getAll() throws NoDataFoundException;

    Result createCategory(CategoryCreateRequest createRequest) throws CategoryAlreadyExistException;

    Result updateCategory(CategoryUpdateRequest updateRequest)
            throws CategoryNotFoundException, CategoryAlreadyExistException;

    Result deleteCategory(int categoryId) throws CategoryNotFoundException;

    void checkIsExistsByCategoryId(int categoryId) throws CategoryNotFoundException;

    void checkIfListEmpty(List<?> list) throws NoDataFoundException;

    void checkIsNotExistByCategoryName(String name) throws CategoryAlreadyExistException;
}
