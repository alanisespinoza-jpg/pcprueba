package com.example.ol.User.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestRegisterDTO {
    @NotBlank
    private String username;
    @Email
    private String email;
    @NotBlank
    @Size(min=8)
    private String password;

}
