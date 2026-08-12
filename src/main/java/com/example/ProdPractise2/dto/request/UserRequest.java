package com.example.ProdPractise2.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(
        @NotBlank(message = "Username can not be null")
        @Size(min = 3, max = 50, message = "Username should be between 3 to 50 characters")
        String username,

        @NotBlank(message = "Password can not be null")
        @Size(min = 6, max = 30, message = "Password should be between 6 to 30 characters")
        String password) {
}
