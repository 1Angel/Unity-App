package com._Angel.UnityBE.Features.Users;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    
    public UserEntity ToEntity(CreateUserDto createUserDto){
        return UserEntity.builder()
        .name(createUserDto.name())
        .email(createUserDto.email())
        .password(createUserDto.password())
        .roles(Roles.ROLE_USER)
        .build();
    }

    public UserDto ToDto(UserEntity entity){
        return new UserDto(
            entity.getName(),
            entity.getEmail(),
            entity.getRoles(),
            entity.getCreatedDate(), 
            entity.getUpdatedDate()
        );
    }
}
