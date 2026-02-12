package com.pallavi.libraryManagement.service;

import com.pallavi.libraryManagement.dao.entity.User;
import com.pallavi.libraryManagement.dao.repository.UserRepository;
import com.pallavi.libraryManagement.dto.UserTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User addNewUser(UserTO userTO){
        User user = new User();
        user.setName(userTO.getUserName());
        user.setEmail(userTO.getUserEmail());
        user.setContactNumber(Long.valueOf(userTO.getUserPhno()));
        return userRepository.save(user);
    }

    public List<User> getUserByName(String name){
        return userRepository.findAllByName(name);
    }

}
