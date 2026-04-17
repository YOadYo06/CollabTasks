package com.example.collabtasks.collabtasks.service;

import com.example.collabtasks.collabtasks.dto.RegisterRequest;
import com.example.collabtasks.collabtasks.model.User;
import com.example.collabtasks.collabtasks.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public User register(RegisterRequest req){

        if(userRepository.findByEmail(req.getEmail()).isPresent()){
            throw new RuntimeException("User already exists with this email");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());

        return userRepository.save(user);

    }

    public User findByEmail(String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User findById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
