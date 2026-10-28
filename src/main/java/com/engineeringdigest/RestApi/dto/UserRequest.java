package com.engineeringdigest.RestApi.dto;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

// adding bean validation here

@Getter
@Setter
public class UserRequest {

    @Min(value = 1, message = "Age must be greater than 1")
    @Max(value = 100, message = "Age must be less than 100")
    private int age;
    @NotBlank(message = "Name is required")  // not null ,"", "   "
    @Size(min = 1, max = 100)
    private String name;
}
