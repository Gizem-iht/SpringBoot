package com.blog.BloggingProject.Controller;

import com.blog.BloggingProject.Business.Abstract.CategoryService;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.CategoryDto.CategoryListDto;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryCreateRequest;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/getall")
    public DataResult<List<CategoryListDto>> getAll() throws NoDataFoundException {
        return categoryService.getAll();
    }

    @PostMapping("/add")
    public Result create(@Valid @RequestBody CategoryCreateRequest request)
            throws CategoryAlreadyExistException {
        return categoryService.createCategory(request);
    }

    @PutMapping("/update/{categoryId}")
    public Result update(@PathVariable("categoryId") int categoryId,
                         @Valid @RequestBody CategoryUpdateRequest request)
            throws CategoryNotFoundException, CategoryAlreadyExistException {
        request.setCategoryId(categoryId);
        return categoryService.updateCategory(request);
    }

    @DeleteMapping("/delete/{categoryId}")
    public Result delete(@PathVariable("categoryId") int categoryId)
            throws CategoryNotFoundException {
        return categoryService.deleteCategory(categoryId);
    }
}
