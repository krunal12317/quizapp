package com.safra.sarasin.equiz.payload.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @Schema(description = "Email address of the User")
    @NotBlank(message = "Email is required")
    private String email;

    @Schema(description = "Password")
    @NotBlank(message = "Password is required")
    private String password;

}