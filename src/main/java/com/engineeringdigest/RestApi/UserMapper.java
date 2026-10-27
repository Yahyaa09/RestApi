package com.engineeringdigest.RestApi;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)  //convert the result to bean
public interface UserMapper {
    @Mapping(target = "fullname", source = "name")  //maps the name to fullname
    User toUser (UserRequest userRequest);

    @Mapping(target = "name", source = "fullname")//converts the UserRequest to User
    UserResponse toUserResponse(User user);  //converts the User to userResponse
}
