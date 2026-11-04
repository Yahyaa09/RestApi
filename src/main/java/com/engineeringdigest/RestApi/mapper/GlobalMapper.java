package com.engineeringdigest.RestApi.mapper;
import com.engineeringdigest.RestApi.dto.*;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)  //convert the result to bean
public interface GlobalMapper {
    @Mapping(target = "fullname", source = "name")  //maps the name to fullname
    User toUser (UserRequest userRequest);

    @Mapping(target = "fullname", source = "name")  //maps the name to fullname
    User toUser (UserPatchRequest userPatchRequest);

    @Mapping(target = "name", source = "fullname")//converts the UserRequest to User
    UserResponse toUserResponse(User user);  //converts the User to userResponse

    Post toPost(PostRequest postRequest);

    PostResponse toPostResponse(Post post);
}
