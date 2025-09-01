package com.blog.BloggingProject.Controller;

import com.blog.BloggingProject.Business.Abstract.PostService;
import com.blog.BloggingProject.Business.Request.PostRequest.PostWithUserCreateRequest;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.EmailAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Business.Dtos.PostDto.PostListDto;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;
import com.blog.BloggingProject.Business.Request.PostRequest.PostCreateRequest;
import com.blog.BloggingProject.Business.Request.PostRequest.PostUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/getall")
    public DataResult<List<PostListDto>> getAll() throws NoDataFoundException {
        return postService.getAll();
    }

    @PostMapping("/add")
    public Result create(@Valid @RequestBody PostCreateRequest request)
            throws CategoryNotFoundException, UserNotFoundException {
        return postService.createPost(request);
    }

    @PostMapping("/addWithUser")
    public Result createWithUser(@Valid @RequestBody PostWithUserCreateRequest request) throws CategoryNotFoundException, EmailAlreadyExistException {
        return postService.createPostWithUser(request);
    }


    @PutMapping("/update/{postId}")
    public Result update(@PathVariable("postId") int postId,
                         @Valid @RequestBody PostUpdateRequest request)
            throws PostNotFoundException, CategoryNotFoundException {
        return postService.updatePost(postId, request);
    }

    @DeleteMapping("/delete/{postId}")
    public Result delete(@PathVariable("postId") int postId)
            throws PostNotFoundException {
        return postService.deletePost(postId);
    }
}
