package com._Angel.UnityBE.Features.Users;

import java.util.Date;

public record UserDto(

    String name,
    String email,
    Roles roles,
    Date CreatedDate,
    Date UpdatedDate

) {
    
}
