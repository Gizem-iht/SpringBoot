package com.blog.BloggingProject.Business.Request.CategoryRequest;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryUpdateRequest {

    private int categoryId;
    @NotBlank(message="Name cannot be blank")
    private String name;
}
