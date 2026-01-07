package com._Angel.UnityBE.Features.Users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record LoginUserDto(

        @NotEmpty(message = "Email is required")
    @Size(max = 40, min = 5)
    @Email
    String email,

    @Size(max = 20, min = 5)
    String password
) {
    
}
