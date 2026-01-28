package com.setecsu54.su54projectposapi.services;

import com.setecsu54.su54projectposapi.exceptions.MyResourceNotFoundException;
import com.setecsu54.su54projectposapi.models.User;
import com.setecsu54.su54projectposapi.models.UserProfile;
import com.setecsu54.su54projectposapi.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private final  UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUserAll() {
        var users = userRepository.findAll();
        return users;
    }

    public User findUserById(int id) {
        var user=this.userRepository.findUserById(id);
        if(user==null) {
            throw new MyResourceNotFoundException("User not found with id:"+ id);
        }
        return user;
    }
    @Transactional
    @Async
    public void createUser(User user) {
        if(user==null) {
            throw new MyResourceNotFoundException("User not found");
        }
        user.setUsername(user.getUsername());
        user.setPassword(user.getPassword());
        user.setEmail(user.getEmail());

        UserProfile userProfile=new UserProfile();
        userProfile.setPhoneNumber(user.getUserProfile().getPhoneNumber());
        userProfile.setAddress(user.getUserProfile().getAddress());

        userProfile.setUser(user);
        user.setUserProfile(userProfile);
        this.userRepository.save(user);
    }
    @Transactional
    @Async
    public void updateUserById(int id, User user) {
        var userExisting=this.findUserById(id);
        userExisting.setUsername(user.getUsername());
        userExisting.setPassword(user.getPassword());
        userExisting.setEmail(user.getEmail());

        UserProfile userProfile=userExisting.getUserProfile();
        userProfile.setAddress(user.getUserProfile().getAddress());
        userProfile.setPhoneNumber(user.getUserProfile().getPhoneNumber());
        userProfile.setUser(userExisting);
        userExisting.setUserProfile(userProfile);
        this.userRepository.save(userExisting);

    }

    public User deleteUserById(int id) {
        var user = userRepository.findUserById(id);
        if(user==null) {
            throw new MyResourceNotFoundException("User not found with id:"+ id);
        }
        userRepository.delete(user);
        return user;
    }
}
