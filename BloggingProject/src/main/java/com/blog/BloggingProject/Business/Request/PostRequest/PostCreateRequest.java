package com.blog.BloggingProject.Business.Request.PostRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostCreateRequest {

    private String title;
    private int categoryId;
    private int userId;
    private String text;
    private String image;
    private LocalDate uploadDate;
}
