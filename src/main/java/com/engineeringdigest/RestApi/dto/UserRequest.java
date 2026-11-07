package com.engineeringdigest.RestApi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

// adding bean validation here

@Getter
@Setter
public class UserRequest {

  @NotBlank(message = "Name is required") // not null ,"", "   "
  @Size(min = 1, max = 100)
  @Schema(description = "Name of the user", example = "John Doe", required = true)
  private String name;

  @Min(value = 1, message = "Age must be greater than 1")
  @Max(value = 100, message = "Age must be less than 100")
  @Schema(description = "Age of the user", example = "25", required = true)
  private int age;

  @NotBlank(message = "Password is required")
  @Size(min = 6, max = 100)
  @Schema(description = "Password of the user", example = "password123", required = true)
  private String password;
}
