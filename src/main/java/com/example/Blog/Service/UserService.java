package com.example.Blog.Service;

import com.example.Blog.Entity.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface UserService {
    User createUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserById(Integer id);

    User updateUser(Integer id, User updatedUser);

    boolean deleteUser(Integer id);
}
