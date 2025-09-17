package com.example.Blog.Service;

import com.example.Blog.Entity.User;
import com.example.Blog.Repository.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    UserRepo userRepo;

    @Override
    @Transactional
    public User createUser(User user) {

        return userRepo.save(user);

    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();

    }

    @Override
    public Optional<User> getUserById(Integer id) {
        return userRepo.findById(id);

    }

    @Override
    @Transactional
    public User updateUser(Integer id, User updatedUser) {

        Optional<User>  optionalUser =userRepo.findById(id);

        if(optionalUser.isPresent())
        {
            User existingUser = optionalUser.get();
            existingUser.setEmail(updatedUser.getUsername());
            existingUser.setPassword(updatedUser.getPassword());

            return userRepo.save(existingUser);
        }
        else {
            throw new RuntimeException("User not Found "+id);
        }

    }

    @Override
    @Transactional
    public boolean deleteUser(Integer id) {
        try {
            User user = getUserById(id).get();
            userRepo.delete(user);
            return true;
        }
        catch(Exception e) {
        return  false;
        }
    }
}
