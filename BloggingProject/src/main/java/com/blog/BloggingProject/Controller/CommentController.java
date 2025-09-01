package com.blog.BloggingProject.Controller;

import com.blog.BloggingProject.Business.Abstract.CommentService;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.CommentDto.CommentListDto;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentCreateRequest;
import com.blog.BloggingProject.Business.Request.CommentRequest.CommentUpdateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CommentExceptions.CommentNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    @Autowired
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/getall")
    public DataResult<List<CommentListDto>> getAll() throws NoDataFoundException {
        return commentService.getAll();
    }

    @PostMapping("/add")
    public Result create(@Valid @RequestBody CommentCreateRequest request)
            throws PostNotFoundException, UserNotFoundException {
        return commentService.createComment(request);
    }

    @PutMapping("/update/{commentId}")
    public Result update(@PathVariable("commentId") int commentId,
                         @Valid @RequestBody CommentUpdateRequest request)
            throws CommentNotFoundException, PostNotFoundException {
        return commentService.updateComment(commentId, request);
    }

    @DeleteMapping("/delete/{commentId}")
    public Result delete(@PathVariable("commentId") int commentId)
            throws CommentNotFoundException {
        return commentService.deleteComment(commentId);
    }
}
