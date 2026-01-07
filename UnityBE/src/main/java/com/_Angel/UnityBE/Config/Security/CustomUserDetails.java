package com._Angel.UnityBE.Config.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com._Angel.UnityBE.Features.Users.UserEntity;
import com._Angel.UnityBE.Features.Users.UserRepository;

@Service
public class CustomUserDetails implements UserDetailsService{

    private final UserRepository repository;

    public CustomUserDetails(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("User-Not-Found"));
    }

    public UserEntity loadById(Long id){
        return repository.findById(id).get();
    }
    
}
