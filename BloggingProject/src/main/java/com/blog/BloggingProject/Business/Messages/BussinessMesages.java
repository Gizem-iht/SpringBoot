package com.blog.BloggingProject.Business.Messages;

public class BussinessMesages {

    public class GlobalMessages{

        public static final String DATA_LISTED_SUCCESSFULLY = "Data Listed Successfully";
        public static final String DATA_CREATE_SUCCESSFULLY = "Data Create Successfully";
        public static final String DATA_CREATE_WITH =  "Data create with user successfully.";
        public static final String DATA_UPDATED_SUCCESSFULLY = "Data updated Successfully, dataId: ";
        public static final String DATA_DELETED_SUCCESSFULLY = "Data deleted successfully, dataId: ";
        public static final String NO_DATA_FOUND_IN_THE_SYSTEM = "No Data Found In the System";
    }

    public class UserMessages {

        public static final String EMAIL_ALREADY_EXIST = "User already exists with email: ";
        public static final String USER_NOT_FOUND_WITH_ID ="User not found with ID:";

    }

    public class PostMessages {

        public static final String POST_NOT_FOUND_WITH_ID ="Post Not Found With ID:";
    }

    public class CategoryMessages {

        public static final String CATEGORY_NOT_FOUND_WITH_ID = "Category Not Found With ID:";
        public static final String CATEGORY_ALREADY_EXIST_WITH_NAME = "Category already exists with name: ";
    }

    public class CommentMessages {

        public static final String COMMENT_NOT_FOUND_WITH_ID = "Comment Not Found With ID:";
    }

}
