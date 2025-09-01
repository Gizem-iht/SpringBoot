package com.blog.BloggingProject.Business.Concrete;

import com.blog.BloggingProject.Business.Abstract.PostService;
import com.blog.BloggingProject.Business.Messages.BussinessMesages;
import com.blog.BloggingProject.Business.Request.PostRequest.PostWithUserCreateRequest;
import com.blog.BloggingProject.Core.Exception.BusinessException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.CategoryExceptions.CategoryNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.PostExceptions.PostNotFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.EmailAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Core.Mapping.ModelMapperService.ModelMapperService;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Core.Utilities.SuccessDataResult;
import com.blog.BloggingProject.Core.Utilities.SuccessResult;
import com.blog.BloggingProject.Business.Dtos.PostDto.PostListDto;
import com.blog.BloggingProject.Business.Request.PostRequest.PostCreateRequest;
import com.blog.BloggingProject.Business.Request.PostRequest.PostUpdateRequest;
import com.blog.BloggingProject.Entities.Concretes.Category;
import com.blog.BloggingProject.Entities.Concretes.Post;
import com.blog.BloggingProject.Entities.Concretes.User;
import com.blog.BloggingProject.Repositories.CategoryRepository;
import com.blog.BloggingProject.Repositories.PostRepository;
import com.blog.BloggingProject.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostManager implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final ModelMapperService modelMapperService;

    @Autowired
    public PostManager(PostRepository postRepository,
                       CategoryRepository categoryRepository,
                       UserRepository userRepository,
                       ModelMapperService modelMapperService) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.modelMapperService = modelMapperService;
    }

    @Override
    public DataResult<List<PostListDto>> getAll() throws NoDataFoundException {
        List<PostListDto> dtoList = postRepository.findAll()
                .stream()
                .map(p -> modelMapperService.forDto().map(p, PostListDto.class))
                .collect(Collectors.toList());
        checkIfListEmpty(dtoList);
        return new SuccessDataResult<>(dtoList, BussinessMesages.GlobalMessages.DATA_LISTED_SUCCESSFULLY);
    }

    @Override
    public Result createPost(PostCreateRequest req) throws CategoryNotFoundException, UserNotFoundException {

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(
                        "Category not found with ID: " + req.getCategoryId()));


        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new UserNotFoundException(
                        "User not found with ID: " + req.getUserId()));


        Post post = modelMapperService.forRequest().map(req, Post.class);
        post.setCategory(category);
        post.setUser(user);
        post.setUploadDate(LocalDate.now());

        postRepository.save(post);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_CREATE_SUCCESSFULLY);

    }
    @Override
    public Result createPostWithUser(PostWithUserCreateRequest request) throws CategoryNotFoundException, EmailAlreadyExistException {

        System.out.println("metoda girdi");
        deneme(request);
        System.out.println("metodu tamamladi cikiyor");
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_CREATE_WITH);
    }

    @Transactional(rollbackFor = BusinessException.class)
    public void deneme(PostWithUserCreateRequest request) throws CategoryNotFoundException, EmailAlreadyExistException {

        int categoryId = request.getPost().getCategoryId();
        checkIsExistsByCategoryId(categoryId);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(BussinessMesages.CategoryMessages.CATEGORY_NOT_FOUND_WITH_ID + ":" + categoryId));

        checkIsNotExistByUserEmail(request.getUser().getMail());

        User newUser = modelMapperService.forRequest().map(request.getUser(), User.class);
        User user = userRepository.save(newUser);

        Post post = modelMapperService.forRequest().map(request.getPost(), Post.class);
        /*Post post1 = new Post();
        post1.setUser(user);
        post1.setText("metin");
        post1.setImage("image");
        post1.setTitle("baslik");
        post1.setCategory(category);
        post1.setUploadDate(LocalDate.now());*/
        post.setCategory(category);
        post.setUser(user);
        post.setUploadDate(LocalDate.now());

        postRepository.save(post);
    }


    @Override
    public Result updatePost(int postId, PostUpdateRequest req)
            throws PostNotFoundException, CategoryNotFoundException {

        Post existing = postRepository.findById(postId)
                .orElseThrow(() -> new PostNotFoundException(
                        "Post not found with ID: " + postId));

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(
                        "Category not found with ID: " + req.getCategoryId()));


        modelMapperService.forRequest().map(req, existing);

        existing.setPostId(postId);

        existing.setCategory(category);
        existing.setUploadDate(LocalDate.now());

        postRepository.save(existing);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_UPDATED_SUCCESSFULLY + postId);

    }

    @Override
    public Result deletePost(int postId) throws PostNotFoundException {
        checkIsExistsByPostId(postId);
        postRepository.deleteById(postId);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_DELETED_SUCCESSFULLY + postId);

    }

    @Override
    public void checkIsExistsByPostId(int postId) throws PostNotFoundException {
        if (!postRepository.existsById(postId)) {
            throw new PostNotFoundException(BussinessMesages.PostMessages.POST_NOT_FOUND_WITH_ID + postId);

        }
    }

    @Override
    public void checkIsExistsByCategoryId(int categoryId) throws CategoryNotFoundException {
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(BussinessMesages.CategoryMessages.CATEGORY_NOT_FOUND_WITH_ID + categoryId);

        }
    }

    @Override
    public void checkIfListEmpty(List<?> list) throws NoDataFoundException {
        if (list == null || list.isEmpty()) {
            throw new NoDataFoundException(BussinessMesages.GlobalMessages.NO_DATA_FOUND_IN_THE_SYSTEM);
        }
    }
    @Override
    public void checkIsNotExistByUserEmail(String mail) throws EmailAlreadyExistException {
        if (userRepository.existsByMail(mail)) {
            throw new EmailAlreadyExistException(BussinessMesages.UserMessages.EMAIL_ALREADY_EXIST + mail);
        }
    }
}
