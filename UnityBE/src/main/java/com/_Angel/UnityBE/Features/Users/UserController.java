package com._Angel.UnityBE.Features.Users;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com._Angel.UnityBE.Config.Security.annotations.CurrentUser;
import com._Angel.UnityBE.Config.Security.annotations.IsAdmin;
import com._Angel.UnityBE.Config.Security.annotations.isAuthenticated;
import com._Angel.UnityBE.Config.Utils.AuthResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/auth")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("register")
    public ResponseEntity<AuthResponse> Register(@Valid @RequestBody CreateUserDto createUserDto){
        return ResponseEntity.ok(service.Create(createUserDto));
    }

    @PostMapping("login")
    public ResponseEntity<AuthResponse> Login(@Valid @RequestBody LoginUserDto loginUserDto) {
        return ResponseEntity.ok(service.LogIn(loginUserDto));
    }

    @IsAdmin
    @GetMapping("current-user")
    public ResponseEntity<UserDto> CurrentUser(@CurrentUser UserEntity entity){
        return ResponseEntity.ok(service.CurrentUser(entity));
    }

    @IsAdmin
    @GetMapping("hoola")
    public ResponseEntity<?> Hola() {
        return ResponseEntity.ok("hola");
    }
}
