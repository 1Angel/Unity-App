package com._Angel.UnityBE.Features.Users;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com._Angel.UnityBE.Config.ExceptionHandler.UnityCustomException;
import com._Angel.UnityBE.Config.Utils.AuthResponse;
import com._Angel.UnityBE.Config.Utils.JwtUtils;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }

    public AuthResponse Create(CreateUserDto createUserDto){

        Optional<UserEntity> user = userRepository.findByEmail(createUserDto.email());
        if(user.isPresent()){
            throw new UnityCustomException("User already exists", HttpStatus.UNAUTHORIZED);
        }

        UserEntity newUser = userMapper.ToEntity(createUserDto);
        newUser.setPassword(passwordEncoder.encode(createUserDto.password()));

        var  createdUser = userRepository.save(newUser);

        String token = jwtUtils.CreateToken(createdUser);

        return new AuthResponse(token, "created", HttpStatus.OK);
    }

    public AuthResponse LogIn(LoginUserDto  loginUserDto){
        Optional<UserEntity> user = userRepository.findByEmail(loginUserDto.email());
        if(user.isEmpty()){
            throw new UnityCustomException("User not found", HttpStatus.BAD_REQUEST);
        }

        if(!passwordEncoder.matches(loginUserDto.password(), user.get().getPassword())){
            throw new UnityCustomException("Password dot not match", HttpStatus.UNAUTHORIZED);
        }

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginUserDto.email(), loginUserDto.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return new AuthResponse(jwtUtils.CreateToken(user.get()), "Created", HttpStatus.OK);
    }

    public UserDto CurrentUser(UserEntity entity){
        return userRepository.findByEmail(entity.getEmail()).map(userMapper::ToDto).get();
    }
}
