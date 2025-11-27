package com.udacity.jwdnd.course1.cloudstorage.services;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mapper.UserMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.User;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService {

    private final UserMapper userMapper;
    private final HashService hashService;

    public boolean isUsernameUsed(String username) {
        return this.userMapper.getByUsername(username) != null;
    }

    public User getUser(String username) {
        return this.userMapper.getByUsername(username);
    }

    public User getSessionUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        if (username == null || username.isEmpty())
            return null;
        return getUser(username);
    }

    public int createUser(User user) {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        String encodedSalt = Base64.getEncoder().encodeToString(salt);
        String hashedPassword = hashService.getHashedValue(user.getPassword(), encodedSalt);

        User newUser = new User(user.getUserId(), user.getUsername(), encodedSalt, hashedPassword, user.getFirstname(),
                user.getLastname());
        return userMapper.create(newUser);
    }
}
