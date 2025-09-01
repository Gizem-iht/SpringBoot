package com.blog.BloggingProject.Business.Concrete;

import com.blog.BloggingProject.Business.Abstract.CommentService;
import com.blog.BloggingProject.Business.Messages.BussinessMesages;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Mapping.ModelMapperService.ModelMapperService;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Core.Utilities.SuccessDataResult;
import com.blog.BloggingProject.Core.Utilities.SuccessResult;
import com.blog.BloggingProject.Business.Dtos.CommentDto.CommentListDto;
import com.blog.BloggingProject.Entities.Concretes.Comment;
import com.blog.BloggingProject.Entities.Concretes.Post;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CommentExceptions.CommentNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;
import com.blog.BloggingProject.Repositories.CommentRepository;
import com.blog.BloggingProject.Repositories.PostRepository;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentCreateRequest;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentManager implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final ModelMapperService modelMapperService;

    @Autowired
    public CommentManager(CommentRepository commentRepository,
                          PostRepository postRepository,
                          ModelMapperService modelMapperService) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.modelMapperService = modelMapperService;
    }

    @Override
    public DataResult<List<CommentListDto>> getAll() throws NoDataFoundException {
        List<CommentListDto> dtoList = commentRepository.findAll()
                .stream()
                .map(c -> modelMapperService.forDto().map(c, CommentListDto.class))
                .collect(Collectors.toList());

        checkIfListEmpty(dtoList);
        return new SuccessDataResult<>(dtoList, BussinessMesages.GlobalMessages.DATA_LISTED_SUCCESSFULLY);
    }

    @Override
    public Result createComment(CommentCreateRequest commentRequest)
            throws PostNotFoundException, UserNotFoundException {

        checkIsExistsByPost(commentRequest.getPostId());

        Post post = postRepository.findById(commentRequest.getPostId())
                .orElseThrow(() -> new PostNotFoundException(
                        "Post not found with ID: " + commentRequest.getPostId()));

        Comment comment = modelMapperService.forRequest().map(commentRequest, Comment.class);
        comment.setPost(post);

        commentRepository.save(comment);

        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_CREATE_SUCCESSFULLY);
    }
    @Override
    public Result updateComment(int commentId, CommentUpdateRequest request) throws CommentNotFoundException {
        Comment existing = commentRepository.findById(commentId)
                .orElseThrow(() -> new CommentNotFoundException(
                        BussinessMesages.CommentMessages.COMMENT_NOT_FOUND_WITH_ID + commentId
                ));

        modelMapperService.forRequest().map(request, existing);

        commentRepository.save(existing);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_UPDATED_SUCCESSFULLY + commentId);
    }

    @Override
    public Result deleteComment(int commentId) throws CommentNotFoundException {
        checkIsExistsByCommentId(commentId);
        commentRepository.deleteById(commentId);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_DELETED_SUCCESSFULLY + commentId);
    }

    @Override
    public void checkIsExistsByCommentId(int commentId) throws CommentNotFoundException {
        if (!commentRepository.existsById(commentId)) {
            throw new CommentNotFoundException(
                    BussinessMesages.CommentMessages.COMMENT_NOT_FOUND_WITH_ID + commentId
            );
        }
    }

    @Override
    public void checkIsExistsByPost(int postId) throws PostNotFoundException {
        if (!postRepository.existsById(postId)) {
            throw new PostNotFoundException(
                    BussinessMesages.PostMessages.POST_NOT_FOUND_WITH_ID + postId
            );
        }
    }

    @Override
    public void checkIfListEmpty(List<?> list) throws NoDataFoundException {
        if (list == null || list.isEmpty()) {
            throw new NoDataFoundException(BussinessMesages.GlobalMessages.NO_DATA_FOUND_IN_THE_SYSTEM);
        }
    }
}
