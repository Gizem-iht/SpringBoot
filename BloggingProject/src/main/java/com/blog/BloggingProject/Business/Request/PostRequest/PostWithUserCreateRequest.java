package com.blog.BloggingProject.Business.Request.PostRequest;

import com.blog.BloggingProject.Business.Request.UserRequest.UserCreateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostWithUserCreateRequest {
    @NotNull
    @Valid
    private PostCreateRequestMain post;

    @Valid
    private UserCreateRequest user;




}
