package com.blog.BloggingProject.Business.Concrete;

import com.blog.BloggingProject.Business.Abstract.UserService;
import com.blog.BloggingProject.Business.Messages.BussinessMesages;
import com.blog.BloggingProject.Core.Mapping.ModelMapperService.ModelMapperService;
import com.blog.BloggingProject.Core.Utilities.DataResult;
import com.blog.BloggingProject.Core.Utilities.Result;
import com.blog.BloggingProject.Core.Utilities.SuccessDataResult;
import com.blog.BloggingProject.Core.Utilities.SuccessResult;
import com.blog.BloggingProject.Business.Dtos.UserDto.UserListDto;
import com.blog.BloggingProject.Entities.Concretes.User;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.NoDataFoundException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.EmailAlreadyExistException;
import com.blog.BloggingProject.Core.Exceptions.BusinessException.UserExceptions.UserNotFoundException;
import com.blog.BloggingProject.Repositories.UserRepository;
import com.blog.BloggingProject.Business.Request.UserRequest.UserCreateRequest;
import com.blog.BloggingProject.Business.Request.UserRequest.UserUpdateRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserManager implements UserService {

    private final UserRepository userRepository;
    private final ModelMapperService modelMapperService;

    @Autowired
    public UserManager(UserRepository userRepository, ModelMapperService modelMapperService) {
        this.userRepository = userRepository;
        this.modelMapperService = modelMapperService;
    }

    @Override
    public DataResult<List<UserListDto>> getAll() throws NoDataFoundException {
        List<UserListDto> dtoList = userRepository.findAll()
                .stream()
                .map(u -> modelMapperService.forDto().map(u, UserListDto.class))
                .collect(Collectors.toList());

        checkIfListEmpty(dtoList);
        return new SuccessDataResult<>(dtoList, BussinessMesages.GlobalMessages.DATA_LISTED_SUCCESSFULLY);
    }

    @Override
    public Result createUser(UserCreateRequest req) throws EmailAlreadyExistException {
        checkIsNotExistByUserEmail(req.getMail());

        User user = modelMapperService.forRequest().map(req, User.class);
        userRepository.save(user);

        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_CREATE_SUCCESSFULLY);
    }

    @Override
    public Result updateUser(int userId, UserUpdateRequest req)
            throws UserNotFoundException, EmailAlreadyExistException {

        checkIsExistsByUserId(userId);
        checkIsNotExistByUserEmail(req.getMail());

        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        BussinessMesages.UserMessages.USER_NOT_FOUND_WITH_ID + userId
                ));

        // request -> existing map
        modelMapperService.forRequest().map(req, existing);

        userRepository.save(existing);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_UPDATED_SUCCESSFULLY + userId);
    }

    @Override
    public Result deleteUser(int userId) throws UserNotFoundException {
        checkIsExistsByUserId(userId);
        userRepository.deleteById(userId);
        return new SuccessResult(BussinessMesages.GlobalMessages.DATA_DELETED_SUCCESSFULLY + userId);
    }

    @Override
    public void checkIsExistsByUserId(int userId) throws UserNotFoundException {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(
                    BussinessMesages.UserMessages.USER_NOT_FOUND_WITH_ID + userId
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
    public void checkIsNotExistByUserEmail(String mail) throws EmailAlreadyExistException {
        if (userRepository.existsByMail(mail)) {
            throw new EmailAlreadyExistException(BussinessMesages.UserMessages.EMAIL_ALREADY_EXIST + mail);
        }
    }
}
