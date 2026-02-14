package com.example.photograph.service;

import com.example.photograph.model.AppUser;
import com.example.photograph.repository.AppUserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final AppUserRepository userRepo;

    public UserService(AppUserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public AppUser saveUser(AppUser user) {
        return userRepo.save(user);
    }

    public Optional<AppUser> findByUsername(String username) {
        return userRepo.findByUsername(username);
    }
}

