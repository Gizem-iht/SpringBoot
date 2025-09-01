package com.blog.BloggingProject.Business.Concrete;

import com.blog.BloggingProject.Business.Abstract.CategoryService;
import com.blog.BloggingProject.Business.Messages.BussinessMesages;
import com.blog.BloggingProject.Core.Mapping.ModelMapperService.ModelMapperService;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Core.Utilities.SuccessDataResult;
import com.blog.BloggingProject.Core.Utilities.SuccessResult;
import com.blog.BloggingProject.Business.Dtos.CategoryDto.CategoryListDto;
import com.blog.BloggingProject.Entities.Concretes.Category;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Repositories.CategoryRepository;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryCreateRequest;
import com.blog.BloggingProject.Business.Request.CategoryRequest.CategoryUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryManager implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapperService modelMapperService;

    @Autowired
    public CategoryManager(CategoryRepository categoryRepository, ModelMapperService modelMapperService) {
        this.categoryRepository = categoryRepository;
        this.modelMapperService = modelMapperService;
    }

    @Override
    public DataResult<List<CategoryListDto>> getAll() throws NoDataFoundException {
        List<CategoryListDto> dtoList = categoryRepository.findAll()
                .stream()
                .map(c -> modelMapperService.forDto().map(c, CategoryListDto.class))
                .collect(Collectors.toList());

        checkIfListEmpty(dtoList);
        return new SuccessDataResult<>(dtoList, BussinessMesages.GlobalMessages.DATA_LISTED_SUCCESSFULLY);
    }

    @Override
    public Result createCategory(CategoryCreateRequest createRequest) throws CategoryAlreadyExistException {
        checkIsNotExistByCategoryName(createRequest.getName());

        Category category = modelMapperService.forRequest().map(createRequest, Category.class);
        categoryRepository.save(category);

        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_CREATE_SUCCESSFULLY);
    }

    @Override
    public Result updateCategory(CategoryUpdateRequest updateRequest)
            throws CategoryNotFoundException, CategoryAlreadyExistException {

        int categoryId = updateRequest.getCategoryId();

        checkIsExistsByCategoryId(categoryId);
        checkIsNotExistByCategoryName(updateRequest.getName());

        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(
                        BussinessMesages.CategoryMessages.CATEGORY_NOT_FOUND_WITH_ID + categoryId
                ));

        // request -> existing map
        modelMapperService.forRequest().map(updateRequest, existing);
        // ID’nin sabit kalmasını garanti et (bazı mapper ayarlarında gerekebilir)
        existing.setCategoryId(categoryId);

        categoryRepository.save(existing);

        return new SuccessResult(
                BussinessMesages.GlobalMessages.DATA_UPDATED_SUCCESSFULLY + " : ID " + categoryId
        );
    }

    @Override
    public Result deleteCategory(int categoryId) throws CategoryNotFoundException {
        checkIsExistsByCategoryId(categoryId);
        categoryRepository.deleteById(categoryId);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_DELETED_SUCCESSFULLY + " : ID: " + categoryId);
    }

    @Override
    public void checkIsExistsByCategoryId(int categoryId) throws CategoryNotFoundException {
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(
                    BussinessMesages.CategoryMessages.CATEGORY_NOT_FOUND_WITH_ID + categoryId
            );
        }
    }

    @Override
    public void checkIfListEmpty(List<?> list) throws NoDataFoundException {
        if (list == null || list.isEmpty()) {
            throw new NoDataFoundException(BussinessMesages.GlobalMessages.NO_DATA_FOUND_IN_THE_SYSTEM);
        }
    }

    @Override
    public void checkIsNotExistByCategoryName(String name) throws CategoryAlreadyExistException {
        if (categoryRepository.existsByName(name)) {
            throw new CategoryAlreadyExistException(
                    BussinessMesages.CategoryMessages.CATEGORY_ALREADY_EXIST_WITH_NAME + ":" + name
            );
        }
    }
}
