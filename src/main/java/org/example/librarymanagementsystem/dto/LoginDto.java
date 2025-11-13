package org.example.librarymanagementsystem.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
public class LoginDto {
    @NotBlank(message = "Username must not be null")
    private String username;
    @NotBlank(message = "password must not be null")
    private String password;
}
