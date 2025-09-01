package com.blog.BloggingProject.Business.Abstract;

import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.CommentDto.CommentListDto;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentCreateRequest;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentUpdateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CommentExceptions.CommentNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;

import java.util.List;

public interface CommentService {
    DataResult<List<CommentListDto>> getAll() throws NoDataFoundException;

    Result createComment(CommentCreateRequest request) throws PostNotFoundException, UserNotFoundException;

    Result updateComment(int commentId, CommentUpdateRequest request) throws CommentNotFoundException;

    Result deleteComment(int commentId) throws CommentNotFoundException;

    void checkIsExistsByCommentId(int commentId) throws CommentNotFoundException;

    void checkIsExistsByPost(int postId) throws PostNotFoundException;

    void checkIfListEmpty(List<?> list) throws NoDataFoundException;
}
