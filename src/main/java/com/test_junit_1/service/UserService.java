package com.test_junit_1.service;

import com.test_junit_1.entity.User;
import com.test_junit_1.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
     }

     public String getUserNameById(long id){
         Optional<User> user = userRepository.findById(id);
         if(user.isPresent()){
             return user.get().getName();
         }else{
             return "Unknown User";
         }
     }
}
