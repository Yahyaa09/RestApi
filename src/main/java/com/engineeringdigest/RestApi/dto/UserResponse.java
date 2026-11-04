package com.engineeringdigest.RestApi.dto;

import java.util.List;
import com.engineeringdigest.RestApi.model.Profile;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private int id;
    private String name;
    private int age;
    private List<PostResponse> posts;
    private Profile profile;
}
