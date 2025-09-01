package com.blog.BloggingProject.Business.Abstract;

import com.blog.BloggingProject.Business.Request.PostRequest.PostWithUserCreateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.EmailAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.PostDto.PostListDto;
import com.blog.BloggingProject.Business.Request.PostRequest.PostCreateRequest;
import com.blog.BloggingProject.Business.Request.PostRequest.PostUpdateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;

import java.util.List;

public interface PostService {
    DataResult<List<PostListDto>> getAll() throws NoDataFoundException;

    Result createPost(PostCreateRequest request) throws CategoryNotFoundException, UserNotFoundException;

    Result createPostWithUser(PostWithUserCreateRequest request) throws CategoryNotFoundException, EmailAlreadyExistException;

    Result updatePost(int postId, PostUpdateRequest request)
            throws PostNotFoundException, CategoryNotFoundException;

    Result deletePost(int postId) throws PostNotFoundException;

    void checkIsExistsByPostId(int postId) throws PostNotFoundException;

    void checkIsExistsByCategoryId(int categoryId) throws CategoryNotFoundException;

    void checkIfListEmpty(List<?> list) throws NoDataFoundException;

    void checkIsNotExistByUserEmail(String mail) throws EmailAlreadyExistException;
}
